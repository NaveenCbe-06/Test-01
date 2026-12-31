package com.craftora.app.data.model

import androidx.annotation.DrawableRes

/**
 * Full verified heritage profile for the Craftora Craft Details screen.
 * Intentionally holds exactly one main photograph (no gallery).
 */
data class CraftDetail(
    val id: String,
    val name: String,
    val region: String,
    val state: String,
    val category: String,
    @param:DrawableRes val imageRes: Int,
    val imageContentDescription: String,
    val photoCredit: String,
    val craftInformation: String,
    val history: String,
    val culturalSignificance: String,
    val materials: List<String>,
    val tools: List<String>,
    val technique: String,
    val artisanTraditionStory: String,
    val atAGlance: List<AtAGlanceItem>,
    val relatedCraftIds: List<String>,
    val howItsMade: List<CraftStep>
)

data class AtAGlanceItem(
    val label: String,
    val value: String
)

data class CraftStep(
    val stepNumber: Int,
    val title: String,
    val description: String
)
