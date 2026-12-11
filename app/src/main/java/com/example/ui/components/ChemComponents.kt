package com.example.ui.components

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Biotech
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.rounded.Air
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Hexagon
import androidx.compose.material.icons.rounded.PanTool
import androidx.compose.material.icons.rounded.RemoveRedEye
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.SuggestionChipDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalFocusManager
import coil.compose.AsyncImage
import com.example.model.AiUiState
import com.example.model.AnalysisSource
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.EvidenceLevel
import com.example.model.ExposureRoute
import com.example.model.ProductAnalysis
import com.example.ui.theme.DeepNavy
import com.example.ui.theme.DemoNoticeBg
import com.example.ui.theme.DemoNoticeBorder
import com.example.ui.theme.DemoNoticeText
import com.example.ui.theme.EvidenceEstablished
import com.example.ui.theme.EvidenceEstablishedBg
import com.example.ui.theme.EvidenceInsufficient
import com.example.ui.theme.EvidenceInsufficientBg
import com.example.ui.theme.EvidenceLimited
import com.example.ui.theme.EvidenceLimitedBg
import com.example.ui.theme.NavySecondary
import com.example.ui.theme.TurquoiseAccent
import com.example.ui.theme.TurquoiseBright
import com.example.ui.theme.TurquoiseSoftBg

@Composable
fun ChemScanLogoMark(
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(if (compact) 36.dp else 44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(DeepNavy, NavySecondary)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Hexagon,
                contentDescription = null,
                tint = TurquoiseBright.copy(alpha = 0.35f),
                modifier = Modifier.size(if (compact) 28.dp else 34.dp)
            )
            Icon(
                imageVector = Icons.Rounded.Science,
                contentDescription = "CHEM-SCAN Logo",
                tint = Color.White,
                modifier = Modifier.size(if (compact) 18.dp else 22.dp)
            )
        }
        Column {
            Text(
                text = "CHEM-SCAN",
                style = if (compact) MaterialTheme.typography.titleMedium else MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (!compact) {
                Text(
                    text = "MOLECULAR TRANSPARENCY",
                    style = MaterialTheme.typography.labelSmall,
                    color = TurquoiseAccent
                )
            }
        }
    }
}

@Composable
fun DemoDataChip(
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = DemoNoticeBg,
        border = BorderStroke(1.dp, DemoNoticeBorder)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Info,
                contentDescription = null,
                tint = DemoNoticeText,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = DemoNoticeText
            )
        }
    }
}

@Composable
fun DemoDisclaimerBanner(
    title: String,
    body: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = DemoNoticeBg,
        border = BorderStroke(1.dp, DemoNoticeBorder)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Biotech,
                    contentDescription = null,
                    tint = DemoNoticeText,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = DemoNoticeText
                )
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodySmall,
                    color = DemoNoticeText.copy(alpha = 0.9f)
                )
            }
        }
    }
}

@Composable
fun EvidenceLevelPill(
    level: EvidenceLevel,
    strings: AppStrings,
    modifier: Modifier = Modifier
) {
    val (label, fg, bg) = when (level) {
        EvidenceLevel.ESTABLISHED -> Triple(strings.evidenceEstablished, EvidenceEstablished, EvidenceEstablishedBg)
        EvidenceLevel.LIMITED -> Triple(strings.evidenceLimited, EvidenceLimited, EvidenceLimitedBg)
        EvidenceLevel.INSUFFICIENT -> Triple(strings.evidenceInsufficient, EvidenceInsufficient, EvidenceInsufficientBg)
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = bg
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(fg)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = fg
            )
        }
    }
}

