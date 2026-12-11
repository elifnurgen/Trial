package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.rounded.AddPhotoAlternate
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.QrCodeScanner
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.SampleChemRepository
import com.example.model.AiUiState
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.IngredientInfo
import com.example.model.ProductAnalysis
import com.example.model.UserProfileSettings
import com.example.ui.components.AiAssistantCard
import com.example.ui.components.AiBadgeChip
import com.example.ui.components.ChemScanLogoMark
import com.example.ui.components.DemoDataChip
import com.example.ui.components.DemoDisclaimerBanner
import com.example.ui.components.EvidenceLevelPill
import com.example.ui.components.RecentProductCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.EvidenceInsufficient
import com.example.ui.theme.EvidenceInsufficientBg
import com.example.ui.theme.NavySecondary
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TurquoiseAccent
import com.example.ui.theme.TurquoiseBright
import com.example.ui.theme.TurquoiseSoftBg

@Composable
fun HomeScreen(
    strings: AppStrings,
    settings: UserProfileSettings,
    allIngredients: List<IngredientInfo>,
    discoveredIngredients: List<IngredientInfo>,
    recentProducts: List<ProductAnalysis>,
    homeAiState: AiUiState,
    homeResearchState: AiUiState,
    onAskHomeAi: (String) -> Unit,
    onResearchAndAddIngredient: (String) -> Unit,
    onScanProductClick: () -> Unit,
    onImagePickedForScan: (Uri) -> Unit,
    onManualEntryClick: () -> Unit,
    onSearchAnalyzeInScanner: (String) -> Unit,
    onProductClick: (String) -> Unit,
    onIngredientClick: (IngredientInfo) -> Unit,
    onSeeAllHistoryClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val fallbackGalleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            onImagePickedForScan(uri)
        }
    }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            onImagePickedForScan(uri)
        }
    }

    var searchQuery by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    val isTr = settings.language == AppLanguage.TR

    val matchingIngredients = remember(searchQuery, discoveredIngredients) {
        if (searchQuery.isBlank()) emptyList()
        else SampleChemRepository.searchIngredients(searchQuery, discoveredIngredients)
    }
    val matchingProducts = remember(searchQuery, recentProducts) {
        if (searchQuery.isBlank()) emptyList() else SampleChemRepository.searchProducts(searchQuery, recentProducts)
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
            // Top Brand Header
            item(key = "home_header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ChemScanLogoMark()
                    if (settings.showDemoLabels) {
                        DemoDataChip(label = "Prototip")
                    }
                }
            }

            // Instant Ingredient / E-Code / Product Search Bar
            item(key = "home_search_bar") {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            text = strings.homeSearchPlaceholder,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = null,
                            tint = TurquoiseAccent
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { searchQuery = "" },
                                modifier = Modifier.testTag("home_search_clear")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Close,
                                    contentDescription = strings.clearSearchLabel
                                )
                            }
                        }
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        focusedBorderColor = TurquoiseAccent,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_search_input")
                )
            }

            if (searchQuery.isNotBlank()) {
                if (matchingIngredients.isNotEmpty()) {
                    item(key = "search_ing_header") {
                        Text(
                            text = "${strings.searchResultsIngredients} (${matchingIngredients.size})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    items(matchingIngredients, key = { "search_ing_${it.id}" }) { ingredient ->
                        HomeIngredientResultCard(
                            ingredient = ingredient,
                            isTr = isTr,
                            strings = strings,
                            onClick = { onIngredientClick(ingredient) }
                        )
                    }
                }

                if (matchingProducts.isNotEmpty()) {
                    item(key = "search_prod_header") {
                        Text(
                            text = "${strings.searchResultsProducts} (${matchingProducts.size})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    items(matchingProducts, key = { "search_prod_${it.id}" }) { product ->
                        RecentProductCard(
                            product = product,
                            strings = strings,
                            showDemoLabel = settings.showDemoLabels,
                            onClick = { onProductClick(product.id) }
                        )
                    }
                }

                if (matchingIngredients.isEmpty()) {
                    item(key = "search_ai_research") {
                        val isResearching = homeResearchState is AiUiState.Loading
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("home_search_ai_research_card"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, TurquoiseAccent.copy(alpha = 0.45f))
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = strings.searchNoResults,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Button(
                                    onClick = {
                                        focusManager.clearFocus()
                                        onResearchAndAddIngredient(searchQuery)
                                    },
                                    enabled = !isResearching,
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = TurquoiseAccent,
                                        contentColor = PureWhite
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(50.dp)
                                        .testTag("home_search_ai_research_button")
                                ) {
                                    if (isResearching) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(18.dp),
                                            color = PureWhite,
                                            strokeWidth = 2.dp
                                        )
                                        Spacer(modifier = Modifier.size(8.dp))
                                        Text(text = strings.homeAiResearchingMsg)
                                    } else {
                                        Icon(
                                            imageVector = Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.size(8.dp))
                                        Text(
                                            text = strings.homeAiResearchAddBtn,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                                if (homeResearchState is AiUiState.Error) {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(10.dp),
                                        color = EvidenceInsufficientBg
                                    ) {
                                        Text(
                                            text = homeResearchState.message,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = EvidenceInsufficient,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                                OutlinedButton(
                                    onClick = { onSearchAnalyzeInScanner(searchQuery) },
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(text = strings.searchAnalyzeManualCta)
                                }
                            }
                        }
                    }
                }

                if (homeAiState !is AiUiState.Idle) {
                    item(key = "search_home_ai_answer") {
                        HomeAiStreamAnswerCard(
                            strings = strings,
                            aiState = homeAiState
                        )
                    }
                }
            } else {
                // Hero Welcome & Primary Scan CTA Card
                item(key = "home_hero") {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = DeepNavy),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            Image(
                                painter = painterResource(id = R.drawable.img_chem_hero),
                                contentDescription = null,
                                contentScale = ContentScale.Crop,
                                alpha = 0.28f,
                                modifier = Modifier.matchParentSize()
                            )
                            Box(
                                modifier = Modifier
                                    .matchParentSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                DeepNavy.copy(alpha = 0.80f),
                                                NavySecondary.copy(alpha = 0.94f)
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier.padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = TurquoiseBright.copy(alpha = 0.16f),
                                    border = BorderStroke(1.dp, TurquoiseBright.copy(alpha = 0.4f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Science,
                                            contentDescription = null,
                                            tint = TurquoiseBright,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = "${allIngredients.size} ${strings.quickStatsLabel}",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = PureWhite
                                        )
                                    }
                                }

                                Text(
                                    text = "${strings.welcomePrefix}, ${settings.userName}",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = PureWhite,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = strings.welcomeSubtitle,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = PureWhite.copy(alpha = 0.85f)
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Button(
                                    onClick = onScanProductClick,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(54.dp)
                                        .testTag("home_scan_product_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = TurquoiseBright,
                                        contentColor = DeepNavy
                                    )
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.QrCodeScanner,
                                        contentDescription = null,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(modifier = Modifier.size(10.dp))
                                    Text(
                                        text = strings.scanProductBtn,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = strings.scanProductDesc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PureWhite.copy(alpha = 0.72f)
                                )
                            }
                        }
                    }
                }

                // Secondary Action Buttons
                item(key = "home_actions") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        HomeActionTile(
                            title = strings.uploadImageBtn,
                            icon = Icons.Rounded.AddPhotoAlternate,
                            accentColor = TurquoiseAccent,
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
                                .testTag("home_upload_image_button")
                        )
                        HomeActionTile(
                            title = strings.manualEntryBtn,
                            icon = Icons.Rounded.EditNote,
                            accentColor = DeepNavy,
                            onClick = onManualEntryClick,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("home_manual_entry_button")
                        )
                    }
                }

                // Home Screen AI Chemistry Assistant
                item(key = "home_ai_assistant") {
                    AiAssistantCard(
                        strings = strings,
                        aiState = homeAiState,
                        quickPrompts = listOf(
                            strings.homeAiQuickPrompt1,
                            strings.homeAiQuickPrompt2,
                            strings.homeAiQuickPrompt3
                        ),
                        onAskQuestion = onAskHomeAi,
                        title = strings.homeAiTitle,
                        subtitle = strings.homeAiSubtitle,
                        placeholder = strings.homeAiPlaceholder,
                        researchButtonLabel = strings.homeAiResearchAddBtn,
                        isResearching = homeResearchState is AiUiState.Loading,
                        onResearchClick = onResearchAndAddIngredient,
                        modifier = Modifier.testTag("home_ai_assistant_card")
                    )
                }

                // AI-Researched & Added Ingredients Catalog Section
                if (discoveredIngredients.isNotEmpty()) {
                    item(key = "home_ai_added_header") {
                        SectionHeader(
                            title = "${strings.homeAiAddedSectionTitle} (${discoveredIngredients.size})"
                        )
                    }
                    items(discoveredIngredients, key = { "home_ai_ing_${it.id}" }) { ingredient ->
                        HomeIngredientResultCard(
                            ingredient = ingredient,
                            isTr = isTr,
                            strings = strings,
                            onClick = { onIngredientClick(ingredient) }
                        )
                    }
                }

                if (settings.showDemoLabels) {
                    item(key = "home_demo_banner") {
                        DemoDisclaimerBanner(
                            title = strings.demoBannerTitle,
                            body = strings.demoBannerBody
                        )
                    }
                }

                item(key = "home_recent_header") {
                    SectionHeader(
                        title = strings.recentAnalysesTitle,
                        actionLabel = strings.seeAllBtn,
                        onActionClick = onSeeAllHistoryClick
                    )
                }

                items(recentProducts.take(4), key = { it.id }) { product ->
                    RecentProductCard(
                        product = product,
                        strings = strings,
                        showDemoLabel = settings.showDemoLabels,
                        onClick = { onProductClick(product.id) }
                    )
                }
            }

            item(key = "home_bottom_space") { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun HomeActionTile(
    title: String,
    icon: ImageVector,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .height(112.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(TurquoiseSoftBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = accentColor,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun HomeIngredientResultCard(
    ingredient: IngredientInfo,
    isTr: Boolean,
    strings: AppStrings,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("home_ingredient_card_${ingredient.id}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = 1.dp,
            color = if (ingredient.isAiGenerated) {
                TurquoiseAccent.copy(alpha = 0.45f)
            } else {
                MaterialTheme.colorScheme.outline
            }
        )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                if (ingredient.isAiGenerated) {
                    AiBadgeChip(label = strings.homeAiAddedBadge)
                }
                Text(
                    text = ingredient.inciName,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isTr) ingredient.commonNameTr else ingredient.commonNameEn,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                val codeBadge = listOfNotNull(
                    ingredient.eCode?.let { "${strings.eCodeLabel}: $it" },
                    "${strings.casLabel}: ${ingredient.casNumber}"
                ).joinToString(" • ")
                Text(
                    text = codeBadge,
                    style = MaterialTheme.typography.labelSmall,
                    color = TurquoiseAccent
                )
            }
            EvidenceLevelPill(level = ingredient.evidenceLevel, strings = strings)
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = strings.healthInfoTitle,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun HomeAiStreamAnswerCard(
    strings: AppStrings,
    aiState: AiUiState
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("home_search_ai_answer_card"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, TurquoiseAccent.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            when (aiState) {
                is AiUiState.Idle -> Unit
                is AiUiState.Loading -> {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = TurquoiseAccent
                        )
                        Text(
                            text = strings.aiThinkingMsg,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
                is AiUiState.Streaming -> {
                    AiBadgeChip(label = strings.aiBadgeLabel)
                    Text(
                        text = aiState.text,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                is AiUiState.Success -> {
                    AiBadgeChip(label = strings.aiBadgeLabel)
                    Text(
                        text = aiState.text,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = strings.aiDisclaimerNote,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                is AiUiState.Error -> {
                    Text(
                        text = aiState.message,
                        style = MaterialTheme.typography.bodySmall,
                        color = EvidenceInsufficient
                    )
                }
            }
        }
    }
}

