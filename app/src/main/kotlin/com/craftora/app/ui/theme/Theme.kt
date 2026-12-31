package com.craftora.app.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

private val CraftoraDarkColorScheme = darkColorScheme(
    primary = CraftoraTerracotta,
    onPrimary = CraftoraCream,
    primaryContainer = CraftoraDarkSurfaceVariant,
    onPrimaryContainer = CraftoraCream,
    secondary = CraftoraWarmOchre,
    onSecondary = CraftoraDarkBackground,
    secondaryContainer = CraftoraDarkSurface,
    onSecondaryContainer = CraftoraSand,
    tertiary = CraftoraUmber,
    onTertiary = CraftoraCream,
    tertiaryContainer = CraftoraDarkSurfaceVariant,
    onTertiaryContainer = CraftoraSand,
    background = CraftoraDarkBackground,
    onBackground = CraftoraCream,
    surface = CraftoraDarkSurface,
    onSurface = CraftoraCream,
    surfaceVariant = CraftoraDarkSurfaceVariant,
    onSurfaceVariant = CraftoraSand,
    surfaceContainerLowest = CraftoraDarkBackground,
    surfaceContainerLow = CraftoraDarkSurface,
    surfaceContainer = CraftoraDarkSurface,
    surfaceContainerHigh = CraftoraDarkSurfaceVariant,
    surfaceContainerHighest = CraftoraUmber,
    outline = CraftoraUmber,
    outlineVariant = CraftoraDarkSurfaceVariant,
    error = CraftoraErrorDark,
    onError = CraftoraOnErrorDark,
    scrim = CraftoraScrim
)

private val CraftoraLightColorScheme = lightColorScheme(
    primary = CraftoraTerracotta,
    onPrimary = CraftoraCream,
    primaryContainer = CraftoraLightPrimaryContainer,
    onPrimaryContainer = CraftoraDarkBackground,
    secondary = CraftoraUmber,
    onSecondary = CraftoraCream,
    secondaryContainer = CraftoraLightSecondaryContainer,
    onSecondaryContainer = CraftoraDarkBackground,
    tertiary = CraftoraWarmOchre,
    onTertiary = CraftoraDarkBackground,
    tertiaryContainer = CraftoraLightSurfaceVariant,
    onTertiaryContainer = CraftoraDarkBackground,
    background = CraftoraLightBackground,
    onBackground = CraftoraLightOnBackground,
    surface = CraftoraLightSurface,
    onSurface = CraftoraLightOnBackground,
    surfaceVariant = CraftoraLightSurfaceVariant,
    onSurfaceVariant = CraftoraLightOnSurfaceVariant,
    surfaceContainerLowest = CraftoraLightBackground,
    surfaceContainerLow = CraftoraLightSurface,
    surfaceContainer = CraftoraLightSurface,
    surfaceContainerHigh = CraftoraLightSurfaceVariant,
    surfaceContainerHighest = CraftoraSand,
    outline = CraftoraLightOutline,
    outlineVariant = CraftoraLightOutlineVariant,
    error = CraftoraErrorLight,
    onError = CraftoraOnErrorLight,
    scrim = CraftoraScrim
)

/**
 * Convenience accessor for Craftora-specific theme tokens alongside MaterialTheme.
 */
object CraftoraThemeTokens {
    val colors: CraftoraExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalCraftoraExtendedColors.current

    val spacing: CraftoraSpacing
        @Composable
        @ReadOnlyComposable
        get() = LocalCraftoraSpacing.current
}

@Composable
fun CraftoraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) CraftoraDarkColorScheme else CraftoraLightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    CompositionLocalProvider(
        LocalCraftoraExtendedColors provides extendedColors,
        LocalCraftoraSpacing provides CraftoraSpacing()
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = CraftoraTypography,
            shapes = CraftoraShapes,
            content = content
        )
    }
}
