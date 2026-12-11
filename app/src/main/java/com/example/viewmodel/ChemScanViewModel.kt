package com.example.viewmodel

import android.app.Application
import android.net.Uri
import android.util.Log
import androidx.annotation.DrawableRes
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.core.content.FileProvider
import com.example.ai.ChemAiRepository
import com.example.data.SampleChemRepository
import com.example.data.UserPreferencesRepository
import com.example.model.AiUiState
import com.example.model.AnalysisSource
import com.example.model.AppLanguage
import com.example.model.IngredientInfo
import com.example.model.ProductAnalysis
import com.example.model.ProductCategory
import com.example.model.UserProfileSettings
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File

private const val TAG = "ChemScanViewModel"

data class ScannerUiState(
    val selectedImageUri: String? = null,
    @DrawableRes val selectedSampleImageRes: Int? = null,
    val selectedCategory: ProductCategory = ProductCategory.FOOD_BEVERAGE,
    val barcodeInput: String = "",
    val productNameInput: String = "",
    val manualIngredientsInput: String = "",
    val isAnalyzing: Boolean = false,
    val isAiReadingLabel: Boolean = false,
    val aiLabelStatus: AiUiState = AiUiState.Idle,
    val inlineFeedback: String? = null,
    val loadedDemoProductId: String? = null,
    val aiVisionExtracted: Boolean = false
)

class ChemScanViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = UserPreferencesRepository(application.applicationContext)
    private val aiRepo = ChemAiRepository()

    val userSettings: StateFlow<UserProfileSettings> = prefsRepo.userSettingsFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserProfileSettings()
        )

    private val _historyList = MutableStateFlow(SampleChemRepository.demoProducts)
    val historyList: StateFlow<List<ProductAnalysis>> = _historyList.asStateFlow()

    private val _currentAnalysis = MutableStateFlow(SampleChemRepository.demoProducts.first())
    val currentAnalysis: StateFlow<ProductAnalysis> = _currentAnalysis.asStateFlow()

    private val _selectedIngredient = MutableStateFlow(
        SampleChemRepository.demoProducts.first().ingredients.first()
    )
    val selectedIngredient: StateFlow<IngredientInfo> = _selectedIngredient.asStateFlow()

    private val _scannerState = MutableStateFlow(ScannerUiState())
    val scannerState: StateFlow<ScannerUiState> = _scannerState.asStateFlow()

    private val _ingredientAiState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val ingredientAiState: StateFlow<AiUiState> = _ingredientAiState.asStateFlow()

    private val _reportAiState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val reportAiState: StateFlow<AiUiState> = _reportAiState.asStateFlow()

    private val _enrichmentAiState = MutableStateFlow<AiUiState>(AiUiState.Idle)
    val enrichmentAiState: StateFlow<AiUiState> = _enrichmentAiState.asStateFlow()

    private var ingredientAiJob: Job? = null
    private var reportAiJob: Job? = null
    private var labelOcrJob: Job? = null
    private var enrichJob: Job? = null

    fun selectProductForAnalysis(productId: String) {
        val found = _historyList.value.firstOrNull { it.id == productId } ?: return
        _currentAnalysis.value = found
        found.ingredients.firstOrNull()?.let { _selectedIngredient.value = it }
        resetReportAi()
        resetEnrichmentAi()
    }

    fun selectIngredient(ingredient: IngredientInfo) {
        _selectedIngredient.value = ingredient
        resetIngredientAi()
    }

    fun onImagePicked(uri: Uri?) {
        if (uri == null) return
        val appContext = getApplication<Application>().applicationContext
        val ownAuthority = "${appContext.packageName}.fileprovider"

        // Update UI immediately with the chosen URI, then persist external gallery URIs locally
        // so read access never expires when reopening saved history entries.
        _scannerState.update {
            it.copy(
                selectedImageUri = uri.toString(),
                selectedSampleImageRes = null,
                loadedDemoProductId = null,
                inlineFeedback = null,
                aiLabelStatus = AiUiState.Idle,
                aiVisionExtracted = false
            )
        }

        if (uri.authority != ownAuthority) {
            viewModelScope.launch {
                val persistedUri = withContext(Dispatchers.IO) {
                    runCatching {
                        val dir = File(appContext.filesDir, "scanned_labels").apply { mkdirs() }
                        val dest = File(dir, "picked_${System.currentTimeMillis()}.jpg")
                        appContext.contentResolver.openInputStream(uri)?.use { input ->
                            dest.outputStream().use { output ->
                                input.copyTo(output)
                            }
                        }
                        if (dest.exists() && dest.length() > 0L) {
                            FileProvider.getUriForFile(appContext, ownAuthority, dest).toString()
                        } else {
                            null
                        }
                    }.getOrNull()
                }
                if (persistedUri != null) {
                    _scannerState.update { state ->
                        if (state.selectedImageUri == uri.toString()) {
                            state.copy(selectedImageUri = persistedUri)
                        } else {
                            state
                        }
                    }
                }
            }
        }
    }

    fun onCategorySelected(category: ProductCategory) {
        _scannerState.update {
            it.copy(selectedCategory = category, loadedDemoProductId = null)
        }
    }

    fun loadSampleProduct(productId: String) {
        val sample = SampleChemRepository.demoProducts.firstOrNull { it.id == productId } ?: return
        _scannerState.update {
            it.copy(
                selectedImageUri = null,
                selectedSampleImageRes = sample.imageResId,
                selectedCategory = sample.category,
                barcodeInput = sample.barcode.orEmpty(),
                productNameInput = sample.productName,
                manualIngredientsInput = sample.rawIngredientsText,
                loadedDemoProductId = sample.id,
                inlineFeedback = null,
                aiLabelStatus = AiUiState.Idle,
                aiVisionExtracted = false
            )
        }
    }

    fun loadSampleCleanser() = loadSampleProduct("demo_cleanser")
    fun loadSampleDetergent() = loadSampleProduct("demo_surface_cleaner")
    fun loadSampleBeverage() = loadSampleProduct("demo_cola_beverage")
    fun loadSampleSnack() = loadSampleProduct("demo_packaged_snack")
    fun loadSampleToothpaste() = loadSampleProduct("demo_toothpaste")

    fun onBarcodeChanged(value: String) {
        _scannerState.update {
            it.copy(barcodeInput = value, loadedDemoProductId = null, inlineFeedback = null)
        }
    }

    fun onProductNameChanged(value: String) {
        _scannerState.update {
            it.copy(productNameInput = value, loadedDemoProductId = null, inlineFeedback = null)
        }
    }

    fun onManualIngredientsChanged(value: String) {
        _scannerState.update {
            it.copy(manualIngredientsInput = value, loadedDemoProductId = null, inlineFeedback = null)
        }
    }

    fun lookupBarcode(code: String) {
        val trimmed = code.trim()
        if (trimmed.isEmpty()) {
            _scannerState.update {
                it.copy(
                    inlineFeedback = if (userSettings.value.language == AppLanguage.TR) {
                        "Lütfen sorgulamak için bir barkod numarası veya ürün adı girin."
                    } else {
                        "Please enter a barcode number or product keyword to look up."
                    }
                )
            }
            return
        }

        val matchedDemo = SampleChemRepository.lookupDemoBarcode(trimmed)
            ?: SampleChemRepository.searchProducts(trimmed, SampleChemRepository.demoProducts).firstOrNull()

        if (matchedDemo != null) {
            _scannerState.update {
                it.copy(
                    barcodeInput = matchedDemo.barcode ?: trimmed,
                    selectedCategory = matchedDemo.category,
                    productNameInput = matchedDemo.productName,
                    manualIngredientsInput = matchedDemo.rawIngredientsText,
                    selectedSampleImageRes = matchedDemo.imageResId,
                    selectedImageUri = null,
                    loadedDemoProductId = matchedDemo.id,
                    inlineFeedback = null,
                    aiLabelStatus = AiUiState.Idle,
                    aiVisionExtracted = false
                )
            }
        } else {
            _scannerState.update {
                it.copy(
                    barcodeInput = trimmed,
                    loadedDemoProductId = null,
                    inlineFeedback = if (userSettings.value.language == AppLanguage.TR) {
                        "'$trimmed' örnek katalogda bulunamadı. İçerikleri veya E-kodlarını aşağıya manuel girebilirsiniz."
                    } else {
                        "'$trimmed' was not found in the demo catalog. You can enter ingredients or E-codes manually below."
                    }
                )
            }
        }
    }

    fun setScannerFeedback(message: String?) {
        _scannerState.update { it.copy(inlineFeedback = message) }
    }

    fun prepareManualEntryPreset() {
        _scannerState.update {
            it.copy(
                selectedImageUri = null,
                selectedSampleImageRes = null,
                selectedCategory = ProductCategory.FOOD_BEVERAGE,
                barcodeInput = "",
                productNameInput = "",
                manualIngredientsInput = "E330, E211, Aspartam, Kafein, E150d",
                loadedDemoProductId = null,
                inlineFeedback = null,
                aiLabelStatus = AiUiState.Idle,
                aiVisionExtracted = false
            )
        }
    }

    fun prepareManualEntryWithText(initialQuery: String) {
        _scannerState.update {
            it.copy(
                selectedImageUri = null,
                selectedSampleImageRes = null,
                barcodeInput = "",
                productNameInput = "",
                manualIngredientsInput = initialQuery.trim(),
                loadedDemoProductId = null,
                inlineFeedback = null,
                aiLabelStatus = AiUiState.Idle,
                aiVisionExtracted = false
            )
        }
    }

    fun appendIngredientToManualInput(ingredientName: String) {
        _scannerState.update { state ->
            val current = state.manualIngredientsInput
            val parts = current.split(",").dropLast(1).map { it.trim() }.filter { it.isNotEmpty() }
            val updated = (parts + ingredientName).joinToString(", ") + ", "
            state.copy(
                manualIngredientsInput = updated,
                loadedDemoProductId = null,
                inlineFeedback = null
            )
        }
    }

    fun readSelectedImageWithAi() {
        val uriStr = _scannerState.value.selectedImageUri ?: return
        val lang = userSettings.value.language
        labelOcrJob?.cancel()
        labelOcrJob = viewModelScope.launch {
            _scannerState.update {
                it.copy(
                    isAiReadingLabel = true,
                    aiLabelStatus = AiUiState.Loading,
                    inlineFeedback = null
                )
            }
            try {
                val extraction = aiRepo.extractLabelFromImage(
                    context = getApplication<Application>().applicationContext,
                    imageUri = Uri.parse(uriStr),
                    language = lang
                )
                val joinedIngredients = extraction.ingredients.joinToString(", ")
                val noteText = extraction.note.ifBlank {
                    if (lang == AppLanguage.TR) {
                        "Etiketten ${extraction.ingredients.size} bileşen/kod çıkarıldı. İnceleyip düzenleyebilirsiniz."
                    } else {
                        "Extracted ${extraction.ingredients.size} ingredients/codes from the label. Review or edit below."
                    }
                }
                _scannerState.update { state ->
                    state.copy(
                        isAiReadingLabel = false,
                        selectedCategory = extraction.category,
                        productNameInput = extraction.productName.ifBlank { state.productNameInput },
                        manualIngredientsInput = joinedIngredients.ifBlank { state.manualIngredientsInput },
                        loadedDemoProductId = null,
                        aiVisionExtracted = true,
                        aiLabelStatus = AiUiState.Success(noteText)
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI label extraction timed out", e)
                val msg = if (lang == AppLanguage.TR) {
                    "Etiket okuma zaman aşımına uğradı. Lütfen tekrar deneyin."
                } else {
                    "Label reading timed out. Please try again."
                }
                _scannerState.update {
                    it.copy(isAiReadingLabel = false, aiLabelStatus = AiUiState.Error(msg))
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI label extraction failed", e)
                val msg = e.localizedMessage ?: if (lang == AppLanguage.TR) {
                    "Etiket okunamadı."
                } else {
                    "Could not read label."
                }
                _scannerState.update {
                    it.copy(isAiReadingLabel = false, aiLabelStatus = AiUiState.Error(msg))
                }
            }
        }
    }

    fun analyzeCurrentScannerInput(onComplete: () -> Unit) {
        val state = _scannerState.value
        val raw = state.manualIngredientsInput.trim()

        val demoMatch = state.loadedDemoProductId?.let { id ->
            SampleChemRepository.demoProducts.firstOrNull { it.id == id }
        }

        if (raw.isEmpty() && demoMatch == null) {
            val lang = userSettings.value.language
            _scannerState.update {
                it.copy(
                    inlineFeedback = if (lang == AppLanguage.TR) {
                        "Lütfen analiz etmek için en az bir bileşen/E-kodu girin, görseli AI ile okuyun veya örnek ürün seçin."
                    } else {
                        "Please enter at least one ingredient/E-code, read an image with AI, or load a sample product."
                    }
                )
            }
            return
        }

        viewModelScope.launch {
            _scannerState.update { it.copy(isAnalyzing = true, inlineFeedback = null) }
            delay(250)

            val analysis = if (demoMatch != null && state.selectedImageUri == null) {
                demoMatch
            } else {
                val source = when {
                    state.aiVisionExtracted && state.selectedImageUri != null -> AnalysisSource.AI_VISION
                    state.selectedImageUri != null -> AnalysisSource.PHOTO_DEMO
                    state.barcodeInput.isNotBlank() && demoMatch != null -> AnalysisSource.BARCODE_DEMO
                    else -> AnalysisSource.MANUAL_ENTRY
                }
                SampleChemRepository.analyzeInput(
                    productName = state.productNameInput,
                    rawIngredients = raw,
                    barcode = state.barcodeInput,
                    selectedCategory = state.selectedCategory,
                    imageUriString = state.selectedImageUri,
                    imageResId = state.selectedSampleImageRes,
                    sourceType = source
                )
            }

            if (demoMatch == null || state.selectedImageUri != null) {
                _historyList.update { listOf(analysis) + it.filterNot { item -> item.id == analysis.id } }
            }
            _currentAnalysis.value = analysis
            analysis.ingredients.firstOrNull()?.let { _selectedIngredient.value = it }
            resetReportAi()
            resetEnrichmentAi()

            _scannerState.update { it.copy(isAnalyzing = false) }
            onComplete()
        }
    }

    fun enrichUnrecognizedIngredientsWithAi() {
        val current = _currentAnalysis.value
        val tokens = current.unrecognizedTokens
        if (tokens.isEmpty()) return

        val lang = userSettings.value.language
        enrichJob?.cancel()
        enrichJob = viewModelScope.launch {
            _enrichmentAiState.value = AiUiState.Loading
            try {
                val aiIngredients = aiRepo.enrichIngredientsWithAi(
                    tokens = tokens,
                    category = current.category,
                    language = lang
                )
                if (aiIngredients.isEmpty()) {
                    _enrichmentAiState.value = AiUiState.Error(
                        if (lang == AppLanguage.TR) {
                            "Yapay zekâ bu terimler için yapılandırılmış sonuç üretemedi."
                        } else {
                            "AI could not generate structured profiles for these terms."
                        }
                    )
                    return@launch
                }

                val mergedIngredients = current.ingredients + aiIngredients
                val remainingTokens = if (tokens.size > 8) tokens.drop(8) else emptyList()
                val updated = current.copy(
                    ingredients = mergedIngredients,
                    unrecognizedTokens = remainingTokens,
                    sourceType = if (current.sourceType == AnalysisSource.AI_VISION) {
                        AnalysisSource.AI_VISION
                    } else {
                        AnalysisSource.AI_ASSISTED
                    },
                    isAiAssisted = true,
                    summaryTr = "${mergedIngredients.size} bileşen listelendi (yerel katalog + Yapay Zekâ destekli ön inceleme). Kesin risk değerlendirmesi konsantrasyon ve kullanım koşullarına bağlıdır.",
                    summaryEn = "${mergedIngredients.size} ingredients listed (local catalog + AI-assisted overview). Reliable risk assessment depends on concentration and usage conditions."
                )

                _currentAnalysis.value = updated
                _historyList.update { list ->
                    list.map { if (it.id == updated.id) updated else it }
                }
                _enrichmentAiState.value = AiUiState.Success(
                    if (lang == AppLanguage.TR) {
                        "${aiIngredients.size} bileşen yapay zekâ tarafından yapılandırıldı."
                    } else {
                        "${aiIngredients.size} ingredient(s) structured by AI."
                    }
                )
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI ingredient enrichment timed out", e)
                _enrichmentAiState.value = AiUiState.Error(
                    if (lang == AppLanguage.TR) "İstek zaman aşımına uğradı. Lütfen tekrar deneyin." else "Request timed out. Please try again."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI ingredient enrichment failed", e)
                _enrichmentAiState.value = AiUiState.Error(
                    e.localizedMessage ?: if (lang == AppLanguage.TR) "Yapay zekâ analizi başarısız oldu." else "AI analysis failed."
                )
            }
        }
    }

    fun askIngredientQuestion(question: String) {
        val trimmed = question.trim()
        if (trimmed.isEmpty()) return
        val ingredient = _selectedIngredient.value
        val settings = userSettings.value
        ingredientAiJob?.cancel()
        ingredientAiJob = viewModelScope.launch {
            _ingredientAiState.value = AiUiState.Loading
            try {
                var latestText = ""
                aiRepo.streamIngredientAnswer(
                    ingredient = ingredient,
                    userQuestion = trimmed,
                    sensitivityFocus = settings.sensitivityFocus,
                    language = settings.language
                ).collect { accumulated ->
                    latestText = accumulated
                    _ingredientAiState.value = AiUiState.Streaming(accumulated)
                }
                if (latestText.isNotBlank()) {
                    _ingredientAiState.value = AiUiState.Success(latestText)
                } else {
                    _ingredientAiState.value = AiUiState.Error(
                        if (settings.language == AppLanguage.TR) "Boş yanıt döndü." else "Empty response received."
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Ingredient AI Q&A timed out", e)
                _ingredientAiState.value = AiUiState.Error(
                    if (settings.language == AppLanguage.TR) "Yanıt zaman aşımına uğradı. Tekrar deneyin." else "Response timed out. Please retry."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Ingredient AI Q&A failed", e)
                _ingredientAiState.value = AiUiState.Error(
                    e.localizedMessage ?: if (settings.language == AppLanguage.TR) "Yapay zekâ yanıtı alınamadı." else "Could not get AI response."
                )
            }
        }
    }

    fun askProductReportQuestion(question: String) {
        val trimmed = question.trim()
        if (trimmed.isEmpty()) return
        val product = _currentAnalysis.value
        val settings = userSettings.value
        reportAiJob?.cancel()
        reportAiJob = viewModelScope.launch {
            _reportAiState.value = AiUiState.Loading
            try {
                var latestText = ""
                aiRepo.streamProductReportAnswer(
                    product = product,
                    userQuestion = trimmed,
                    sensitivityFocus = settings.sensitivityFocus,
                    language = settings.language
                ).collect { accumulated ->
                    latestText = accumulated
                    _reportAiState.value = AiUiState.Streaming(accumulated)
                }
                if (latestText.isNotBlank()) {
                    _reportAiState.value = AiUiState.Success(latestText)
                } else {
                    _reportAiState.value = AiUiState.Error(
                        if (settings.language == AppLanguage.TR) "Boş yanıt döndü." else "Empty response received."
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Product report AI Q&A timed out", e)
                _reportAiState.value = AiUiState.Error(
                    if (settings.language == AppLanguage.TR) "Yanıt zaman aşımına uğradı. Tekrar deneyin." else "Response timed out. Please retry."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Product report AI Q&A failed", e)
                _reportAiState.value = AiUiState.Error(
                    e.localizedMessage ?: if (settings.language == AppLanguage.TR) "Yapay zekâ yanıtı alınamadı." else "Could not get AI response."
                )
            }
        }
    }

    fun resetIngredientAi() {
        ingredientAiJob?.cancel()
        _ingredientAiState.value = AiUiState.Idle
    }

    fun resetReportAi() {
        reportAiJob?.cancel()
        _reportAiState.value = AiUiState.Idle
    }

    fun resetEnrichmentAi() {
        enrichJob?.cancel()
        _enrichmentAiState.value = AiUiState.Idle
    }

    fun updateProfile(userName: String, sensitivityFocus: String) {
        viewModelScope.launch {
            prefsRepo.updateProfile(userName, sensitivityFocus)
        }
    }

    fun updateLanguage(language: AppLanguage) {
        viewModelScope.launch {
            prefsRepo.updateLanguage(language)
        }
    }

    fun updateShowDemoLabels(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.updateShowDemoLabels(enabled)
        }
    }

    fun updateShowUncertainDetails(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.updateShowUncertainDetails(enabled)
        }
    }

    fun updateDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            prefsRepo.updateDarkMode(enabled)
        }
    }

    fun clearCustomHistory() {
        _historyList.value = SampleChemRepository.demoProducts
        _currentAnalysis.value = SampleChemRepository.demoProducts.first()
        resetReportAi()
        resetEnrichmentAi()
    }
}
