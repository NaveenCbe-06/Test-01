package com.craftora.app.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

// ---------------------------------------------------------------------------
// Specified Craftora Earthy Dark Palette
// ---------------------------------------------------------------------------
val CraftoraDarkBackground = Color(0xFF302019)      // Deep espresso
val CraftoraDarkSurface = Color(0xFF402C23)         // Warm dark clay
val CraftoraDarkSurfaceVariant = Color(0xFF493328)  // Elevated bark / card container
val CraftoraTerracotta = Color(0xFFB8532F)          // Primary terracotta accent
val CraftoraWarmOchre = Color(0xFFC58B63)           // Secondary warm ochre
val CraftoraCream = Color(0xFFF8EEDC)               // Primary cream text & highlights
val CraftoraSand = Color(0xFFD6C2AC)                // Muted sand text
val CraftoraUmber = Color(0xFF70513F)               // Subtle umber outline & tertiary

// ---------------------------------------------------------------------------
// Coordinated Craftora Earthy Light Palette
// ---------------------------------------------------------------------------
val CraftoraLightBackground = Color(0xFFFAF3E8)     // Soft parchment
val CraftoraLightSurface = Color(0xFFF3E7D6)        // Warm linen
val CraftoraLightSurfaceVariant = Color(0xFFE8D7C0) // Tinted sandstone
val CraftoraLightPrimaryContainer = Color(0xFFF2D3C2)
val CraftoraLightSecondaryContainer = Color(0xFFEBDAC4)
val CraftoraLightOnBackground = Color(0xFF302019)   // Deep espresso ink
val CraftoraLightOnSurfaceVariant = Color(0xFF5A4031)
val CraftoraLightOutline = Color(0xFF8A6952)
val CraftoraLightOutlineVariant = Color(0xFFD6C2AC)

// ---------------------------------------------------------------------------
// Supporting Semantic Earthy Tokens (high contrast on both themes)
// ---------------------------------------------------------------------------
val CraftoraSuccessDark = Color(0xFF8CB388)
val CraftoraSuccessLight = Color(0xFF3A6638)
val CraftoraWarningDark = Color(0xFFE0B46C)
val CraftoraWarningLight = Color(0xFF8B5E14)
val CraftoraErrorDark = Color(0xFFE88A7A)
val CraftoraErrorLight = Color(0xFF9F2F1E)
val CraftoraOnErrorDark = Color(0xFF302019)
val CraftoraOnErrorLight = Color(0xFFF8EEDC)
val CraftoraInfoDark = Color(0xFF9BB6C2)
val CraftoraInfoLight = Color(0xFF2F5869)
val CraftoraScrim = Color(0x991C120E)

/**
 * Extended semantic colors that complement MaterialTheme.colorScheme.
 */
@Immutable
data class CraftoraExtendedColors(
    val cardBorder: Color,
    val badgeBackground: Color,
    val badgeContent: Color,
    val divider: Color,
    val imageOverlayScrim: Color,
    val heroStart: Color,
    val heroEnd: Color,
    val success: Color,
    val warning: Color,
    val info: Color
)

internal val DarkExtendedColors = CraftoraExtendedColors(
    cardBorder = CraftoraUmber,
    badgeBackground = Color(0xFF5A3D2E),
    badgeContent = CraftoraCream,
    divider = Color(0xFF593F31),
    imageOverlayScrim = CraftoraScrim,
    heroStart = CraftoraDarkSurfaceVariant,
    heroEnd = Color(0xFF5A3625),
    success = CraftoraSuccessDark,
    warning = CraftoraWarningDark,
    info = CraftoraInfoDark
)

internal val LightExtendedColors = CraftoraExtendedColors(
    cardBorder = CraftoraSand,
    badgeBackground = Color(0xFFE6CFB4),
    badgeContent = CraftoraDarkBackground,
    divider = Color(0xFFDFCEB8),
    imageOverlayScrim = CraftoraScrim,
    heroStart = Color(0xFFEEDAC5),
    heroEnd = Color(0xFFE2BE9F),
    success = CraftoraSuccessLight,
    warning = CraftoraWarningLight,
    info = CraftoraInfoLight
)

val LocalCraftoraExtendedColors = staticCompositionLocalOf { DarkExtendedColors }
