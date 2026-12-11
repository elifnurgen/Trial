package com.example.ai

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Log
import com.example.model.AiLabelExtraction
import com.example.model.AppLanguage
import com.example.model.EvidenceLevel
import com.example.model.ExposureRoute
import com.example.model.IngredientInfo
import com.example.model.ProductAnalysis
import com.example.model.ProductCategory
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.json.JSONObject
import java.util.Locale

private const val TAG = "ChemAiRepository"
private const val PRIMARY_MODEL_NAME = "gemini-4-hydrogen"
private const val FALLBACK_MODEL_NAME = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L
private const val MAX_IMAGE_DIMENSION_PX = 1600

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

class ChemAiRepository {

    private val scientificSystemInstruction: Content by lazy {
        content {
            text(
                """
                You are CHEM-SCAN's scientific ingredient literacy assistant.
                Rules you MUST ALWAYS follow:
                1. Never automatically classify any consumer product as dangerous, toxic, or unsafe solely because an ingredient is present.
                2. Always distinguish clearly between well-established scientific evidence and uncertain, preliminary, or insufficient data.
                3. Never invent scientific citations, study titles, DOIs, or fake CAS numbers. If a CAS number is uncertain or the entry is generic (e.g., "Flavoring", "Fragrance"), state "Belirtilmemiş / Genel" (in Turkish) or "Not specified / Generic" (in English).
                4. Emphasize that real-world risk depends on concentration/dose, exposure route (oral, dermal, inhalation, ocular), and usage conditions (rinse-off vs leave-on, frequency, ventilation).
                5. Provide neutral, clear, educational explanations without fear-mongering.
                """.trimIndent()
            )
        }
    }

    private val labelExtractionSchema: Schema by lazy {
        Schema.obj(
            properties = mapOf(
                "productName" to Schema.string(
                    description = "Detected product title or generic product type if brand is obscured"
                ),
                "category" to Schema.enumeration(
                    values = listOf("FOOD_BEVERAGE", "COSMETIC", "PERSONAL_CARE", "HOUSEHOLD_CLEANER"),
                    description = "Best matching everyday consumer product category"
                ),
                "ingredients" to Schema.array(
                    items = Schema.string(),
                    description = "Individual chemical ingredients, INCI names, or E-codes extracted verbatim from the label"
                ),
                "note" to Schema.string(
                    description = "Brief note on label legibility, partially visible text, or missing concentration details"
                )
            ),
            optionalProperties = listOf("productName", "note")
        )
    }

    private val ingredientEnrichmentSchema: Schema by lazy {
        val itemSchema = Schema.obj(
            properties = mapOf(
                "queryToken" to Schema.string(description = "Original token matched"),
                "inciName" to Schema.string(description = "Standard INCI or chemical name"),
                "commonNameTr" to Schema.string(description = "Common Turkish name"),
                "commonNameEn" to Schema.string(description = "Common English name"),
                "casNumber" to Schema.string(description = "Verified CAS number or 'Doğrulanmamış / Genel' if uncertain"),
                "eCode" to Schema.string(description = "Food additive E-code if applicable, otherwise empty string", nullable = true),
                "formula" to Schema.string(description = "Chemical formula if single defined compound, otherwise empty string", nullable = true),
                "categoryTr" to Schema.string(description = "Functional role in Turkish"),
                "categoryEn" to Schema.string(description = "Functional role in English"),
                "propertiesTr" to Schema.string(description = "Known chemical properties in Turkish"),
                "propertiesEn" to Schema.string(description = "Known chemical properties in English"),
                "potentialEffectsTr" to Schema.array(items = Schema.string(), description = "2-3 neutral context-dependent potential health effects in Turkish"),
                "potentialEffectsEn" to Schema.array(items = Schema.string(), description = "2-3 neutral context-dependent potential health effects in English"),
                "exposureRoutes" to Schema.array(
                    items = Schema.enumeration(values = listOf("DERMAL", "INHALATION", "ORAL", "OCULAR")),
                    description = "Relevant exposure routes"
                ),
                "evidenceLevel" to Schema.enumeration(
                    values = listOf("ESTABLISHED", "LIMITED", "INSUFFICIENT"),
                    description = "Overall scientific evidence certainty level"
                ),
                "establishedEvidenceTr" to Schema.string(description = "Established scientific consensus in Turkish without inventing citations"),
                "establishedEvidenceEn" to Schema.string(description = "Established scientific consensus in English without inventing citations"),
                "uncertainOrMissingDataTr" to Schema.string(description = "Uncertain/missing data and concentration gaps in Turkish"),
                "uncertainOrMissingDataEn" to Schema.string(description = "Uncertain/missing data and concentration gaps in English"),
                "contextNoteTr" to Schema.string(description = "Practical dosage/exposure context in Turkish"),
                "contextNoteEn" to Schema.string(description = "Practical dosage/exposure context in English")
            ),
            optionalProperties = listOf("eCode", "formula")
        )

        Schema.obj(
            properties = mapOf(
                "items" to Schema.array(
                    items = itemSchema,
                    description = "Structured profiles for each requested ingredient token"
                )
            )
        )
    }

