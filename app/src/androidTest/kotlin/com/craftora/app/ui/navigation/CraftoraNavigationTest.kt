package com.craftora.app.ui.navigation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.craftora.app.ui.theme.CraftoraTheme
import org.junit.Rule
import org.junit.Test

class CraftoraNavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun splashScreen_navigatesToHomeOnTap() {
        composeTestRule.setContent {
            CraftoraTheme {
                CraftoraNavHost(showSplash = true)
            }
        }

        composeTestRule.onNodeWithText("CRAFTORA").assertIsDisplayed()
        composeTestRule.onNodeWithText("India's Living Craft Heritage").assertIsDisplayed()
        composeTestRule.onNodeWithText("CRAFTORA").performClick()

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithContentDescription("Navigate to Map").assertIsDisplayed()
    }

    @Test
    fun bottomBar_navigatesAcrossAllFiveDestinations() {
        composeTestRule.setContent {
            CraftoraTheme {
                CraftoraNavHost(showSplash = false)
            }
        }

        // Starts on Home
        composeTestRule.onNodeWithText("Craftora").assertIsDisplayed()

        // Navigate to Map
        composeTestRule.onNodeWithContentDescription("Navigate to Map").performClick()
        composeTestRule.onNodeWithText("Discover by State").assertIsDisplayed()

        // Navigate to Learn
        composeTestRule.onNodeWithContentDescription("Navigate to Learn").performClick()
        composeTestRule.onNodeWithText("Learning Center").assertIsDisplayed()

        // Navigate to Saved
        composeTestRule.onNodeWithContentDescription("Navigate to Saved").performClick()
        composeTestRule.onNodeWithText("Saved Crafts").assertIsDisplayed()

        // Navigate to Profile
        composeTestRule.onNodeWithContentDescription("Navigate to Profile").performClick()
        composeTestRule.onNodeWithText("Learning Statistics").assertIsDisplayed()

        // Back to Home
        composeTestRule.onNodeWithContentDescription("Navigate to Home").performClick()
        composeTestRule.onNodeWithText("Craftora").assertIsDisplayed()
    }
}
