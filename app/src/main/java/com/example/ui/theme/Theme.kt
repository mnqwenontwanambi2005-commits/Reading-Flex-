package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ReadingFlexColorScheme = darkColorScheme(
    primary = GoldPrimary,
    onPrimary = ObsidianNight,
    primaryContainer = GoldContainer,
    onPrimaryContainer = OnGoldContainer,
    secondary = TerracottaAmber,
    onSecondary = ObsidianNight,
    secondaryContainer = TerracottaContainer,
    onSecondaryContainer = OnTerracottaContainer,
    tertiary = GoldBright,
    onTertiary = ObsidianNight,
    background = ObsidianNight,
    onBackground = IvoryText,
    surface = ObsidianSurface,
    onSurface = IvoryText,
    surfaceVariant = ObsidianCard,
    onSurfaceVariant = ParchmentText,
    surfaceContainerLowest = ObsidianNight,
    surfaceContainerLow = ObsidianDeep,
    surfaceContainer = ObsidianSurface,
    surfaceContainerHigh = ObsidianCard,
    surfaceContainerHighest = ObsidianElevated,
    outline = ObsidianOutline,
    outlineVariant = ObsidianOutlineSubtle,
    error = ErrorCrimson,
    onError = ObsidianNight,
    errorContainer = ErrorContainerDark,
    onErrorContainer = IvoryText,
)

private val ReadingFlexShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

@Composable
fun ReadingFlexTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = ReadingFlexColorScheme,
        typography = ReadingFlexTypography,
        shapes = ReadingFlexShapes,
        content = content,
    )
}
