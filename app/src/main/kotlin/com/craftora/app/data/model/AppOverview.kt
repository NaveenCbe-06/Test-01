package com.craftora.app.data.model

import androidx.annotation.DrawableRes

/**
 * High-level home feed data shown on the Craftora Home screen.
 */
data class AppOverview(
    val appName: String,
    val tagline: String
)

/**
 * Verified craft highlight displayed on Home backed by bundled local WebP craft photographs.
 */
data class HomeCraftItem(
    val id: String,
    val name: String,
    val region: String,
    val state: String,
    val category: String,
    val summary: String,
    val materials: String = "",
    @param:DrawableRes val imageRes: Int? = null,
    val imageContentDescription: String = "",
    val isCraftOfTheDay: Boolean = false
)

/**
 * Honest continue-learning preview; shows no fake completion metrics.
 */
data class LearningHighlight(
    val moduleTitle: String,
    val moduleSubtitle: String,
    val actionLabel: String
)

data class HomeFeed(
    val overview: AppOverview,
    val greeting: String,
    val craftOfTheDay: HomeCraftItem,
    val popularCrafts: List<HomeCraftItem>,
    val continueLearning: LearningHighlight
)
