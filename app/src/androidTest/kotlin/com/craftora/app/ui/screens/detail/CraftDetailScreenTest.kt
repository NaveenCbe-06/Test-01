package com.craftora.app.ui.screens.detail

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.craftora.app.data.repository.CraftCatalog
import com.craftora.app.ui.theme.CraftoraTheme
import org.junit.Rule
import org.junit.Test

class CraftDetailScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun craftDetail_showsKeySectionsWithoutGallery() {
        val craft = CraftCatalog.findById("thanjavur-doll")!!
        composeTestRule.setContent {
            CraftoraTheme {
                CraftDetailContent(
                    craft = craft,
                    relatedCrafts = CraftCatalog.relatedFor(craft),
                    onBack = {},
                    onOpenCraft = {}
                )
            }
        }

        composeTestRule.onNodeWithText("Thanjavur Doll").assertIsDisplayed()
        composeTestRule.onNodeWithText("Craft Information").assertIsDisplayed()
        composeTestRule.onNodeWithText("Gallery").assertDoesNotExist()
    }
}
