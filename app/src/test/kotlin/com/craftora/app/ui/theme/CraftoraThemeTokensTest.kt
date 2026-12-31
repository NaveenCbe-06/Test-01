package com.craftora.app.ui.theme

import androidx.compose.ui.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Test

class CraftoraThemeTokensTest {

    @Test
    fun darkPalette_matchesSpecifiedHexCodes() {
        assertEquals(Color(0xFF302019), CraftoraDarkBackground)
        assertEquals(Color(0xFF402C23), CraftoraDarkSurface)
        assertEquals(Color(0xFF493328), CraftoraDarkSurfaceVariant)
        assertEquals(Color(0xFFB8532F), CraftoraTerracotta)
        assertEquals(Color(0xFFC58B63), CraftoraWarmOchre)
        assertEquals(Color(0xFFF8EEDC), CraftoraCream)
        assertEquals(Color(0xFFD6C2AC), CraftoraSand)
        assertEquals(Color(0xFF70513F), CraftoraUmber)
    }
}
