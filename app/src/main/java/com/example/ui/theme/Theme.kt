package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ShreeKrishnaDarkColorScheme = darkColorScheme(
    primary = BrushedGold,
    onPrimary = ObsidianBlack,
    primaryContainer = GoldContainerDark,
    onPrimaryContainer = BrightGold,
    secondary = TechCyan,
    onSecondary = ObsidianBlack,
    secondaryContainer = HighlightNavyContainer,
    onSecondaryContainer = IvoryWhite,
    tertiary = WhatsAppGreen,
    onTertiary = ObsidianBlack,
    tertiaryContainer = WhatsAppDarkGreen,
    onTertiaryContainer = WhatsAppGreen,
    background = ObsidianBlack,
    onBackground = IvoryWhite,
    surface = MidnightNavy,
    onSurface = IvoryWhite,
    surfaceVariant = DeepNavySurface,
    onSurfaceVariant = CoolSilver,
    surfaceContainerLow = MidnightNavy,
    surfaceContainer = DeepNavySurface,
    surfaceContainerHigh = ElevatedNavyCard,
    surfaceContainerHighest = HighlightNavyContainer,
    outline = NavyOutline,
    outlineVariant = NavyOutline.copy(alpha = 0.5f),
    error = ErrorRose,
    onError = ObsidianBlack,
    errorContainer = ErrorRoseContainer,
    onErrorContainer = ErrorRose
)

val ShreeKrishnaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ShreeKrishnaMobileTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ShreeKrishnaDarkColorScheme,
        typography = AppTypography,
        shapes = ShreeKrishnaShapes,
        content = content
    )
}
