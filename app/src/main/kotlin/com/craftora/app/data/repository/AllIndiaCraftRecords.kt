package com.craftora.app.data.repository

import com.craftora.app.data.local.CraftEntity

/**
 * Verified traditional craft records covering all 28 official Indian states.
 * Every image-source URL points strictly to a real Wikimedia Commons file page
 * (with verified license & author) or the corresponding Wikipedia reference article.
 */
object AllIndiaCraftRecords {

    val allRecords: List<CraftEntity> = listOf(
        CraftEntity(
            id = "andhra-kalamkari",
            name = "Kalamkari",
            region = "Srikalahasti & Machilipatnam",
            state = "Andhra Pradesh",
            category = "Textile Painting",
            summary = "Hand-painted and block-printed cotton textile craft steeped in mythological storytelling and natural botanical colors.",
            materials = "Cotton cloth, tamarind-twig pen (kalam), myrobalan, indigo, madder root, alum, milk",
            technique = "Freehand resist drawing (Srikalahasti) or carved teak-block printing (Machilipatnam) with layered natural dye baths",
            imageSource = "The British Museum • CC BY-SA 4.0 • Wikimedia Commons (Bundled WebP)",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Kalamkari_painting_of_Lord_Vishnu_on_serpent_Ananta.jpg"
        ),
        CraftEntity(
            id = "arunachal-apatani-weave",
            name = "Apatani Handloom Weaving",
            region = "Ziro Valley, Lower Subansiri",
            state = "Arunachal Pradesh",
            category = "Handloom Textile",
            summary = "Traditional loin-loom textiles woven by Apatani women featuring balanced geometric bands and earthy natural hues.",
            materials = "Cotton yarn, natural bark and leaf dyes",
            technique = "Backstrap (loin-loom) weaving with supplementary geometric weft patterning",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Apatani_people"
        ),
        CraftEntity(
            id = "assam-muga-silk",
            name = "Muga Silk Weaving",
            region = "Sualkuchi, Kamrup",
            state = "Assam",
            category = "Handloom Textile",
            summary = "Naturally golden wild silk indigenous to Assam, woven into durable heirloom mekhela chadors and garments.",
            materials = "Muga silkworm yarn (Antheraea assamensis), natural silk thread",
            technique = "Manual reeling and pit-loom weaving with woven floral and geometric motifs",
            imageSource = "Satnath • CC BY-SA 3.0 • Wikimedia Commons",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Assamese_Muga_With_Japi.jpg"
        ),
        CraftEntity(
            id = "madhubani-painting",
            name = "Madhubani Painting",
            region = "Mithila region, Madhubani",
            state = "Bihar",
            category = "Folk Painting",
            summary = "Dense folk painting tradition known for crisp double-line outlines, geometric borders, and nature symbolism.",
            materials = "Handmade cotton paper or cloth, soot ink, turmeric, indigo, rice paste, natural pigments",
            technique = "Freehand twin-outline drawing filled via Kachni parallel hatching or Bharni flat colorwork",
            imageSource = "Bhuvana Meenakshi • CC BY-SA 3.0 • Wikimedia Commons (Bundled)",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Madhubani_painting_by_Bhuvana_Meenakshi.jpg"
        ),
        CraftEntity(
            id = "chhattisgarh-bastar-dhokra",
            name = "Bastar Dhokra",
            region = "Bastar & Kondagaon",
            state = "Chhattisgarh",
            category = "Metal Craft",
            summary = "Ancient non-ferrous metal casting producing rustic figurines, lamps, and ceremonial vessels with fine wire textures.",
            materials = "Beeswax, alluvial river clay, brass and bronze alloys, charcoal",
            technique = "Lost-wax casting (cire perdue) wrapping fine wax threads around a clay core before kiln firing",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Dhokra"
        ),
        CraftEntity(
            id = "goa-kunbi-weave",
            name = "Kunbi Weave",
            region = "Salcete & Quepem",
            state = "Goa",
            category = "Handloom Textile",
            summary = "Lightweight handwoven cotton saree distinguished by warm red-and-white or earthy checkered patterns suited to coastal weather.",
            materials = "Mercerized cotton yarn, natural-tone dyed threads",
            technique = "Plain check weave on traditional handlooms with narrow contrasting borders",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Kunbi_saree"
        ),
        CraftEntity(
            id = "gujarat-patan-patola",
            name = "Patan Patola",
            region = "Patan",
            state = "Gujarat",
            category = "Handloom Textile",
            summary = "Double-ikat silk weaving prized for reversible geometric and floral patterns aligned precisely across both sides of the fabric.",
            materials = "Pure mulberry silk warp and weft yarn, natural and mineral dyes",
            technique = "Resist-dyeing both warp and weft threads before meticulous alignment on a tilted harness loom",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Patola_sari"
        ),
        CraftEntity(
            id = "haryana-panipat-dhurrie",
            name = "Panipat Handloom Dhurrie",
            region = "Panipat",
            state = "Haryana",
            category = "Handloom Textile",
            summary = "Sturdy, reversible flat-woven floor coverings crafted in rhythmic stripes and bold geometric blocks.",
            materials = "Heavy cotton yarn, recycled cotton blends, wool accents",
            technique = "Tight weft-faced flat weaving on traditional horizontal pit and frame looms",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Dhurrie"
        ),
        CraftEntity(
            id = "himachal-kullu-shawl",
            name = "Kullu Shawl",
            region = "Kullu Valley",
            state = "Himachal Pradesh",
            category = "Handloom Textile",
            summary = "Warm woollen shawls recognized for crisp horizontal bands of bright geometric mountain motifs.",
            materials = "Merino, sheep, and yak wool yarns, natural and dyed weft threads",
            technique = "Handloom weaving with interlocked weft border panels at both ends of the shawl",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Kullu_shawl"
        ),
        CraftEntity(
            id = "jharkhand-sohrai-art",
            name = "Sohrai & Khovar Art",
            region = "Hazaribagh",
            state = "Jharkhand",
            category = "Folk Painting",
            summary = "Seasonal mud-wall mural art painted with local earth pigments celebrating harvest cycles, wildlife, and fertility.",
            materials = "Kaolin white earth, red oxide clay, manganese black, yellow ochre, natural twigs",
            technique = "Comb-cut sgraffito scraping (Khovar) and hand-painted earthy brushwork (Sohrai)",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Sohrai"
        ),
        CraftEntity(
            id = "karnataka-channapatna-toys",
            name = "Channapatna Toys",
            region = "Channapatna, Ramanagara",
            state = "Karnataka",
            category = "Wood & Lacquerware",
            summary = "Smooth, child-safe turned wooden toys and dolls finished with luminous natural vegetable dyes and shellac.",
            materials = "Ivory wood (Wrightia tinctoria), natural lac resin, turmeric, indigo, vegetable pigments",
            technique = "Wood lathe turning followed by friction-applied lac polishing using dried screw-pine leaves",
            imageSource = "Pratheepps • CC BY-SA 3.0 • Wikimedia Commons",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Wooden_toys.JPG"
        ),
        CraftEntity(
            id = "kerala-aranmula-kannadi",
            name = "Aranmula Kannadi",
            region = "Aranmula, Pathanamthitta",
            state = "Kerala",
            category = "Metal Craft",
            summary = "Rare front-surface reflecting metal-alloy mirror offering distortion-free reflection without glass or silver backing.",
            materials = "Copper-tin bronze alloy, clay-and-charcoal casting moulds, fine polishing powders",
            technique = "Lost-mould metal casting followed by prolonged sequential hand polishing with linen and oil",
            imageSource = "rajaraman sundaram • CC BY 3.0 • Wikimedia Commons",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Aranmula_mirror_high_quality_bronze_mirror.jpg"
        ),
        CraftEntity(
            id = "mp-chanderi-weave",
            name = "Chanderi Weave",
            region = "Chanderi, Ashoknagar",
            state = "Madhya Pradesh",
            category = "Handloom Textile",
            summary = "Airy, translucent sarees and fabrics blending fine silk warp with cotton weft, accented with delicate zari butis.",
            materials = "Degummed raw silk, fine cotton yarn, metallic zari thread",
            technique = "Fine pit-loom handweaving inserting extra-weft coin, floral, and peacock motifs by hand",
            imageSource = "India Untravelled • CC BY 2.0 • Wikimedia Commons",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Chanderi_Silk_Sari_outside_a_village_home_in_Pranpur._(7045778685).jpg"
        ),
        CraftEntity(
            id = "maharashtra-paithani-silk",
            name = "Paithani Silk",
            region = "Yeola & Paithan",
            state = "Maharashtra",
            category = "Handloom Textile",
            summary = "Heirloom silk sarees featuring square oblique borders and rich tapestry pallus with peacock, parrot, and lotus motifs.",
            materials = "Fine mulberry silk, twisted silver-gilt zari",
            technique = "Tapestry-style discontinuous weft interlocking (kadiyal) woven entirely without mechanical jacquards",
            imageSource = "LACMA • Public domain • Wikimedia Commons",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Paithani_Bridal_Sari_LACMA_M.75.4.23_(2_of_2).jpg"
        ),
        CraftEntity(
            id = "manipur-moirang-phee",
            name = "Moirang Phee",
            region = "Moirang, Bishnupur",
            state = "Manipur",
            category = "Handloom Textile",
            summary = "Lightweight cotton or silk wrap cloth lined with distinctive pointed triangular temple-tip border motifs.",
            materials = "Cotton or mulberry silk yarn, contrasting dyed weft threads",
            technique = "Loin-loom and throw-shuttle handweaving forming staggered triangular stepped edges",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Moirang_Phee"
        ),
        CraftEntity(
            id = "meghalaya-ryndia-silk",
            name = "Ryndia Eri Silk",
            region = "Ri-Bhoi & West Khasi Hills",
            state = "Meghalaya",
            category = "Handloom Textile",
            summary = "Soft, breathable ahimsa silk woven by Khasi and Garo households using naturally dyed handspun yarn.",
            materials = "Eri silk cocoons, castor-leaf-fed silk yarn, lac, turmeric, iron-rich mud dyes",
            technique = "Drop-spindle hand spinning, botanical dyeing, and traditional floor- or throw-shuttle weaving",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Eri_silk"
        ),
        CraftEntity(
            id = "mizoram-puan-weave",
            name = "Puan Weaving",
            region = "Aizawl & Serchhip",
            state = "Mizoram",
            category = "Handloom Textile",
            summary = "Ceremonial and everyday wrapped handloom cloth woven with vivid parallel bands and symbolic geometric crests.",
            materials = "Cotton, silk, or blended yarns in dyed red, black, indigo, and cream shades",
            technique = "Backstrap tension-loom weaving with supplementary weft motifs inserted carefully across bands",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Puan_(textile)"
        ),
        CraftEntity(
            id = "nagaland-naga-shawl",
            name = "Naga Shawl Weaving",
            region = "Kohima, Mokokchung & Mon",
            state = "Nagaland",
            category = "Handloom Textile",
            summary = "Distinctive tribal shawls carrying region-specific stripe arrangements and woven motifs denoting heritage identity.",
            materials = "Cotton and wool yarns dyed with indigo, bark, and madder tones",
            technique = "Portable backstrap loin-loom weaving joining three individually woven strips side by side",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Naga_shawl"
        ),
        CraftEntity(
            id = "odisha-pattachitra",
            name = "Pattachitra",
            region = "Raghurajpur, Puri",
            state = "Odisha",
            category = "Scroll Painting",
            summary = "Classical scroll-painting art created on prepared cotton cloth using stone-ground natural pigments and fine brushwork.",
            materials = "Cotton cloth (patta), tamarind-seed paste, chalk powder, conch-shell white, lampblack, natural lacquer",
            technique = "Multi-coat primed cloth burnished with stones, outlined freehand, and sealed over gentle warmth",
            imageSource = "Sumita Roy Dutta • CC BY-SA 4.0 • Wikimedia Commons (Bundled)",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Odisha_Pattachitra_DSCN1052_04.jpg"
        ),
        CraftEntity(
            id = "punjab-phulkari",
            name = "Phulkari Embroidery",
            region = "Patiala, Amritsar & Nabha",
            state = "Punjab",
            category = "Embroidery",
            summary = "Luminous floral silk-thread embroidery covering handspun cotton shawls with dense geometric warmth.",
            materials = "Handspun cotton cloth (khaddar), untwisted glossy silk floss (pat)",
            technique = "Counted-thread darning stitch worked from the reverse side of the cloth without pre-printed outlines",
            imageSource = "Sheebamadanloewinger • CC BY-SA 4.0 • Wikimedia Commons",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Contemporary_Phulkari_design.jpg"
        ),
        CraftEntity(
            id = "jaipur-blue-pottery",
            name = "Blue Pottery",
            region = "Jaipur",
            state = "Rajasthan",
            category = "Ceramic Art",
            summary = "Turko-Persian glazed ceramic art crafted without conventional clay, famed for cobalt and turquoise floral motifs.",
            materials = "Quartz stone powder, powdered glass, Multani mitti, borax, gum, cobalt and copper oxides",
            technique = "Plaster-mould pressing, hand-painted oxide brushwork, clear glaze dipping, and single low-temperature firing",
            imageSource = "Neek-Theri • CC BY-SA 4.0 • Wikimedia Commons (Bundled)",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Jaipur_Blue_Pottery_Display%2C_Albert_Hall_Museum.jpg"
        ),
        CraftEntity(
            id = "sikkim-lepcha-weave",
            name = "Lepcha Handloom Weaving",
            region = "Dzongu & Gangtok",
            state = "Sikkim",
            category = "Handloom Textile",
            summary = "Durable striped cotton textiles woven on compact bamboo looms for traditional attire and utility bags.",
            materials = "Cotton yarn, traditional plant-based dye accents",
            technique = "Backstrap bamboo-loom weaving producing balanced vertical stripe textures",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Lepcha_people"
        ),
        CraftEntity(
            id = "thanjavur-doll",
            name = "Thanjavur Doll",
            region = "Thanjavur",
            state = "Tamil Nadu",
            category = "Terracotta & Clay",
            summary = "Handcrafted self-righting bobble doll alongside Tamil Nadu's broader GI craft heritage including Kanchipuram silk.",
            materials = "Alluvial river clay, papier-mâché pulp, plaster, cotton backing, enamel pigments",
            technique = "Split-mould casting of hollow halves, clay-weighted curved base balancing, and hand painting",
            imageSource = "Yercaud-elango • CC BY 4.0 • Wikimedia Commons (Bundled)",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Thanjavur_thalaiyaati_bommai-1-thanjavur-india.jpg",
            isFeatured = true
        ),
        CraftEntity(
            id = "telangana-pochampally-ikat",
            name = "Pochampally Ikat",
            region = "Bhoodan Pochampally, Yadadri Bhuvanagiri",
            state = "Telangana",
            category = "Handloom Textile",
            summary = "Precision resist-dyed silk and cotton sarees renowned for sharp geometric diamonds and crisp feathered edges.",
            materials = "Mulberry silk and cotton yarns, resist-tying rubber or cotton bands, dyes",
            technique = "Tie-dyeing calculated warp and weft bundles (ikat) prior to tension-aligned handloom weaving",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Pochampally_saree"
        ),
        CraftEntity(
            id = "tripura-bamboo-cane",
            name = "Tripura Bamboo & Cane Craft",
            region = "Agartala & West Tripura",
            state = "Tripura",
            category = "Basketry & Cane",
            summary = "Fine split-bamboo baskets, room dividers, lamps, and mats engineered for remarkable lightness and symmetry.",
            materials = "Local seasoned bamboo species, cane strips, natural plant bindings",
            technique = "Fine splitting, smoking/seasoning, and intricate diagonal and twill hand-plaiting",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Tripura"
        ),
        CraftEntity(
            id = "up-banarasi-brocade",
            name = "Banarasi Brocade",
            region = "Varanasi",
            state = "Uttar Pradesh",
            category = "Handloom Textile",
            summary = "Opulent silk textiles woven with intricate gold and silver zari florals, vines, and architectural motifs.",
            materials = "Mulberry silk, organza or tussar yarn, metallic zari threads",
            technique = "Supplementary weft brocade weaving guided by perforated jacquard cards on pit looms",
            imageSource = "Public domain • Wikimedia Commons (Bundled WebP)",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:%27Sari%27_from_Varanasi_(north-central_India),_silk_and_gold-wrapped_silk_yarn_with_supplementary_weft_brocade.jpg"
        ),
        CraftEntity(
            id = "uttarakhand-aipan-art",
            name = "Aipan Folk Art",
            region = "Almora & Nainital, Kumaon",
            state = "Uttarakhand",
            category = "Folk Painting",
            summary = "Crisp geometric threshold and ritual art painted with white rice paste over rich terracotta-red ochre surfaces.",
            materials = "Red ochre earth clay (geru), soaked stone-ground rice paste (biswar)",
            technique = "Symmetrical freehand finger-and-brush line drawing centered around auspicious geometric grids",
            imageSource = "Wikipedia reference — image pending verification & bundling",
            imageSourceUrl = "https://en.wikipedia.org/wiki/Aipan"
        ),
        CraftEntity(
            id = "wb-kantha-embroidery",
            name = "Kantha Embroidery",
            region = "Bolpur & Birbhum",
            state = "West Bengal",
            category = "Embroidery",
            summary = "Layered recycled cotton textiles stitched together with rhythmic running stitches depicting folk tales and nature.",
            materials = "Recycled soft cotton saris, colored cotton and silk embroidery threads",
            technique = "Fine manual running stitch (kantha) rippling across stacked fabric layers into quilts and garments",
            imageSource = "Faizul Latif Chowdhury • CC BY-SA 4.0 • Wikimedia Commons",
            imageSourceUrl = "https://commons.wikimedia.org/wiki/File:Nakshi_Kantha_craftswoman.jpg"
        )
    )

    private val byState: Map<String, CraftEntity> = allRecords.associateBy { it.state.lowercase() }

    fun findByState(stateName: String): CraftEntity? = byState[stateName.trim().lowercase()]

    /**
     * Searches all 28 verified craft records by craft name, state, region, category, or material.
     */
    fun search(query: String): List<CraftEntity> {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) return emptyList()
        return allRecords.filter { craft ->
            craft.name.contains(trimmed, ignoreCase = true) ||
                craft.state.contains(trimmed, ignoreCase = true) ||
                craft.region.contains(trimmed, ignoreCase = true) ||
                craft.category.contains(trimmed, ignoreCase = true) ||
                craft.materials.contains(trimmed, ignoreCase = true) ||
                craft.technique.contains(trimmed, ignoreCase = true)
        }
    }
}
