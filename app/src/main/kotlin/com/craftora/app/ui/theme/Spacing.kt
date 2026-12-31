package com.craftora.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Reusable spacing, layout, elevation, and touch-target tokens for Craftora.
 */
@Immutable
data class CraftoraSpacing(
    val none: Dp = 0.dp,
    val xxs: Dp = 2.dp,
    val xs: Dp = 4.dp,
    val sm: Dp = 8.dp,
    val md: Dp = 12.dp,
    val lg: Dp = 16.dp,
    val xl: Dp = 20.dp,
    val xxl: Dp = 24.dp,
    val xxxl: Dp = 32.dp,
    val sectionGap: Dp = 24.dp,
    val screenHorizontal: Dp = 16.dp,
    val screenVertical: Dp = 16.dp,
    val cardPadding: Dp = 16.dp,
    val cardPaddingCompact: Dp = 12.dp,
    val cardBorderWidth: Dp = 1.dp,
    val buttonMinHeight: Dp = 48.dp,
    val iconButtonSize: Dp = 48.dp,
    val iconSmall: Dp = 16.dp,
    val iconMedium: Dp = 20.dp,
    val iconLarge: Dp = 24.dp,
    val iconHero: Dp = 32.dp,
    val elevationNone: Dp = 0.dp,
    val elevationLow: Dp = 2.dp,
    val elevationMedium: Dp = 4.dp
)

val LocalCraftoraSpacing = staticCompositionLocalOf { CraftoraSpacing() }
