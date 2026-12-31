package com.craftora.app.data.repository

import androidx.annotation.DrawableRes
import com.craftora.app.R

/**
 * Verified featured district & craft pairing for Tamil Nadu.
 */
data class FeaturedTamilNaduItem(
    val id: String,
    val district: String,
    val itemsTitle: String,
    val giNote: String,
    val description: String,
    val materials: String,
    val technique: String,
    val makingSteps: List<String>,
    val imageSource: String,
    val imageSourceUrl: String,
    @param:DrawableRes val imageRes: Int? = null,
    val detailCraftId: String? = null
)

/**
 * Strictly the exact five featured Tamil Nadu districts/items required by Craftora.
 */
object TamilNaduFeaturedCatalog {

    val featuredItems: List<FeaturedTamilNaduItem> = listOf(
        FeaturedTamilNaduItem(
            id = "tn-kancheepuram",
            district = "Kancheepuram",
            itemsTitle = "Kanchipuram Silk Sarees",
            giNote = "GI Tagged",
            description = "Heavy pure mulberry silk sarees woven in Kancheepuram with rich zari and contrasting borders interlocked seamlessly onto the body.",
            materials = "Three-ply twisted mulberry silk, silver-gilt zari, silk dyes",
            technique = "Three-shuttle Korvai handloom weaving on traditional pit looms",
            makingSteps = listOf(
                "Degum, dye, and twist raw mulberry silk yarn.",
                "Warp threads across the pit loom and mount design cards.",
                "Weave contrasting border and body together using three shuttles.",
                "Inspect, trim, and finish the interlocked saree."
            ),
            imageSource = "McKay Savage • CC BY 2.0 • Wikimedia Commons (Bundled WebP)",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Silk_Sari_Weaving_at_Kanchipuram,_Tamil_Nadu.jpg",
            imageRes = R.drawable.craft_kanchipuram_silk,
            detailCraftId = "kanchipuram-silk"
        ),
        FeaturedTamilNaduItem(
            id = "tn-thanjavur",
            district = "Thanjavur",
            itemsTitle = "Paintings and Dolls",
            giNote = "GI Tagged",
            description = "Renowned for both classical Thanjavur panel paintings (with gesso relief and gold-foil work) and Thalaiyatti Bommai balanced bobble-head clay dolls.",
            materials = "Paintings: cotton-on-wood panel, gesso, gold foil, natural colors • Dolls: river clay, papier-mâché, plaster, enamel pigments",
            technique = "Paintings: layered relief gesso and gilded iconography • Dolls: two-piece split-mould casting with weighted curved base",
            makingSteps = listOf(
                "Paintings: mount cotton cloth on wood board, apply gesso relief, affix gold foil, and paint figures.",
                "Dolls: press clay and pulp into split moulds, join hollow halves, weight the rounded base, and hand-paint details."
            ),
            imageSource = "Dolls: Yercaud-elango (CC BY 4.0, WebP) • Paintings: Klien rai (CC BY-SA 4.0, WebP)",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Thanjavur_art_from_south_India.jpg",
            imageRes = R.drawable.craft_thanjavur_painting,
            detailCraftId = "thanjavur-doll"
        ),
        FeaturedTamilNaduItem(
            id = "tn-madurai",
            district = "Madurai",
            itemsTitle = "Sungudi Sarees and Madurai Malli",
            giNote = "GI Tagged",
            description = "Pairs Madurai Sungudi—traditional tie-and-dye cotton sarees crafted by the Saurashtrian community—with Madurai Malli, a fragrant jasmine accorded GI status in 2012–13 as Tamil Nadu's first GI flower.",
            materials = "Sungudi: fine cotton cloth, natural dye baths • Madurai Malli: fresh Jasminum sambac buds grown in the Madurai belt",
            technique = "Sungudi: hand-knotted dot-resist tie-and-dye patterning • Madurai Malli: early-morning bud harvesting and traditional garland stringing",
            makingSteps = listOf(
                "Sungudi: knot hundreds of tiny points on cotton fabric to resist dye.",
                "Sungudi: dip in natural dye baths, dry, and untie to reveal dotted motifs.",
                "Madurai Malli: harvest unopened jasmine buds early morning and hand-string fresh garlands."
            ),
            imageSource = "Madurai Malli: எஸ்ஸார் • CC BY-SA 3.0 • Wikimedia Commons (Bundled WebP)",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:A_bunch_of_Madurai_Malligai_-_Jasmine_flower_of_Madurai.JPG",
            imageRes = R.drawable.craft_madurai_malli
        ),
        FeaturedTamilNaduItem(
            id = "tn-tirunelveli",
            district = "Tirunelveli",
            itemsTitle = "Pattamadai Mats",
            giNote = "GI Tagged",
            description = "Fine handwoven korai reed mats (Pattamadai Pai) made along the Thamirabarani river in Pattamadai, Tirunelveli district, valued for their smooth sheen and cool natural weave.",
            materials = "Harvested and split korai reed grass, cotton or silk warp threads, natural dyes",
            technique = "Splitting, drying, dyeing, and finely weaving reeds on horizontal floor looms (super-fine weaves use delicate thread counts)",
            makingSteps = listOf(
                "Harvest mature korai reed grass along riverbanks and split stalks finely.",
                "Sun-dry, soak, and dye reeds in rich traditional hues.",
                "Weave reeds smoothly across cotton or silk warp threads on a floor loom."
            ),
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Pattamadai"
        ),
        FeaturedTamilNaduItem(
            id = "tn-erode",
            district = "Erode",
            itemsTitle = "Bhavani Jamakkalam",
            giNote = "GI Tagged (2005–06)",
            description = "Durable handwoven cotton blankets and carpets manufactured in Bhavani, Erode district, recognized by the Government of India with a Geographical Indication in 2005–06.",
            materials = "Coarse dyed cotton yarn, traditional border threads",
            technique = "Tight striped weft-faced weaving on sturdy traditional pit looms",
            makingSteps = listOf(
                "Wind and dye sturdy cotton warp and weft yarns.",
                "Tension the warp across the Bhavani pit loom frame.",
                "Weave tightly packed striped bands and finish fringed edges."
            ),
            imageSource = "Booradleyp1 • CC BY-SA 4.0 • Wikimedia Commons (Bundled WebP)",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Jamakalam.jpg",
            imageRes = R.drawable.craft_bhavani_jamakkalam
        )
    )
}
