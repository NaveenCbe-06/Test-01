package com.craftora.app.data.repository

import com.craftora.app.data.model.StateCraftSummary

/**
 * Verified catalog of all 28 official Indian states with authentic regional craft traditions.
 */
object IndiaStateCatalog {

    val allStates: List<StateCraftSummary> = listOf(
        StateCraftSummary("Andhra Pradesh", "South India", "Kalamkari", "Hand-painted and block-printed cotton textiles created with natural vegetable dyes."),
        StateCraftSummary("Arunachal Pradesh", "Northeast India", "Adi & Apatani Weaving", "Backstrap-loom textiles known for sharp geometric stripes and natural dyes."),
        StateCraftSummary("Assam", "Northeast India", "Muga Silk Weaving", "Naturally golden silk indigenous to Assam, woven into traditional mekhela chadors."),
        StateCraftSummary("Bihar", "East India", "Madhubani Painting", "Fine-line folk art tradition using natural pigments and symbolic nature motifs."),
        StateCraftSummary("Chhattisgarh", "Central India", "Bastar Dhokra", "Ancient lost-wax bronze and brass casting practiced by artisan communities in Bastar."),
        StateCraftSummary("Goa", "West India", "Kunbi Weave", "Breathable handwoven cotton check saree revived from Goa's indigenous textile heritage."),
        StateCraftSummary("Gujarat", "West India", "Patan Patola", "Double-ikat silk weaving celebrated for reversible precision patterns."),
        StateCraftSummary("Haryana", "North India", "Panipat Handloom Dhurrie", "Durable flat-woven cotton floor rugs crafted on traditional pit looms."),
        StateCraftSummary("Himachal Pradesh", "North India", "Kullu Shawl", "Handwoven woollen shawls distinguished by bold geometric border bands."),
        StateCraftSummary("Jharkhand", "East India", "Sohrai & Khovar Art", "Earth-pigment mural art painted on mud walls during harvest and ceremonial seasons."),
        StateCraftSummary("Karnataka", "South India", "Channapatna Toys", "Turned wooden toys finished smoothly with natural plant-based lacquer colors."),
        StateCraftSummary("Kerala", "South India", "Aranmula Kannadi", "Front-surface metal-alloy mirror cast using a closely guarded traditional formula."),
        StateCraftSummary("Madhya Pradesh", "Central India", "Chanderi Weave", "Sheer silk-cotton handloom fabric accented with delicate zari butis and borders."),
        StateCraftSummary("Maharashtra", "West India", "Paithani Silk", "Rich tapestry-woven silk sarees featuring peacock and lotus pallu motifs."),
        StateCraftSummary("Manipur", "Northeast India", "Moirang Phee", "Handloom textile bordered by iconic triangular temple-tip motifs."),
        StateCraftSummary("Meghalaya", "Northeast India", "Ryndia Eri Silk", "Soft, breathable ahimsa silk woven by Khasi and Garo artisan families."),
        StateCraftSummary("Mizoram", "Northeast India", "Puan Weaving", "Traditional handwoven wrap cloth characterized by vibrant bands and intricate patterns."),
        StateCraftSummary("Nagaland", "Northeast India", "Naga Shawl Weaving", "Distinctive loin-loom wool and cotton shawls carrying community heritage motifs."),
        StateCraftSummary("Odisha", "East India", "Pattachitra", "Cloth-based scroll painting crafted with chalk primer and stone-ground mineral pigments."),
        StateCraftSummary("Punjab", "North India", "Phulkari Embroidery", "Dense floral silk-thread embroidery stitched from the reverse side of handspun khaddar."),
        StateCraftSummary("Rajasthan", "West India", "Jaipur Blue Pottery", "Glazed ceramic ware molded from quartz powder rather than conventional clay."),
        StateCraftSummary("Sikkim", "Northeast India", "Lepcha Weaving", "Handloom striped cotton textiles traditionally woven on compact bamboo looms."),
        StateCraftSummary("Tamil Nadu", "South India", "Kanchipuram Silk", "Renowned mulberry silk sarees and classic temple-town crafts including Thanjavur dolls."),
        StateCraftSummary("Telangana", "South India", "Pochampally Ikat", "Resist-dyed yarn woven into crisp geometric patterns on traditional handlooms."),
        StateCraftSummary("Tripura", "Northeast India", "Bamboo & Cane Craft", "Fine split-bamboo baskets, mats, and utility ware prized for structural symmetry."),
        StateCraftSummary("Uttar Pradesh", "North India", "Banarasi Brocade", "Fine silk weaving embellished with intricate gold and silver zari floral brocades."),
        StateCraftSummary("Uttarakhand", "North India", "Aipan Folk Art", "Ritual geometric line art drawn with white rice paste over ochre-red terracotta bases."),
        StateCraftSummary("West Bengal", "East India", "Kantha Embroidery", "Layered recycled cotton textiles stitched together with rhythmic running-stitch storytelling.")
    )

    private val byName: Map<String, StateCraftSummary> = allStates.associateBy { it.name.lowercase() }

    fun findByName(name: String): StateCraftSummary? = byName[name.trim().lowercase()]

    fun search(query: String): List<StateCraftSummary> {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) return emptyList()
        return allStates.filter { state ->
            state.name.contains(trimmed, ignoreCase = true) ||
                state.signatureCraft.contains(trimmed, ignoreCase = true) ||
                state.region.contains(trimmed, ignoreCase = true)
        }
    }
}
