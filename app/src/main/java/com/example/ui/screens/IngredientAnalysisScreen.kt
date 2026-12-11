package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AiUiState
import com.example.model.AnalysisSource
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.IngredientInfo
import com.example.model.ProductAnalysis
import com.example.model.UserProfileSettings
import com.example.ui.components.AiBadgeChip
import com.example.ui.components.DemoDataChip
import com.example.ui.components.EvidenceLevelPill
import com.example.ui.components.ProductThumbnailBox
import com.example.ui.components.ScientificPrincipleCard
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.EvidenceInsufficient
import com.example.ui.theme.EvidenceInsufficientBg
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TurquoiseAccent

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun IngredientAnalysisScreen(
    product: ProductAnalysis,
    strings: AppStrings,
    settings: UserProfileSettings,
    enrichmentAiState: AiUiState,
    onBackClick: () -> Unit,
    onIngredientClick: (IngredientInfo) -> Unit,
    onOpenReportClick: () -> Unit,
    onEnrichWithAi: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isTr = settings.language == AppLanguage.TR

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = strings.analysisTitle,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("analysis_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = strings.backLabel
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Product Summary Header Card
                item {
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
                                horizontalArrangement = Arrangement.spacedBy(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                ProductThumbnailBox(product = product)
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = product.productName,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = product.brandOrType,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    if (!product.barcode.isNullOrBlank()) {
                                        Text(
                                            text = "EAN: ${product.barcode}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = TurquoiseAccent
                                        )
                                    }
                                }
                            }

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (settings.showDemoLabels && product.isDemoSample && !product.isAiAssisted) {
                                    DemoDataChip(label = strings.demoBadge)
                                }
                                if (product.isAiAssisted || product.sourceType == AnalysisSource.AI_VISION || product.sourceType == AnalysisSource.AI_ASSISTED) {
                                    AiBadgeChip(label = strings.aiBadgeLabel)
                                }
                            }

                            Button(
                                onClick = onOpenReportClick,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("analysis_open_report_button"),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = DeepNavy,
                                    contentColor = PureWhite
                                )
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Assessment,
                                    contentDescription = null
                                )
                                Spacer(modifier = Modifier.size(8.dp))
                                Text(
                                    text = strings.viewProductReportBtn,
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }

                // Non-classification scientific reminder
                item {
                    ScientificPrincipleCard(
                        title = strings.nonClassificationTitle,
                        body = strings.nonClassificationBody
                    )
                }

                // Section Title
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(
                            text = "${strings.detectedIngredientsTitle} (${product.ingredients.size})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = strings.tapIngredientHint,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Ingredient List
                items(product.ingredients, key = { it.id }) { ingredient ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ingredient_item_${ingredient.id}")
                            .clickable { onIngredientClick(ingredient) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            modifier = Modifier.padding(15.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = ingredient.inciName,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = if (isTr) ingredient.commonNameTr else ingredient.commonNameEn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = strings.healthInfoTitle,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (ingredient.isAiGenerated) {
                                    AiBadgeChip(label = strings.aiBadgeLabel)
                                }
                                ingredient.eCode?.let { eCode ->
                                    IdentifierBadge(text = "${strings.eCodeLabel}: $eCode")
                                }
                                IdentifierBadge(text = "${strings.casLabel}: ${ingredient.casNumber}")
                                ingredient.ecNumber?.let { ec ->
                                    IdentifierBadge(text = "${strings.ecLabel}: $ec")
                                }
                                ingredient.formula?.let { formula ->
                                    IdentifierBadge(text = formula)
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (isTr) ingredient.categoryTr else ingredient.categoryEn,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = TurquoiseAccent
                                )
                                EvidenceLevelPill(level = ingredient.evidenceLevel, strings = strings)
                            }
                        }
                    }
                }

                // Unmatched / Missing Tokens Card
                if (product.unrecognizedTokens.isNotEmpty()) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = EvidenceInsufficientBg),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.HelpOutline,
                                        contentDescription = null,
                                        tint = EvidenceInsufficient
                                    )
                                    Text(
                                        text = strings.unrecognizedTitle,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = DeepNavy
                                    )
                                }
                                Text(
                                    text = strings.unrecognizedHint,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = EvidenceInsufficient
                                )
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    product.unrecognizedTokens.forEach { token ->
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = PureWhite,
                                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                                        ) {
                                            Text(
                                                text = token,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = DeepNavy,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                            )
                                        }
                                    }
                                }

                                val isEnriching = enrichmentAiState is AiUiState.Loading
                                Button(
                                    onClick = onEnrichWithAi,
                                    enabled = !isEnriching,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("analysis_ai_enrich_button"),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = TurquoiseAccent,
                                        contentColor = PureWhite
                                    )
                                ) {
                                    if (isEnriching) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(18.dp),
                                            color = PureWhite,
                                            strokeWidth = 2.dp
                                        )
                                        Spacer(modifier = Modifier.size(8.dp))
                                        Text(text = strings.aiEnrichingMsg)
                                    } else {
                                        Icon(
                                            imageVector = Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.size(8.dp))
                                        Text(
                                            text = strings.aiEnrichUnrecognizedBtn,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }

                                if (enrichmentAiState is AiUiState.Error) {
                                    Text(
                                        text = enrichmentAiState.message,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = EvidenceInsufficient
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
}

@Composable
private fun IdentifierBadge(text: String) {
    Box(
        modifier = Modifier
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(6.dp)
            )
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
