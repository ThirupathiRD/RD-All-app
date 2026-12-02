package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val RdLynxDarkColorScheme = darkColorScheme(
    primary = ElectricPurple,
    onPrimary = PureWhite,
    primaryContainer = DeepPurple,
    onPrimaryContainer = SoftLavender,
    secondary = CyberBlue,
    onSecondary = PureWhite,
    secondaryContainer = CobaltBlue,
    onSecondaryContainer = IceBlue,
    tertiary = IceBlue,
    onTertiary = ObsidianBlack,
    tertiaryContainer = SurfaceCardElevated,
    onTertiaryContainer = PureWhite,
    background = ObsidianBlack,
    onBackground = PureWhite,
    surface = SurfaceDark,
    onSurface = PureWhite,
    surfaceVariant = SurfaceCard,
    onSurfaceVariant = CloudWhite,
    surfaceContainerLowest = ObsidianBlack,
    surfaceContainerLow = SurfaceDark,
    surfaceContainer = SurfaceCard,
    surfaceContainerHigh = SurfaceCardElevated,
    surfaceContainerHighest = SurfaceCardElevated,
    outline = OutlineSubtle,
    outlineVariant = OutlineSubtle,
)

@Composable
fun RdLynxTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = RdLynxDarkColorScheme,
        typography = RdLynxTypography,
        shapes = RdLynxShapes,
        content = content,
    )
}
