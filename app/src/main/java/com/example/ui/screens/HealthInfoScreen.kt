package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.HelpOutline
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AiUiState
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.IngredientInfo
import com.example.model.UserProfileSettings
import com.example.ui.components.AiAssistantCard
import com.example.ui.components.AiBadgeChip
import com.example.ui.components.DemoDataChip
import com.example.ui.components.EvidenceLevelPill
import com.example.ui.components.ExposureRouteChip
import com.example.ui.components.ScientificPrincipleCard
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.EvidenceEstablished
import com.example.ui.theme.EvidenceEstablishedBg
import com.example.ui.theme.EvidenceInsufficient
import com.example.ui.theme.EvidenceInsufficientBg
import com.example.ui.theme.EvidenceLimited
import com.example.ui.theme.EvidenceLimitedBg
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TurquoiseAccent

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun HealthInfoScreen(
    ingredient: IngredientInfo,
    strings: AppStrings,
    settings: UserProfileSettings,
    aiState: AiUiState,
    onAskQuestion: (String) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isTr = settings.language == AppLanguage.TR

    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = strings.healthInfoTitle,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier.testTag("health_info_back_button")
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
                // Ingredient Identity Header Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = DeepNavy)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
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

                            Text(
                                text = ingredient.inciName,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = PureWhite
                            )
                            Text(
                                text = if (isTr) ingredient.commonNameTr else ingredient.commonNameEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = PureWhite.copy(alpha = 0.8f)
                            )

                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                ingredient.eCode?.let { eCode ->
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = TurquoiseAccent.copy(alpha = 0.25f)
                                    ) {
                                        Text(
                                            text = "${strings.eCodeLabel}: $eCode",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PureWhite,
                                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                        )
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = PureWhite.copy(alpha = 0.12f)
                                ) {
                                    Text(
                                        text = "${strings.casLabel}: ${ingredient.casNumber}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = PureWhite,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                    )
                                }
                                ingredient.ecNumber?.let { ec ->
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = PureWhite.copy(alpha = 0.12f)
                                    ) {
                                        Text(
                                            text = "${strings.ecLabel}: $ec",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PureWhite,
                                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                        )
                                    }
                                }
                                ingredient.formula?.let { formula ->
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = PureWhite.copy(alpha = 0.12f)
                                    ) {
                                        Text(
                                            text = "${strings.formulaLabel}: $formula",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PureWhite,
                                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (ingredient.isAiGenerated || settings.showDemoLabels) {
                    item {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            if (ingredient.isAiGenerated) {
                                AiBadgeChip(label = strings.aiBadgeLabel)
                            }
                            if (settings.showDemoLabels && !ingredient.isAiGenerated) {
                                DemoDataChip(label = strings.demoBadge)
                            }
                        }
                    }
                }

                // Non-classification principle
                item {
                    ScientificPrincipleCard(
                        title = strings.nonClassificationTitle,
                        body = strings.nonClassificationBody
                    )
                }

                // Known Properties
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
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
                                    imageVector = Icons.Outlined.Science,
                                    contentDescription = null,
                                    tint = TurquoiseAccent
                                )
                                Text(
                                    text = strings.propertiesTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = if (isTr) ingredient.propertiesTr else ingredient.propertiesEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                // Exposure Routes
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = strings.exposureRoutesTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                ingredient.exposureRoutes.forEach { route ->
                                    ExposureRouteChip(route = route, strings = strings)
                                }
                            }
                        }
                    }
                }

                // Potential Health Effects (Context-dependent)
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = strings.potentialEffectsTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            val effects = if (isTr) ingredient.potentialEffectsTr else ingredient.potentialEffectsEn
                            effects.forEach { effect ->
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(
                                        text = "•",
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = TurquoiseAccent
                                    )
                                    Text(
                                        text = effect,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }

                // Clearly Separated: Established Scientific Evidence
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = EvidenceEstablishedBg),
                        border = BorderStroke(1.dp, EvidenceEstablished.copy(alpha = 0.35f))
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
                                    imageVector = Icons.Outlined.CheckCircle,
                                    contentDescription = null,
                                    tint = EvidenceEstablished
                                )
                                Text(
                                    text = strings.establishedEvidenceTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepNavy
                                )
                            }
                            Text(
                                text = if (isTr) ingredient.establishedEvidenceTr else ingredient.establishedEvidenceEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepNavy
                            )
                        }
                    }
                }

                // Clearly Separated: Uncertain or Insufficient Data
                item {
                    val containerBg = if (settings.showUncertainDataDetails) EvidenceLimitedBg else EvidenceInsufficientBg
                    val iconTint = if (settings.showUncertainDataDetails) EvidenceLimited else EvidenceInsufficient

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = containerBg),
                        border = BorderStroke(1.dp, iconTint.copy(alpha = 0.35f))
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
                                    tint = iconTint
                                )
                                Text(
                                    text = strings.uncertainDataTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepNavy
                                )
                            }
                            Text(
                                text = if (isTr) ingredient.uncertainOrMissingDataTr else ingredient.uncertainOrMissingDataEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepNavy
                            )
                        }
                    }
                }

                // Usage Context Note
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = strings.scientificContextTitle,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isTr) ingredient.contextNoteTr else ingredient.contextNoteEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // AI Scientific Assistant
                item {
                    AiAssistantCard(
                        strings = strings,
                        aiState = aiState,
                        quickPrompts = listOf(
                            strings.aiQuickPromptSensitivity,
                            strings.aiQuickPromptExposure,
                            strings.aiQuickPromptEvidenceGap
                        ),
                        onAskQuestion = onAskQuestion
                    )
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}