@Composable
fun ExposureRouteChip(
    route: ExposureRoute,
    strings: AppStrings,
    modifier: Modifier = Modifier
) {
    val (label, icon) = when (route) {
        ExposureRoute.DERMAL -> strings.routeDermal to Icons.Rounded.PanTool
        ExposureRoute.INHALATION -> strings.routeInhalation to Icons.Rounded.Air
        ExposureRoute.ORAL -> strings.routeOral to Icons.Rounded.Restaurant
        ExposureRoute.OCULAR -> strings.routeOcular to Icons.Rounded.RemoveRedEye
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = TurquoiseAccent,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun ScientificPrincipleCard(
    title: String,
    body: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = TurquoiseSoftBg,
        border = BorderStroke(1.dp, TurquoiseAccent.copy(alpha = 0.35f))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = Icons.Outlined.VerifiedUser,
                contentDescription = null,
                tint = TurquoiseAccent,
                modifier = Modifier.size(22.dp)
            )
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodySmall,
                    color = DeepNavy.copy(alpha = 0.85f)
                )
            }
        }
    }
}

@Composable
fun ProductThumbnailBox(
    product: ProductAnalysis,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.size(56.dp),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceVariant,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        when {
            !product.imageUriString.isNullOrBlank() -> {
                AsyncImage(
                    model = Uri.parse(product.imageUriString),
                    contentDescription = product.productName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            product.imageResId != null -> {
                Image(
                    painter = painterResource(id = product.imageResId),
                    contentDescription = product.productName,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            else -> {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Icon(
                        imageVector = Icons.Outlined.Science,
                        contentDescription = null,
                        tint = TurquoiseAccent,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun RecentProductCard(
    product: ProductAnalysis,
    strings: AppStrings,
    showDemoLabel: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val sourceText = when (product.sourceType) {
        AnalysisSource.DEMO_SAMPLE -> strings.sourceDemo
        AnalysisSource.PHOTO_DEMO -> strings.sourcePhotoDemo
        AnalysisSource.BARCODE_DEMO -> strings.sourceBarcodeDemo
        AnalysisSource.MANUAL_ENTRY -> strings.sourceManual
        AnalysisSource.AI_VISION -> strings.sourceAiVision
        AnalysisSource.AI_ASSISTED -> strings.sourceAiAssisted
    }
    val isAiOrManual = product.sourceType == AnalysisSource.MANUAL_ENTRY ||
        product.sourceType == AnalysisSource.AI_VISION ||
        product.sourceType == AnalysisSource.AI_ASSISTED

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("product_card_${product.id}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ProductThumbnailBox(product = product)

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = product.productName,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                }
                Text(
                    text = "${product.ingredients.size} ${strings.ingredientsCountSuffix} • ${product.analyzedAtLabel}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (showDemoLabel || isAiOrManual) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = if (isAiOrManual) {
                                TurquoiseSoftBg
                            } else {
                                DemoNoticeBg
                            }
                        ) {
                            Text(
                                text = sourceText,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isAiOrManual) {
                                    TurquoiseAccent
                                } else {
                                    DemoNoticeText
                                },
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = strings.openAnalysisBtn,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun SectionHeader(
    title: String,
    subtitle: String? = null,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
            if (subtitle != null) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        if (actionLabel != null && onActionClick != null) {
            Text(
                text = actionLabel,
                style = MaterialTheme.typography.labelLarge,
                color = TurquoiseAccent,
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .clickable(onClick = onActionClick)
                    .padding(horizontal = 8.dp, vertical = 6.dp)
            )
        }
    }
}

@Composable
fun AiBadgeChip(
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50),
        color = TurquoiseSoftBg,
        border = BorderStroke(1.dp, TurquoiseAccent.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.AutoAwesome,
                contentDescription = null,
                tint = TurquoiseAccent,
                modifier = Modifier.size(14.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.SemiBold,
                color = DeepNavy
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AiAssistantCard(
    strings: AppStrings,
    aiState: AiUiState,
    quickPrompts: List<String>,
    onAskQuestion: (String) -> Unit,
    modifier: Modifier = Modifier,
    title: String = strings.aiAssistantTitle,
    subtitle: String = strings.aiAssistantSubtitle,
    placeholder: String = strings.aiQuestionPlaceholder,
    researchButtonLabel: String? = null,
    isResearching: Boolean = false,
    onResearchClick: ((String) -> Unit)? = null
) {
    var questionInput by rememberSaveable { mutableStateOf("") }
    var lastSubmitted by rememberSaveable { mutableStateOf("") }
    val focusManager = LocalFocusManager.current
    val isBusy = aiState is AiUiState.Loading || aiState is AiUiState.Streaming || isResearching

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, TurquoiseAccent.copy(alpha = 0.45f))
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
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    tint = TurquoiseAccent
                )
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                quickPrompts.forEach { prompt ->
                    SuggestionChip(
                        onClick = {
                            if (!isBusy) {
                                lastSubmitted = prompt
                                onAskQuestion(prompt)
                            }
                        },
                        enabled = !isBusy,
                        label = {
                            Text(
                                text = prompt,
                                style = MaterialTheme.typography.labelSmall
                            )
                        },
                        colors = SuggestionChipDefaults.suggestionChipColors(
                            containerColor = TurquoiseSoftBg,
                            labelColor = DeepNavy
                        )
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = questionInput,
                    onValueChange = { questionInput = it },
                    placeholder = {
                        Text(
                            text = placeholder,
                            style = MaterialTheme.typography.bodySmall
                        )
                    },
                    singleLine = true,
                    enabled = !isBusy,
                    modifier = Modifier
                        .weight(1f)
                        .testTag("ai_question_input"),
                    shape = RoundedCornerShape(12.dp)
                )
                Button(
                    onClick = {
                        val trimmed = questionInput.trim()
                        if (trimmed.isNotEmpty() && !isBusy) {
                            focusManager.clearFocus()
                            lastSubmitted = trimmed
                            onAskQuestion(trimmed)
                        }
                    },
                    enabled = !isBusy && questionInput.isNotBlank(),
                    modifier = Modifier
                        .height(52.dp)
                        .testTag("ai_ask_button"),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DeepNavy,
                        contentColor = Color.White
                    )
                ) {
                    Text(text = strings.aiAskBtn)
                }
            }

            if (researchButtonLabel != null && onResearchClick != null && questionInput.isNotBlank()) {
                OutlinedButton(
                    onClick = {
                        val trimmed = questionInput.trim()
                        if (trimmed.isNotEmpty() && !isBusy) {
                            focusManager.clearFocus()
                            lastSubmitted = trimmed
                            onResearchClick(trimmed)
                        }
                    },
                    enabled = !isBusy,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("home_ai_research_add_button"),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, TurquoiseAccent.copy(alpha = 0.6f))
                ) {
                    if (isResearching) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = TurquoiseAccent
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = strings.homeAiResearchingMsg,
                            color = TurquoiseAccent
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = TurquoiseAccent,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.size(8.dp))
                        Text(
                            text = researchButtonLabel,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            when (aiState) {
                is AiUiState.Idle -> Unit
                is AiUiState.Loading -> {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = TurquoiseSoftBg
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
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
                                color = DeepNavy
                            )
                        }
                    }
                }
                is AiUiState.Streaming -> {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            AiBadgeChip(label = strings.aiBadgeLabel)
                            Text(
                                text = aiState.text,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
                is AiUiState.Success -> {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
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
                    }
                }
                is AiUiState.Error -> {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = EvidenceInsufficientBg,
                        border = BorderStroke(1.dp, EvidenceInsufficient.copy(alpha = 0.4f))
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = aiState.message,
                                style = MaterialTheme.typography.bodySmall,
                                color = EvidenceInsufficient
                            )
                            if (lastSubmitted.isNotBlank()) {
                                OutlinedButton(
                                    onClick = { onAskQuestion(lastSubmitted) },
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(text = strings.aiRetryBtn)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