    private fun createTextModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = scientificSystemInstruction
        )

    private fun createStructuredModel(
        modelName: String,
        level: ThinkingLevel,
        schema: Schema,
        maxTokens: Int
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        generationConfig = generationConfig {
            responseMimeType = "application/json"
            responseSchema = schema
            maxOutputTokens = maxTokens
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        },
        systemInstruction = scientificSystemInstruction
    )

    private val primaryTextModel by lazy {
        createTextModel(PRIMARY_MODEL_NAME, ThinkingLevel.LOW)
    }
    private val fallbackTextModel by lazy {
        createTextModel(FALLBACK_MODEL_NAME, ThinkingLevel.MINIMAL)
    }

    private val primaryLabelModel by lazy {
        createStructuredModel(PRIMARY_MODEL_NAME, ThinkingLevel.LOW, labelExtractionSchema, 4096)
    }
    private val fallbackLabelModel by lazy {
        createStructuredModel(FALLBACK_MODEL_NAME, ThinkingLevel.MINIMAL, labelExtractionSchema, 4096)
    }

    private val primaryIngredientModel by lazy {
        createStructuredModel(PRIMARY_MODEL_NAME, ThinkingLevel.LOW, ingredientEnrichmentSchema, 8192)
    }
    private val fallbackIngredientModel by lazy {
        createStructuredModel(FALLBACK_MODEL_NAME, ThinkingLevel.MINIMAL, ingredientEnrichmentSchema, 8192)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase(Locale.ROOT)
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient failure; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun extractLabelFromImage(
        context: Context,
        imageUri: Uri,
        language: AppLanguage
    ): AiLabelExtraction {
        val bitmap = loadScaledBitmap(context, imageUri)
            ?: throw IllegalStateException(
                if (language == AppLanguage.TR) {
                    "Seçilen görsel okunamadı. Lütfen başka bir fotoğraf deneyin."
                } else {
                    "Could not decode the selected image. Please try another photo."
                }
            )

        val promptText = if (language == AppLanguage.TR) {
            "Bu ürün etiketi fotoğrafını incele. Görünüyorsa ürün adını, ürün kategorisini ve içerik listesinde yer alan tüm kimyasal bileşenleri, INCI adlarını ve E-kodlarını tek tek çıkar. Etikette okunamayan veya kısmen görünen alanlar varsa bunu note alanında kısaca belirt. Türkçe yanıtla."
        } else {
            "Inspect this consumer product label photo. Extract the visible product name, best matching category, and every chemical ingredient, INCI name, or E-code listed on the label. Briefly mention legibility or cropped areas in note."
        }

        val inputContent = content {
            image(bitmap)
            text(promptText)
        }

        val rawJson = runWithFallback(primaryLabelModel, fallbackLabelModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(inputContent).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) {
            throw IllegalStateException(
                if (language == AppLanguage.TR) "Model boş yanıt döndürdü." else "Model returned an empty response."
            )
        }

        val json = JSONObject(rawJson)
        val productName = json.optString("productName").trim()
        val categoryStr = json.optString("category", "COSMETIC")
        val category = runCatching { ProductCategory.valueOf(categoryStr) }
            .getOrDefault(ProductCategory.FOOD_BEVERAGE)
        val ingredientsArray = json.optJSONArray("ingredients")
        val ingredients = if (ingredientsArray != null) {
            (0 until ingredientsArray.length())
                .mapNotNull { idx -> ingredientsArray.optString(idx)?.trim() }
                .filter { it.isNotEmpty() }
                .distinct()
        } else {
            emptyList()
        }
        val note = json.optString("note").trim()

        return AiLabelExtraction(
            productName = productName,
            category = category,
            ingredients = ingredients,
            note = note
        )
    }

    suspend fun enrichIngredientsWithAi(
        tokens: List<String>,
        category: ProductCategory,
        language: AppLanguage
    ): List<IngredientInfo> {
        val limitedTokens = tokens.map { it.trim() }.filter { it.isNotEmpty() }.distinct().take(8)
        if (limitedTokens.isEmpty()) return emptyList()

        val categoryLabel = when (category) {
            ProductCategory.FOOD_BEVERAGE -> "Food & Beverage"
            ProductCategory.COSMETIC -> "Cosmetic"
            ProductCategory.PERSONAL_CARE -> "Personal Care"
            ProductCategory.HOUSEHOLD_CLEANER -> "Household Cleaner"
        }

        val prompt = """
            Analyze these consumer product ingredients/additives for a product in category '$categoryLabel':
            ${limitedTokens.joinToString(", ")}

            Return structured bilingual (Turkish and English) educational profiles for each item.
            Remember:
            - Do NOT invent CAS numbers or academic references; if CAS is not definitively known for a single substance, set casNumber to "Doğrulanmamış / Genel".
            - Clearly separate established scientific evidence from uncertain/missing data.
            - Never claim any product is unsafe solely from the presence of an ingredient.
            - Primary explanation emphasis language: ${if (language == AppLanguage.TR) "Turkish" else "English"}.
        """.trimIndent()

        val rawJson = runWithFallback(primaryIngredientModel, fallbackIngredientModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    buffer.append(delta)
                }
            }
            buffer.toString()
        }

        if (rawJson.isBlank()) {
            throw IllegalStateException("Model returned empty structured JSON.")
        }

        val root = JSONObject(rawJson)
        val array = root.optJSONArray("items") ?: return emptyList()
        val parsed = mutableListOf<IngredientInfo>()

        for (i in 0 until array.length()) {
            val obj = array.optJSONObject(i) ?: continue
            val inci = obj.optString("inciName").ifBlank { obj.optString("queryToken") }.trim()
            if (inci.isBlank()) continue

            val slug = inci.lowercase(Locale.ROOT)
                .replace(Regex("[^a-z0-9]+"), "_")
                .trim('_')
                .ifBlank { "ai_item_$i" }

            val routesArr = obj.optJSONArray("exposureRoutes")
            val routes = if (routesArr != null && routesArr.length() > 0) {
                (0 until routesArr.length()).mapNotNull { idx ->
                    runCatching { ExposureRoute.valueOf(routesArr.getString(idx)) }.getOrNull()
                }.ifEmpty { defaultRoutesFor(category) }
            } else {
                defaultRoutesFor(category)
            }

            val evidence = runCatching {
                EvidenceLevel.valueOf(obj.optString("evidenceLevel", "LIMITED"))
            }.getOrDefault(EvidenceLevel.LIMITED)

            val effectsTr = obj.optJSONArray("potentialEffectsTr")?.let { arr ->
                (0 until arr.length()).mapNotNull { arr.optString(it).takeIf { s -> s.isNotBlank() } }
            }.orEmpty().ifEmpty {
                listOf("Etkiler ürün içi konsantrasyona, kullanım sıklığına ve maruziyet yoluna bağlıdır.")
            }

            val effectsEn = obj.optJSONArray("potentialEffectsEn")?.let { arr ->
                (0 until arr.length()).mapNotNull { arr.optString(it).takeIf { s -> s.isNotBlank() } }
            }.orEmpty().ifEmpty {
                listOf("Effects depend on concentration, usage frequency, and route of exposure.")
            }

            val eCode = obj.optString("eCode").trim().takeIf { it.isNotEmpty() && it != "null" }
            val formula = obj.optString("formula").trim().takeIf { it.isNotEmpty() && it != "null" }

            parsed.add(
                IngredientInfo(
                    id = "ai_${slug}_${System.currentTimeMillis() % 10000}_$i",
                    inciName = inci,
                    commonNameTr = obj.optString("commonNameTr").ifBlank { inci },
                    commonNameEn = obj.optString("commonNameEn").ifBlank { inci },
                    casNumber = obj.optString("casNumber").ifBlank { "Doğrulanmamış / Genel" },
                    ecNumber = null,
                    eCode = eCode,
                    formula = formula,
                    categoryTr = obj.optString("categoryTr").ifBlank { "Yapay Zekâ İncelemesi" },
                    categoryEn = obj.optString("categoryEn").ifBlank { "AI Analysis" },
                    propertiesTr = obj.optString("propertiesTr").ifBlank { "Genel kimyasal ve formülasyon işlevi hakkında yapay zekâ özeti." },
                    propertiesEn = obj.optString("propertiesEn").ifBlank { "AI-generated summary of general chemical and formulation properties." },
                    potentialEffectsTr = effectsTr,
                    potentialEffectsEn = effectsEn,
                    exposureRoutes = routes,
                    evidenceLevel = evidence,
                    establishedEvidenceTr = obj.optString("establishedEvidenceTr").ifBlank {
                        "Yerleşik bilimsel değerlendirmeler doz ve maruziyet bağlamını esas alır."
                    },
                    establishedEvidenceEn = obj.optString("establishedEvidenceEn").ifBlank {
                        "Established assessments evaluate effects based on dose and exposure context."
                    },
                    uncertainOrMissingDataTr = obj.optString("uncertainOrMissingDataTr").ifBlank {
                        "Ürün etiketindeki kesin konsantrasyon (%) ve bireysel hassasiyet eşikleri bu girdide yer almamaktadır."
                    },
                    uncertainOrMissingDataEn = obj.optString("uncertainOrMissingDataEn").ifBlank {
                        "Exact product concentration (%) and individual sensitivity thresholds are missing from label inputs."
                    },
                    contextNoteTr = obj.optString("contextNoteTr").ifBlank {
                        "Yapay zekâ destekli bilgilendirme özetidir; doğrulanmış bilimsel kaynak atfı yerine geçmez."
                    },
                    contextNoteEn = obj.optString("contextNoteEn").ifBlank {
                        "AI-assisted educational summary; does not substitute verified scientific references."
                    },
                    isFallbackUnknown = false,
                    isAiGenerated = true
                )
            )
        }
        return parsed
    }

    fun streamIngredientAnswer(
        ingredient: IngredientInfo,
        userQuestion: String,
        sensitivityFocus: String,
        language: AppLanguage
    ): Flow<String> = flow {
        val prompt = if (language == AppLanguage.TR) {
            """
            Bileşen: ${ingredient.inciName} (${ingredient.commonNameTr})
            CAS: ${ingredient.casNumber}${ingredient.eCode?.let { ", E-Kodu: $it" } ?: ""}
            Kategori: ${ingredient.categoryTr}
            Bilinen Özellikler: ${ingredient.propertiesTr}
            Kullanıcı Hassasiyet Odağı: $sensitivityFocus
            Kullanıcı Sorusu: $userQuestion

            Lütfen kısa, anlaşılır maddelerle Türkçe yanıt ver:
            - Önce yerleşik bilimsel bilgiyi belirt.
            - Ardından belirsiz veya etikette eksik olan noktaları (özellikle konsantrasyon, maruziyet yolu ve kullanım sıklığı) ayırarak açıkla.
            - Tek başına bileşen varlığının ürünü tehlikeli yapmadığını vurgula.
            - Sahte akademik makale veya doğrulanmamış kaynak adı uydurma.
            """.trimIndent()
        } else {
            """
            Ingredient: ${ingredient.inciName} (${ingredient.commonNameEn})
            CAS: ${ingredient.casNumber}${ingredient.eCode?.let { ", E-Code: $it" } ?: ""}
            Category: ${ingredient.categoryEn}
            Known Properties: ${ingredient.propertiesEn}
            User Sensitivity Focus: $sensitivityFocus
            User Question: $userQuestion

            Reply concisely in English with clear sections:
            - Separate established scientific consensus from uncertain or missing label data (concentration, exposure route, usage frequency).
            - Emphasize that ingredient presence alone does not classify a product as dangerous.
            - Do not invent academic citations or references.
            """.trimIndent()
        }

        val fullText = runWithFallback(primaryTextModel, fallbackTextModel) { model ->
            val accumulated = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    emit(accumulated.toString())
                }
            }
            accumulated.toString()
        }
        if (fullText.isBlank()) {
            throw IllegalStateException(
                if (language == AppLanguage.TR) "Yapay zekâ boş yanıt döndürdü." else "AI returned an empty response."
            )
        }
    }

    fun streamProductReportAnswer(
        product: ProductAnalysis,
        userQuestion: String,
        sensitivityFocus: String,
        language: AppLanguage
    ): Flow<String> = flow {
        val ingredientNames = product.ingredients.joinToString(", ") {
            if (it.eCode != null) "${it.inciName} (${it.eCode})" else it.inciName
        }
        val missingTokens = product.unrecognizedTokens.joinToString(", ")
        val prompt = if (language == AppLanguage.TR) {
            """
            Ürün: ${product.productName} (${product.category.name})
            Tanımlanan Bileşenler: $ingredientNames
            Eşleşmeyen Terimler: ${missingTokens.ifBlank { "Yok" }}
            Kullanıcı Hassasiyet Odağı: $sensitivityFocus
            Kullanıcı Sorusu: $userQuestion

            Lütfen Türkçe ve dengeli bir değerlendirme sun:
            1. Üründeki bileşenlerin genel işlevini özetle.
            2. Yerleşik kanıtlar ile etikette eksik/belirsiz olan bilgileri (konsantrasyon/doz, maruziyet yolu, durulama/tüketim koşulları) net ayır.
            3. Bileşen listesine bakarak otomatik "tehlikeli/güvensiz" yargısı verme.
            4. Sahte kaynak veya referans uydurma.
            """.trimIndent()
        } else {
            """
            Product: ${product.productName} (${product.category.name})
            Identified Ingredients: $ingredientNames
            Unrecognized Tokens: ${missingTokens.ifBlank { "None" }}
            User Sensitivity Focus: $sensitivityFocus
            User Question: $userQuestion

            Provide a balanced educational answer in English:
            1. Summarize overall ingredient roles.
            2. Clearly distinguish established science from missing label variables (concentration/dose, exposure route, usage conditions).
            3. Never automatically classify the product as dangerous from ingredient presence alone.
            4. Do not invent scientific citations.
            """.trimIndent()
        }

        val fullText = runWithFallback(primaryTextModel, fallbackTextModel) { model ->
            val accumulated = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    emit(accumulated.toString())
                }
            }
            accumulated.toString()
        }
        if (fullText.isBlank()) {
            throw IllegalStateException(
                if (language == AppLanguage.TR) "Yapay zekâ boş yanıt döndürdü." else "AI returned an empty response."
            )
        }
    }

    fun streamHomeAssistantAnswer(
        userQuestion: String,
        knownIngredients: List<IngredientInfo>,
        sensitivityFocus: String,
        language: AppLanguage
    ): Flow<String> = flow {
        val normQuery = com.example.data.SampleChemRepository.normalizeText(userQuestion)
        val matchedContext = knownIngredients.filter { item ->
            val inci = com.example.data.SampleChemRepository.normalizeText(item.inciName)
            val tr = com.example.data.SampleChemRepository.normalizeText(item.commonNameTr)
            val eCode = item.eCode?.lowercase(Locale.ROOT)
            (inci.length >= 3 && normQuery.contains(inci)) ||
                (tr.length >= 3 && normQuery.contains(tr)) ||
                (eCode != null && normQuery.replace(" ", "").contains(eCode))
        }.take(5)

        val contextBlock = if (matchedContext.isNotEmpty()) {
            matchedContext.joinToString("\n") { ing ->
                "- ${ing.inciName} (${ing.commonNameTr}${ing.eCode?.let { ", $it" } ?: ""}, CAS: ${ing.casNumber}): ${if (language == AppLanguage.TR) ing.propertiesTr else ing.propertiesEn}"
            }
        } else {
            if (language == AppLanguage.TR) {
                "Uygulama sözlüğünde doğrudan eşleşen kayıt bulunmadı; genel bilimsel kimya ve toksikoloji ilkelerine göre yanıtla."
            } else {
                "No direct catalog match was found; answer using established chemistry and toxicology principles."
            }
        }

        val prompt = if (language == AppLanguage.TR) {
            """
            Uygulamadaki Eşleşen Bileşen Bağlamı:
            $contextBlock

            Kullanıcı Hassasiyet Odağı: $sensitivityFocus
            Kullanıcı Sorusu / İncelenen Terim: $userQuestion

            Lütfen CHEM-SCAN kullanıcısına Türkçe, net ve dengeli yanıt ver:
            - Bileşenin veya ürün grubunun ne işe yaradığını kısaca açıkla.
            - Yerleşik bilimsel kanıtlar ile etikette eksik/belirsiz olan noktaları (konsantrasyon/doz, maruziyet yolu, kullanım koşulları) ayır.
            - Bir bileşenin yalnızca varlığının ürünü tehlikeli yapmayacağını unutma.
            - Sahte kaynak, makale veya uydurma CAS numarası verme.
            """.trimIndent()
        } else {
            """
            Matched App Catalog Context:
            $contextBlock

            User Sensitivity Focus: $sensitivityFocus
            User Question / Query: $userQuestion

            Provide a clear, balanced educational answer in English:
            - Explain what the ingredient or product category does.
            - Distinguish established scientific evidence from missing label factors (concentration/dose, exposure route, usage conditions).
            - Never classify a product as dangerous based solely on ingredient presence.
            - Do not invent academic references or fake CAS numbers.
            """.trimIndent()
        }

        val fullText = runWithFallback(primaryTextModel, fallbackTextModel) { model ->
            val accumulated = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    emit(accumulated.toString())
                }
            }
            accumulated.toString()
        }
        if (fullText.isBlank()) {
            throw IllegalStateException(
                if (language == AppLanguage.TR) "Yapay zekâ boş yanıt döndürdü." else "AI returned an empty response."
            )
        }
    }

    private fun defaultRoutesFor(category: ProductCategory): List<ExposureRoute> = when (category) {
        ProductCategory.FOOD_BEVERAGE -> listOf(ExposureRoute.ORAL)
        ProductCategory.COSMETIC -> listOf(ExposureRoute.DERMAL, ExposureRoute.OCULAR)
        ProductCategory.PERSONAL_CARE -> listOf(ExposureRoute.DERMAL, ExposureRoute.OCULAR)
        ProductCategory.HOUSEHOLD_CLEANER -> listOf(ExposureRoute.DERMAL, ExposureRoute.INHALATION, ExposureRoute.OCULAR)
    }

    private suspend fun loadScaledBitmap(context: Context, uri: Uri): Bitmap? = withContext(Dispatchers.IO) {
        val boundsOptions = BitmapFactory.Options().apply { inJustDecodeBounds = true }
        context.contentResolver.openInputStream(uri)?.use { stream ->
            BitmapFactory.decodeStream(stream, null, boundsOptions)
        }

        val width = boundsOptions.outWidth
        val height = boundsOptions.outHeight
        if (width <= 0 || height <= 0) return@withContext null

        var sampleSize = 1
        while ((width / sampleSize) > MAX_IMAGE_DIMENSION_PX || (height / sampleSize) > MAX_IMAGE_DIMENSION_PX) {
            sampleSize *= 2
        }

        val decodeOptions = BitmapFactory.Options().apply {
            inSampleSize = sampleSize
            inPreferredConfig = Bitmap.Config.ARGB_8888
        }

        val decoded = context.contentResolver.openInputStream(uri)?.use { stream ->
            BitmapFactory.decodeStream(stream, null, decodeOptions)
        } ?: return@withContext null

        val maxSide = maxOf(decoded.width, decoded.height)
        if (maxSide <= MAX_IMAGE_DIMENSION_PX) {
            decoded
        } else {
            val scale = MAX_IMAGE_DIMENSION_PX.toFloat() / maxSide.toFloat()
            val targetW = (decoded.width * scale).toInt().coerceAtLeast(1)
            val targetH = (decoded.height * scale).toInt().coerceAtLeast(1)
            Bitmap.createScaledBitmap(decoded, targetW, targetH, true)
        }
    }
}
