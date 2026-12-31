package com.craftora.app.ui.screens.home

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.craftora.app.data.model.AppOverview
import com.craftora.app.data.model.HomeCraftItem
import com.craftora.app.data.model.HomeFeed
import com.craftora.app.data.model.LearningHighlight
import com.craftora.app.ui.theme.CraftoraTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class HomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val feed = HomeFeed(
        overview = AppOverview("Craftora", "Discover India's living craft heritage"),
        greeting = "Namaste",
        craftOfTheDay = HomeCraftItem(
            id = "thanjavur-doll",
            name = "Thanjavur Doll",
            region = "Thanjavur",
            state = "Tamil Nadu",
            category = "Terracotta & Clay",
            summary = "Balanced clay doll.",
            isCraftOfTheDay = true
        ),
        popularCrafts = listOf(
            HomeCraftItem(
                id = "kanchipuram-silk",
                name = "Kanchipuram Silk",
                region = "Kanchipuram",
                state = "Tamil Nadu",
                category = "Handloom Textile",
                summary = "Mulberry silk saree."
            )
        ),
        continueLearning = LearningHighlight(
            moduleTitle = "Foundations of Indian Craft Traditions",
            moduleSubtitle = "Start exploring materials.",
            actionLabel = "Open Learn"
        )
    )

    @Test
    fun homeScreen_displaysAllRequiredSections() {
        var learnOpened = false
        composeTestRule.setContent {
            CraftoraTheme {
                HomeScreenContent(
                    uiState = HomeUiState.Success(
                        feed = feed,
                        searchQuery = "",
                        filteredPopularCrafts = feed.popularCrafts,
                        craftOfTheDayMatchesSearch = true
                    ),
                    onSearchQueryChange = {},
                    onClearSearch = {},
                    onSelectCraft = {},
                    onDismissCraftDialog = {},
                    onOpenNotifications = {},
                    onDismissNotifications = {},
                    onOpenLearn = { learnOpened = true }
                )
            }
        }

        composeTestRule.onNodeWithText("Craftora").assertIsDisplayed()
        composeTestRule.onNodeWithContentDescription("Notifications").assertIsDisplayed()
        composeTestRule.onNodeWithText("Namaste").assertIsDisplayed()
        composeTestRule.onNodeWithText("Search by craft, state, or material").assertIsDisplayed()
        composeTestRule.onNodeWithText("Craft of the Day").assertIsDisplayed()
        composeTestRule.onNodeWithText("Popular Crafts").assertIsDisplayed()
        composeTestRule.onNodeWithText("Continue Learning").assertIsDisplayed()
        composeTestRule.onNodeWithText("Open Learn").performClick()
        assertTrue(learnOpened)
    }
}
