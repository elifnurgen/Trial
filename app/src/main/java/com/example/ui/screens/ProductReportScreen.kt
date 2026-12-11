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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.ReportProblem
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AiUiState
import com.example.model.AnalysisSource
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.EvidenceLevel
import com.example.model.IngredientInfo
import com.example.model.ProductAnalysis
import com.example.model.UserProfileSettings
import com.example.ui.components.AiAssistantCard
import com.example.ui.components.AiBadgeChip
import com.example.ui.components.DemoDataChip
import com.example.ui.components.DemoDisclaimerBanner
import com.example.ui.components.EvidenceLevelPill
import com.example.ui.components.ExposureRouteChip
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.EvidenceEstablished
import com.example.ui.theme.EvidenceInsufficient
import com.example.ui.theme.EvidenceLimited
import com.example.ui.theme.EvidenceLimitedBg
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TurquoiseAccent
import com.example.ui.theme.TurquoiseSoftBg

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ProductReportScreen(
    product: ProductAnalysis,
    strings: AppStrings,
    settings: UserProfileSettings,
    aiState: AiUiState,
    onAskQuestion: (String) -> Unit,
    onBackClick: () -> Unit,
    onIngredientClick: (IngredientInfo) -> Unit,
    modifier: Modifier = Modifier
) {
    val isTr = settings.language == AppLanguage.TR
    val establishedCount = product.ingredients.count { it.evidenceLevel == EvidenceLevel.ESTABLISHED }
    val limitedCount = product.ingredients.count { it.evidenceLevel == EvidenceLevel.LIMITED }
    val insufficientCount = product.ingredients.count { it.evidenceLevel == EvidenceLevel.INSUFFICIENT } +
        product.unrecognizedTokens.size

    val allExposureRoutes = product.ingredients
        .flatMap { it.exposureRoutes }
        .distinct()

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = strings.reportTitle,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("report_back_button")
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
                if (settings.showDemoLabels && product.isDemoSample) {
                    item {
                        DemoDisclaimerBanner(
                            title = strings.demoBannerTitle,
                            body = strings.demoBannerBody
                        )
                    }
                }

                // Product Report Summary Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = strings.reportSummaryTitle,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = TurquoiseAccent
                                )
                                if (product.isAiAssisted || product.sourceType == AnalysisSource.AI_VISION || product.sourceType == AnalysisSource.AI_ASSISTED) {
                                    AiBadgeChip(label = strings.aiBadgeLabel)
                                } else if (settings.showDemoLabels && product.isDemoSample) {
                                    DemoDataChip(label = strings.demoBadge)
                                }
                            }
                            Text(
                                text = product.productName,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isTr) product.summaryTr else product.summaryEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (allExposureRoutes.isNotEmpty()) {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    allExposureRoutes.forEach { route ->
                                        ExposureRouteChip(route = route, strings = strings)
                                    }
                                }
                            }
                        }
                    }
                }

                // Evidence Level Breakdown Card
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
                            Text(
                                text = strings.evidenceDistributionTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            val total = (establishedCount + limitedCount + insufficientCount).coerceAtLeast(1)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(12.dp)
                                    .clip(RoundedCornerShape(50))
                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                            ) {
                                if (establishedCount > 0) {
                                    Box(
                                        modifier = Modifier
                                            .weight(establishedCount.toFloat() / total)
                                            .fillMaxSize()
                                            .background(EvidenceEstablished)
                                    )
                                }
                                if (limitedCount > 0) {
                                    Box(
                                        modifier = Modifier
                                            .weight(limitedCount.toFloat() / total)
                                            .fillMaxSize()
                                            .background(EvidenceLimited)
                                    )
                                }
                                if (insufficientCount > 0) {
                                    Box(
                                        modifier = Modifier
                                            .weight(insufficientCount.toFloat() / total)
                                            .fillMaxSize()
                                            .background(EvidenceInsufficient)
                                    )
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                EvidenceStatItem(
                                    label = strings.evidenceEstablished,
                                    count = establishedCount,
                                    dotColor = EvidenceEstablished
                                )
                                EvidenceStatItem(
                                    label = strings.evidenceLimited,
                                    count = limitedCount,
                                    dotColor = EvidenceLimited
                                )
                                EvidenceStatItem(
                                    label = strings.evidenceInsufficient,
                                    count = insufficientCount,
                                    dotColor = EvidenceInsufficient
                                )
                            }
                        }
                    }
                }

                // Missing Information & Limitations
                item {
                    val missingList = if (isTr) product.missingInfoTr else product.missingInfoEn
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = EvidenceLimitedBg),
                        border = BorderStroke(1.dp, EvidenceLimited.copy(alpha = 0.35f))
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
                                    imageVector = Icons.Outlined.ReportProblem,
                                    contentDescription = null,
                                    tint = EvidenceLimited
                                )
                                Text(
                                    text = strings.missingInfoTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepNavy
                                )
                            }
                            missingList.forEach { gap ->
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(
                                        text = "•",
                                        fontWeight = FontWeight.Bold,
                                        color = EvidenceLimited
                                    )
                                    Text(
                                        text = gap,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = DeepNavy
                                    )
                                }
                            }
                        }
                    }
                }

                // Risk Assessment Framework (Concentration, Exposure Route, Usage Conditions)
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = TurquoiseSoftBg),
                        border = BorderStroke(1.dp, TurquoiseAccent.copy(alpha = 0.4f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Balance,
                                    contentDescription = null,
                                    tint = TurquoiseAccent
                                )
                                Text(
                                    text = strings.riskFrameworkTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepNavy
                                )
                            }
                            Text(
                                text = strings.riskFrameworkBody,
                                style = MaterialTheme.typography.bodySmall,
                                color = DeepNavy.copy(alpha = 0.9f)
                            )
                            FactorRow(text = strings.concentrationFactor)
                            FactorRow(text = strings.exposureRouteFactor)
                            FactorRow(text = strings.usageConditionFactor)
                        }
                    }
                }

                // AI Scientific Assistant for Product Report
                item {
                    AiAssistantCard(
                        strings = strings,
                        aiState = aiState,
                        quickPrompts = listOf(
                            strings.aiQuickPromptReportUsage,
                            strings.aiQuickPromptExposure,
                            strings.aiQuickPromptEvidenceGap
                        ),
                        onAskQuestion = onAskQuestion
                    )
                }

                // Ingredients in Report
                item {
                    Text(
                        text = "${strings.ingredientsInReportTitle} (${product.ingredients.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(product.ingredients, key = { it.id }) { ingredient ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onIngredientClick(ingredient) },
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                Text(
                                    text = ingredient.inciName,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "${strings.casLabel}: ${ingredient.casNumber}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            EvidenceLevelPill(level = ingredient.evidenceLevel, strings = strings)
                            Spacer(modifier = Modifier.size(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = strings.healthInfoTitle,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}

@Composable
private fun EvidenceStatItem(
    label: String,
    count: Int,
    dotColor: Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(dotColor)
            )
            Text(
                text = count.toString(),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun FactorRow(text: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        color = PureWhite
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Outlined.Science,
                contentDescription = null,
                tint = TurquoiseAccent,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = DeepNavy
            )
        }
    }
}
