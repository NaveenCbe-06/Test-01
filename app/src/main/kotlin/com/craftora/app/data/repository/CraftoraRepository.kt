package com.craftora.app.data.repository

import com.craftora.app.R
import com.craftora.app.data.model.AppOverview
import com.craftora.app.data.model.HomeCraftItem
import com.craftora.app.data.model.HomeFeed
import com.craftora.app.data.model.LearningHighlight
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Contract for reading top-level application overview and Home feed data.
 */
interface CraftoraRepository {
    val overview: Flow<AppOverview>
    val homeFeed: Flow<HomeFeed>
}

/**
 * Default in-memory implementation backed by verified GI-recognized Indian craft entries.
 * Will be connected to Room in subsequent development steps.
 */
class DefaultCraftoraRepository : CraftoraRepository {

    private val defaultOverview = AppOverview(
        appName = "Craftora",
        tagline = "Discover India's living craft heritage"
    )

    private val craftOfTheDayItem = HomeCraftItem(
        id = "thanjavur-doll",
        name = "Thanjavur Doll",
        region = "Thanjavur",
        state = "Tamil Nadu",
        category = "Terracotta & Clay",
        summary = "Traditional bobble-head clay doll handcrafted with a balanced curved base, recognized with a Geographical Indication (GI) tag.",
        materials = "Alluvial river clay, papier-mâché pulp, plaster, enamel pigments",
        imageRes = R.drawable.craft_thanjavur_doll,
        imageContentDescription = "Hand-painted Thanjavur Thalaiyatti Bommai doll",
        isCraftOfTheDay = true
    )

    private val popularCraftItems = listOf(
        HomeCraftItem(
            id = "kanchipuram-silk",
            name = "Kanchipuram Silk",
            region = "Kanchipuram",
            state = "Tamil Nadu",
            category = "Handloom Textile",
            summary = "Handwoven mulberry silk saree known for its wide contrast borders and interlocking zari weaving technique.",
            materials = "Three-ply mulberry silk, silver-gilt zari, silk dyes",
            imageRes = R.drawable.craft_kanchipuram_silk,
            imageContentDescription = "Silk warp threads on a traditional Kanchipuram loom"
        ),
        HomeCraftItem(
            id = "madhubani-painting",
            name = "Madhubani Painting",
            region = "Mithila",
            state = "Bihar",
            category = "Folk Painting",
            summary = "Line-rich folk art tradition drawn with twigs, brushes, and natural pigments featuring geometric and nature motifs.",
            materials = "Handmade cotton paper, turmeric, indigo, soot ink, rice paste",
            imageRes = R.drawable.craft_madhubani_painting,
            imageContentDescription = "Authentic Madhubani folk painting"
        ),
        HomeCraftItem(
            id = "jaipur-blue-pottery",
            name = "Blue Pottery",
            region = "Jaipur",
            state = "Rajasthan",
            category = "Ceramic Art",
            summary = "Turko-Persian influenced glazed pottery crafted from quartz stone powder, powdered glass, and mineral pigments.",
            materials = "Quartz stone powder, powdered glass, Multani mitti, cobalt oxide",
            imageRes = R.drawable.craft_jaipur_blue_pottery,
            imageContentDescription = "Jaipur Blue Pottery collection at Albert Hall Museum"
        ),
        HomeCraftItem(
            id = "odisha-pattachitra",
            name = "Pattachitra",
            region = "Raghurajpur",
            state = "Odisha",
            category = "Scroll Painting",
            summary = "Cloth-based scroll painting prepared with tamarind-seed paste and chalk, finished using stone-ground natural colors.",
            materials = "Cotton cloth, tamarind-seed paste, chalk powder, mineral pigments, lacquer",
            imageRes = R.drawable.craft_odisha_pattachitra,
            imageContentDescription = "Classical Odisha Pattachitra scroll painting"
        )
    )

    override val overview: Flow<AppOverview> = flowOf(defaultOverview)

    override val homeFeed: Flow<HomeFeed> = flowOf(
        HomeFeed(
            overview = defaultOverview,
            greeting = "Namaste",
            craftOfTheDay = craftOfTheDayItem,
            popularCrafts = popularCraftItems,
            continueLearning = LearningHighlight(
                moduleTitle = "Foundations of Indian Craft Traditions",
                moduleSubtitle = "Start exploring materials, regional styles, and GI-tagged heritage.",
                actionLabel = "Open Learn"
            )
        )
    )
}
