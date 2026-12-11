package com.example.ui.screens

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.QrCode2
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CleanHands
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Fastfood
import androidx.compose.material.icons.rounded.LocalDrink
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import coil.compose.AsyncImage
import com.example.data.SampleChemRepository
import com.example.model.AiUiState
import com.example.model.AppStrings
import com.example.model.IngredientInfo
import com.example.model.ProductCategory
import com.example.ui.components.CameraCaptureDialog
import com.example.ui.components.DemoDisclaimerBanner
import com.example.ui.components.createPermanentCaptureFile
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.EvidenceInsufficient
import com.example.ui.theme.EvidenceInsufficientBg
import com.example.ui.theme.EvidenceLimited
import com.example.ui.theme.EvidenceLimitedBg
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TurquoiseAccent
import com.example.ui.theme.TurquoiseBright
import com.example.ui.theme.TurquoiseSoftBg
import com.example.viewmodel.ScannerUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProductScannerScreen(
    strings: AppStrings,
    state: ScannerUiState,
    extraCatalog: List<IngredientInfo> = emptyList(),
    onImagePicked: (Uri?) -> Unit,
    onReadImageWithAi: () -> Unit,
    onCategorySelected: (ProductCategory) -> Unit,
    onLoadSampleCleanser: () -> Unit,
    onLoadSampleDetergent: () -> Unit,
    onLoadSampleBeverage: () -> Unit,
    onLoadSampleSnack: () -> Unit,
    onLoadSampleToothpaste: () -> Unit,
    onBarcodeChanged: (String) -> Unit,
    onLookupBarcode: (String) -> Unit,
    onProductNameChanged: (String) -> Unit,
    onManualIngredientsChanged: (String) -> Unit,
    onAppendIngredient: (String) -> Unit,
    onSetFeedback: (String?) -> Unit,
    onAnalyzeClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    var pendingCaptureUriString by rememberSaveable { mutableStateOf<String?>(null) }
    var showInAppCamera by rememberSaveable { mutableStateOf(false) }

    val lastToken = remember(state.manualIngredientsInput) {
        state.manualIngredientsInput.substringAfterLast(",").trim()
    }
    val tokenSuggestions = remember(lastToken, extraCatalog) {
        if (lastToken.length >= 2) {
            SampleChemRepository.searchIngredients(lastToken, extraCatalog).take(5)
        } else {
            emptyList()
        }
    }

    val takePictureLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        val captured = pendingCaptureUriString?.let { Uri.parse(it) }
        if (success && captured != null) {
            onImagePicked(captured)
        }
        pendingCaptureUriString = null
    }

    fun launchSystemCamera() {
        val uri = createTempCaptureUri(context)
        pendingCaptureUriString = uri.toString()
        runCatching {
            takePictureLauncher.launch(uri)
        }.onFailure {
            pendingCaptureUriString = null
            onSetFeedback(strings.cameraInitError)
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            showInAppCamera = true
        } else {
            onSetFeedback(strings.cameraPermissionDenied)
        }
    }

    val fallbackGalleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            onImagePicked(uri)
        }
    }

    val documentPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            onImagePicked(uri)
        }
    }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            onImagePicked(uri)
        }
    }

    if (showInAppCamera) {
        CameraCaptureDialog(
            strings = strings,
            onImageCaptured = { capturedUri ->
                showInAppCamera = false
                onImagePicked(capturedUri)
            },
            onFallbackToSystemCamera = {
                showInAppCamera = false
                launchSystemCamera()
            },
            onDismiss = { showInAppCamera = false }
        )
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header
            item(key = "scanner_header") {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = strings.scannerTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = strings.scannerIntro,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Explicit OCR & Barcode Prototype Disclosure
            item(key = "scanner_ocr_disclosure") {
                DemoDisclaimerBanner(
                    title = strings.ocrDisclosureTitle,
                    body = strings.ocrDisclosureBody
                )
            }

            // Photo Capture & Gallery Upload Card
            item(key = "scanner_photo_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = strings.uploadedImageTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(180.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            when {
                                !state.selectedImageUri.isNullOrBlank() -> {
                                    AsyncImage(
                                        model = Uri.parse(state.selectedImageUri),
                                        contentDescription = strings.uploadedImageTitle,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                state.selectedSampleImageRes != null -> {
                                    Image(
                                        painter = painterResource(id = state.selectedSampleImageRes),
                                        contentDescription = strings.uploadedImageTitle,
                                        contentScale = ContentScale.Fit,
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(10.dp)
                                    )
                                }
                                else -> {
                                    Column(
                                        modifier = Modifier.padding(20.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.PhotoLibrary,
                                            contentDescription = null,
                                            tint = TurquoiseAccent,
                                            modifier = Modifier.size(34.dp)
                                        )
                                        Text(
                                            text = strings.noImageSelected,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    val granted = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.CAMERA
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (granted) {
                                        showInAppCamera = true
                                    } else {
                                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("scanner_take_photo_button"),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.CameraAlt,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.size(6.dp))
                                Text(text = strings.takePhotoBtn)
                            }

                            Button(
                                onClick = {
                                    runCatching {
                                        photoPickerLauncher.launch(
                                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                        )
                                    }.onFailure {
                                        fallbackGalleryLauncher.launch("image/*")
                                    }
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("scanner_pick_image_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DeepNavy,
                                    contentColor = PureWhite
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.PhotoLibrary,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.size(6.dp))
                                Text(text = strings.pickFromGalleryBtn)
                            }
                        }

                        OutlinedButton(
                            onClick = {
                                runCatching {
                                    documentPickerLauncher.launch(arrayOf("image/*"))
                                }.onFailure {
                                    fallbackGalleryLauncher.launch("image/*")
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .testTag("scanner_browse_device_photos_button"),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FolderOpen,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                                tint = TurquoiseAccent
                            )
                            Spacer(modifier = Modifier.size(8.dp))
                            Text(text = strings.browseDeviceFilesBtn)
                        }

                        if (!state.selectedImageUri.isNullOrBlank()) {
                            Button(
                                onClick = onReadImageWithAi,
                                enabled = !state.isAiReadingLabel,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("scanner_ai_read_label_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = TurquoiseAccent,
                                    contentColor = PureWhite
                                )
                            ) {
                                if (state.isAiReadingLabel) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(18.dp),
                                        color = PureWhite,
                                        strokeWidth = 2.dp
                                    )
                                    Spacer(modifier = Modifier.size(8.dp))
                                    Text(text = strings.aiReadingLabelMsg)
                                } else {
                                    Icon(
                                        imageVector = Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.size(8.dp))
                                    Text(
                                        text = strings.aiReadLabelBtn,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }

                            when (val aiStatus = state.aiLabelStatus) {
                                is AiUiState.Success -> {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(10.dp),
                                        color = TurquoiseSoftBg
                                    ) {
                                        Text(
                                            text = aiStatus.text,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = DeepNavy,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                                is AiUiState.Error -> {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(10.dp),
                                        color = EvidenceInsufficientBg
                                    ) {
                                        Text(
                                            text = aiStatus.message,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = EvidenceInsufficient,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                                else -> Unit
                            }
                        }

                        Text(
                            text = strings.loadSampleLabelTitle,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            FilterChip(
                                selected = state.loadedDemoProductId == "demo_cola_beverage",
                                onClick = onLoadSampleBeverage,
                                label = { Text(strings.sampleBeverageBtn) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.LocalDrink,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = TurquoiseSoftBg,
                                    selectedLabelColor = DeepNavy
                                )
                            )
                            FilterChip(
                                selected = state.loadedDemoProductId == "demo_packaged_snack",
                                onClick = onLoadSampleSnack,
                                label = { Text(strings.sampleSnackBtn) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.Fastfood,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = TurquoiseSoftBg,
                                    selectedLabelColor = DeepNavy
                                )
                            )
                            FilterChip(
                                selected = state.loadedDemoProductId == "demo_cleanser",
                                onClick = onLoadSampleCleanser,
                                label = { Text(strings.sampleCleanserBtn) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.Spa,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = TurquoiseSoftBg,
                                    selectedLabelColor = DeepNavy
                                )
                            )
                            FilterChip(
                                selected = state.loadedDemoProductId == "demo_toothpaste",
                                onClick = onLoadSampleToothpaste,
                                label = { Text(strings.sampleToothpasteBtn) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = TurquoiseSoftBg,
                                    selectedLabelColor = DeepNavy
                                )
                            )
                            FilterChip(
                                selected = state.loadedDemoProductId == "demo_surface_cleaner",
                                onClick = onLoadSampleDetergent,
                                label = { Text(strings.sampleDetergentBtn) },
                                leadingIcon = {
                                    Icon(
                                        imageVector = Icons.Rounded.CleanHands,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = TurquoiseSoftBg,
                                    selectedLabelColor = DeepNavy
                                )
                            )
                        }
                    }
                }
            }

            // Barcode Scanning Interface Card
            item(key = "scanner_barcode_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.QrCodeScanner,
                                contentDescription = null,
                                tint = TurquoiseAccent
                            )
                            Text(
                                text = strings.barcodeSectionTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(100.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(DeepNavy),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize().padding(18.dp)) {
                                val cornerLen = 20.dp.toPx()
                                val stroke = 3.dp.toPx()
                                drawLine(TurquoiseBright, Offset(0f, 0f), Offset(cornerLen, 0f), stroke, StrokeCap.Round)
                                drawLine(TurquoiseBright, Offset(0f, 0f), Offset(0f, cornerLen), stroke, StrokeCap.Round)
                                drawLine(TurquoiseBright, Offset(size.width, 0f), Offset(size.width - cornerLen, 0f), stroke, StrokeCap.Round)
                                drawLine(TurquoiseBright, Offset(size.width, 0f), Offset(size.width, cornerLen), stroke, StrokeCap.Round)
                                drawLine(TurquoiseBright, Offset(0f, size.height), Offset(cornerLen, size.height), stroke, StrokeCap.Round)
                                drawLine(TurquoiseBright, Offset(0f, size.height), Offset(0f, size.height - cornerLen), stroke, StrokeCap.Round)
                                drawLine(TurquoiseBright, Offset(size.width, size.height), Offset(size.width - cornerLen, size.height), stroke, StrokeCap.Round)
                                drawLine(TurquoiseBright, Offset(size.width, size.height), Offset(size.width, size.height - cornerLen), stroke, StrokeCap.Round)
                                drawLine(
                                    color = TurquoiseBright.copy(alpha = 0.7f),
                                    start = Offset(12f, size.height / 2f),
                                    end = Offset(size.width - 12f, size.height / 2f),
                                    strokeWidth = 2.dp.toPx(),
                                    cap = StrokeCap.Round
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    imageVector = Icons.Outlined.QrCode2,
                                    contentDescription = null,
                                    tint = PureWhite.copy(alpha = 0.85f),
                                    modifier = Modifier.size(32.dp)
                                )
                                Text(
                                    text = state.barcodeInput.ifBlank { "EAN-13 / GTIN" },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TurquoiseBright
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = state.barcodeInput,
                                onValueChange = onBarcodeChanged,
                                placeholder = { Text(strings.barcodePlaceholder) },
                                singleLine = true,
                                trailingIcon = {
                                    if (state.barcodeInput.isNotEmpty()) {
                                        IconButton(onClick = { onBarcodeChanged("") }) {
                                            Icon(
                                                imageVector = Icons.Rounded.Close,
                                                contentDescription = strings.clearSearchLabel
                                            )
                                        }
                                    }
                                },
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                                keyboardActions = KeyboardActions(
                                    onSearch = {
                                        focusManager.clearFocus()
                                        onLookupBarcode(state.barcodeInput)
                                    }
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("scanner_barcode_input"),
                                shape = RoundedCornerShape(12.dp)
                            )
                            Button(
                                onClick = {
                                    focusManager.clearFocus()
                                    onLookupBarcode(state.barcodeInput)
                                },
                                modifier = Modifier
                                    .height(54.dp)
                                    .testTag("scanner_barcode_lookup_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = TurquoiseAccent,
                                    contentColor = PureWhite
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Search,
                                    contentDescription = strings.barcodeLookupBtn
                                )
                            }
                        }

                        Text(
                            text = strings.barcodeSampleChipsLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            listOf(
                                "8690005551122",
                                "8690004442233",
                                "8690001234567",
                                "8690007654321",
                                "8690003338899"
                            ).forEach { code ->
                                FilterChip(
                                    selected = state.barcodeInput == code,
                                    onClick = { onLookupBarcode(code) },
                                    label = {
                                        Text(
                                            text = code,
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    }
                                )
                            }
                        }
                    }
                }
            }

            // Manual Ingredient Entry Card
            item(key = "scanner_manual_card") {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = strings.manualSectionTitle,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )

                        Text(
                            text = strings.productCategoryLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val categoryOptions = listOf(
                                ProductCategory.FOOD_BEVERAGE to strings.categoryFood,
                                ProductCategory.COSMETIC to strings.categoryCosmetic,
                                ProductCategory.PERSONAL_CARE to strings.categoryPersonalCare,
                                ProductCategory.HOUSEHOLD_CLEANER to strings.categoryCleaner
                            )
                            categoryOptions.forEach { (cat, label) ->
                                FilterChip(
                                    selected = state.selectedCategory == cat,
                                    onClick = { onCategorySelected(cat) },
                                    label = { Text(label) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = TurquoiseSoftBg,
                                        selectedLabelColor = DeepNavy
                                    )
                                )
                            }
                        }

                        OutlinedTextField(
                            value = state.productNameInput,
                            onValueChange = onProductNameChanged,
                            label = { Text(strings.productNameLabel) },
                            placeholder = { Text(strings.productNamePlaceholder) },
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("scanner_product_name_input"),
                            shape = RoundedCornerShape(12.dp)
                        )

                        OutlinedTextField(
                            value = state.manualIngredientsInput,
                            onValueChange = onManualIngredientsChanged,
                            label = { Text(strings.ingredientsInputLabel) },
                            placeholder = { Text(strings.ingredientsInputPlaceholder) },
                            minLines = 4,
                            maxLines = 7,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("scanner_ingredients_input"),
                            shape = RoundedCornerShape(12.dp)
                        )

                        if (tokenSuggestions.isNotEmpty()) {
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                tokenSuggestions.forEach { item ->
                                    val insertVal = item.eCode ?: item.inciName
                                    AssistChip(
                                        onClick = { onAppendIngredient(insertVal) },
                                        label = {
                                            Text(
                                                text = if (item.eCode != null) "${item.eCode} • ${item.inciName}" else item.inciName,
                                                style = MaterialTheme.typography.labelSmall
                                            )
                                        }
                                    )
                                }
                            }
                        }

                        if (!state.inlineFeedback.isNullOrBlank()) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = EvidenceLimitedBg
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Info,
                                        contentDescription = null,
                                        tint = EvidenceLimited,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = state.inlineFeedback,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = EvidenceLimited
                                    )
                                }
                            }
                        }

                        Button(
                            onClick = onAnalyzeClick,
                            enabled = !state.isAnalyzing,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(54.dp)
                                .testTag("scanner_analyze_button"),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DeepNavy,
                                contentColor = PureWhite
                            )
                        ) {
                            if (state.isAnalyzing) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    color = PureWhite,
                                    strokeWidth = 2.dp
                                )
                                Spacer(modifier = Modifier.size(10.dp))
                                Text(text = strings.analyzingBtn)
                            } else {
                                Icon(
                                    imageVector = Icons.Rounded.Science,
                                    contentDescription = null,
                                    tint = TurquoiseBright
                                )
                                Spacer(modifier = Modifier.size(8.dp))
                                Text(
                                    text = strings.analyzeProductBtn,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

private fun createTempCaptureUri(context: Context): Uri {
    val imageFile = createPermanentCaptureFile(context)
    return FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        imageFile
    )
}
