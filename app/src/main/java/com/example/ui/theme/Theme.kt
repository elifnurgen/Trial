package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ChemScanLightColors = lightColorScheme(
    primary = DeepNavy,
    onPrimary = PureWhite,
    primaryContainer = CoolSurfaceTint,
    onPrimaryContainer = DeepNavy,
    secondary = TurquoiseAccent,
    onSecondary = PureWhite,
    secondaryContainer = TurquoiseSoftBg,
    onSecondaryContainer = DeepNavy,
    tertiary = NavySecondary,
    onTertiary = PureWhite,
    background = SoftIceWhite,
    onBackground = DeepNavy,
    surface = PureWhite,
    onSurface = DeepNavy,
    surfaceVariant = CoolSurfaceTint,
    onSurfaceVariant = NavyMutedText,
    outline = BorderSlate,
    outlineVariant = ColorTokens.SubtleOutline
)

private val ChemScanDarkColors = darkColorScheme(
    primary = TurquoiseBright,
    onPrimary = DeepNavy,
    primaryContainer = NavySecondary,
    onPrimaryContainer = PureWhite,
    secondary = TurquoiseAccent,
    onSecondary = PureWhite,
    secondaryContainer = DarkSurfaceVariant,
    onSecondaryContainer = TurquoiseSoftBg,
    tertiary = NavyMutedText,
    onTertiary = PureWhite,
    background = DarkBg,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkMutedText,
    outline = NavySecondary,
    outlineVariant = DarkSurfaceVariant
)

private object ColorTokens {
    val SubtleOutline = androidx.compose.ui.graphics.Color(0xFFE2E8F0)
}

val ChemScanShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ChemScanTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) ChemScanDarkColors else ChemScanLightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = ChemScanTypography,
        shapes = ChemScanShapes,
        content = content
    )
}
