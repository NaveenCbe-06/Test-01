package com.craftora.app.data.repository

import com.craftora.app.R
import com.craftora.app.data.model.AtAGlanceItem
import com.craftora.app.data.model.CraftDetail
import com.craftora.app.data.model.CraftStep

/**
 * Verified catalog of Indian crafts with genuine, properly attributed Wikimedia Commons photos.
 */
object CraftCatalog {

    val allCrafts: List<CraftDetail> = listOf(
        CraftDetail(
            id = "thanjavur-doll",
            name = "Thanjavur Doll",
            region = "Thanjavur",
            state = "Tamil Nadu",
            category = "Terracotta & Clay",
            imageRes = R.drawable.craft_thanjavur_doll,
            imageContentDescription = "Hand-painted Thanjavur Thalaiyatti Bommai doll with curved weighted base",
            photoCredit = "Photo: Yercaud-elango • CC BY 4.0 • Wikimedia Commons",
            craftInformation = "Known locally as Thalaiyatti Bommai, the Thanjavur doll is a traditional handmade bobble-head figure sculpted from clay and papier-mâché. Its wide rounded base is carefully weighted so the doll sways gracefully when nudged and always returns upright.",
            history = "The craft flourished in Thanjavur during the Maratha rule in the early 19th century under Raja Serfoji II. Artisan families refined the balanced roly-poly geometry alongside classical Chola-inspired painting traditions, and the doll later received a Geographical Indication (GI) tag protecting its regional identity.",
            culturalSignificance = "Thanjavur dolls are displayed prominently in South Indian homes during the annual Navaratri Golu festival as emblems of harmony, resilience, and good fortune. Traditional pairs depict dancers, elders, and classical figures celebrating Tamil Nadu's performing arts.",
            materials = listOf(
                "Alluvial river clay",
                "Papier-mâché pulp",
                "Plaster of Paris",
                "Sago / starch binder",
                "Cotton cloth backing",
                "Mineral and enamel paints"
            ),
            tools = listOf(
                "Split terracotta two-piece moulds",
                "Wooden smoothing spatulas",
                "Fine-tip detailing brushes",
                "Sandpaper and polishing stones"
            ),
            technique = "Two-piece hollow split-mould casting combined with low-center-of-gravity base weighting and freehand traditional enamel painting.",
            artisanTraditionStory = "Practiced collectively by hereditary doll-making households in Thanjavur, where moulding, drying, seam joining, weighting, and fine facial brushwork are often shared across family members.",
            atAGlance = listOf(
                AtAGlanceItem("Origin", "Thanjavur"),
                AtAGlanceItem("State", "Tamil Nadu"),
                AtAGlanceItem("Category", "Terracotta & Clay"),
                AtAGlanceItem("GI Tag", "Registered"),
                AtAGlanceItem("Signature Trait", "Self-righting weighted base"),
                AtAGlanceItem("Primary Base", "Clay & papier-mâché")
            ),
            relatedCraftIds = listOf("kanchipuram-silk", "madhubani-painting", "jaipur-blue-pottery"),
            howItsMade = listOf(
                CraftStep(1, "Preparing the Clay Mix", "Fine river clay is cleaned, soaked, and blended with paper pulp and natural binders until smooth and pliable."),
                CraftStep(2, "Moulding in Two Halves", "The soft mixture is pressed inside traditional split moulds to form separate front and back shells of the doll."),
                CraftStep(3, "Drying & Joining", "After partial drying, the hollow halves are demoulded, reinforced with cloth strips, and joined neatly along the seam."),
                CraftStep(4, "Weighting the Base", "Additional clay weight is packed smoothly into the curved bottom so the center of gravity keeps the doll upright."),
                CraftStep(5, "Hand-Painting & Detailing", "Artisans coat the figure in bright traditional garments, expressive eyes, jewelry accents, and a protective glossy finish.")
            )
        ),
        CraftDetail(
            id = "kanchipuram-silk",
            name = "Kanchipuram Silk",
            region = "Kanchipuram",
            state = "Tamil Nadu",
            category = "Handloom Textile",
            imageRes = R.drawable.craft_kanchipuram_silk,
            imageContentDescription = "Traditional silk warp threads prepared on a Kanchipuram handloom",
            photoCredit = "Photo: McKay Savage • CC BY 2.0 • Wikimedia Commons",
            craftInformation = "Woven from heavy pure mulberry silk threads and gleaming zari, Kanchipuram sarees are celebrated for their crisp drape, rich jewel tones, and contrasting borders interlocked seamlessly onto the body of the textile.",
            history = "Kanchipuram's silk-weaving heritage dates back over four centuries, nurtured by hereditary weaving communities who settled around the temple town. Royal and temple patronage shaped its bold visual grammar, culminating in Geographical Indication (GI) recognition.",
            culturalSignificance = "Kanchipuram silk holds deep ceremonial importance across South India, traditionally worn at weddings, temple festivals, and milestone family occasions. Its motifs draw directly from local architecture, peacocks, yalis, rudraksha beads, and jasmine buds.",
            materials = listOf(
                "Three-ply twisted mulberry silk",
                "Silver-gilt zari thread",
                "Natural and acid silk dyes",
                "Rice-water sizing paste"
            ),
            tools = listOf(
                "Traditional pit handloom",
                "Three-shuttle korvai setup",
                "Jacquard punch cards",
                "Bobbin winder (charkha) and reed comb"
            ),
            technique = "Three-shuttle Korvai weaving in which border wefts are interlocked directly onto the body warp threads for an inseparable contrast join.",
            artisanTraditionStory = "Sustained by generations of weaving families in Kanchipuram who work in quiet pairs at pit looms, coordinating shuttle throws and reed beats rhythmically across days to complete each saree.",
            atAGlance = listOf(
                AtAGlanceItem("Origin", "Kanchipuram"),
                AtAGlanceItem("State", "Tamil Nadu"),
                AtAGlanceItem("Category", "Handloom Textile"),
                AtAGlanceItem("GI Tag", "Registered"),
                AtAGlanceItem("Weave Style", "Korvai three-shuttle"),
                AtAGlanceItem("Primary Fiber", "Pure mulberry silk")
            ),
            relatedCraftIds = listOf("thanjavur-doll", "odisha-pattachitra", "madhubani-painting"),
            howItsMade = listOf(
                CraftStep(1, "Dyeing & Twisting Silk", "Raw mulberry silk hanks are degummed, dyed in saturated hues, and twisted for durability."),
                CraftStep(2, "Warping the Loom", "Hundreds of warp threads are stretched across the loom frame and aligned meticulously through the reed."),
                CraftStep(3, "Setting Design Cards", "Traditional border and pallu patterns are translated into perforated cards that guide weft interlacing."),
                CraftStep(4, "Korvai Weaving", "Two weavers coordinate three shuttles simultaneously to interlock contrasting border colors cleanly into the body."),
                CraftStep(5, "Finishing & Folding", "The finished saree is inspected for tension consistency, trimmed carefully, and folded for heirloom storage.")
            )
        ),
        CraftDetail(
            id = "madhubani-painting",
            name = "Madhubani Painting",
            region = "Mithila",
            state = "Bihar",
            category = "Folk Painting",
            imageRes = R.drawable.craft_madhubani_painting,
            imageContentDescription = "Hand-painted Madhubani artwork featuring stylized bird and geometric borders",
            photoCredit = "Photo: Bhuvana Meenakshi • CC BY-SA 3.0 • Wikimedia Commons",
            craftInformation = "Also known as Mithila painting, Madhubani art is distinguished by bold double-lined contours, dense geometric borders, and rhythmic motifs of birds, fish, lotus blooms, and sacred narratives filling nearly every space on the surface.",
            history = "Practiced for generations by women of the Mithila region on freshly plastered mud walls and courtyards, the art form moved onto handmade paper and cloth during the mid-20th century, bringing international acclaim and GI protection.",
            culturalSignificance = "Created traditionally for weddings, harvest celebrations, and religious rituals, Madhubani paintings symbolize prosperity, fertility, and harmony with the natural world. Distinct styles include Bharni, Kachni, Tantrik, Godna, and Kohbar.",
            materials = listOf(
                "Handmade cotton paper or canvas",
                "Natural plant and mineral pigments",
                "Lampblack and soot ink",
                "Turmeric, indigo, and rice paste"
            ),
            tools = listOf(
                "Pointed bamboo twigs",
                "Cotton-wrapped matchsticks",
                "Fine natural-hair brushes",
                "Flat mixing bowls for pigment"
            ),
            technique = "Freehand double-line outlining filled with either rhythmic parallel hatching (Kachni) or saturated flat colorwork (Bharni) using natural pigment binders.",
            artisanTraditionStory = "Historically preserved by women across the Mithila region who transformed seasonal courtyard and mud-wall murals into enduring works on handmade paper and cloth.",
            atAGlance = listOf(
                AtAGlanceItem("Origin", "Mithila region"),
                AtAGlanceItem("State", "Bihar"),
                AtAGlanceItem("Category", "Folk Painting"),
                AtAGlanceItem("GI Tag", "Registered"),
                AtAGlanceItem("Key Motif", "Double-line borders"),
                AtAGlanceItem("Primary Base", "Paper, cloth, or mud wall")
            ),
            relatedCraftIds = listOf("odisha-pattachitra", "jaipur-blue-pottery", "thanjavur-doll"),
            howItsMade = listOf(
                CraftStep(1, "Surface Preparation", "Handmade paper or fabric is smoothed and lightly coated so pigment adheres evenly without bleeding."),
                CraftStep(2, "Double-Line Sketching", "Main figures and symmetrical borders are drawn freehand with confident twin outlines."),
                CraftStep(3, "Mixing Natural Colors", "Earth pigments, turmeric, indigo, and soot are blended with natural binders to rich matte consistency."),
                CraftStep(4, "Kachni & Bharni Filling", "Empty areas are filled using either delicate parallel hatching (Kachni) or solid vibrant tones (Bharni)."),
                CraftStep(5, "Border Detailing", "Geometric triangles, petals, and lotus bands frame the composition tightly to unify the narrative.")
            )
        ),
        CraftDetail(
            id = "jaipur-blue-pottery",
            name = "Blue Pottery",
            region = "Jaipur",
            state = "Rajasthan",
            category = "Ceramic Art",
            imageRes = R.drawable.craft_jaipur_blue_pottery,
            imageContentDescription = "Collection of glazed Jaipur Blue Pottery vases displayed at Albert Hall Museum",
            photoCredit = "Photo: Neek-Theri • CC BY-SA 4.0 • Wikimedia Commons",
            craftInformation = "Jaipur Blue Pottery stands apart from ordinary earthenware because its dough contains no conventional clay. Instead, artisans combine crushed quartz stone powder, powdered glass, Multani mitti, and natural gum to create luminous turquoise and cobalt vessels.",
            history = "Tracing its roots to Turko-Persian glazed tile traditions that arrived via Central Asia and Delhi, the craft gained royal patronage in Jaipur during the 19th century under Sawai Ram Singh II and later earned GI recognition.",
            culturalSignificance = "Prized historically for architectural tiles, vases, and tableware, Blue Pottery reflects Jaipur's syncretic artistic heritage. Hand-painted floral vines, birds, and geometric arabesques make each vessel both functional and ornamental.",
            materials = listOf(
                "Quartz stone powder",
                "Powdered glass",
                "Multani mitti (Fuller's earth)",
                "Borax and natural gum",
                "Cobalt oxide and copper oxide pigments"
            ),
            tools = listOf(
                "Plaster of Paris moulds",
                "Rolling pins and trimming blades",
                "Squirrel-hair painting brushes",
                "Brick wood- or gas-fired kiln"
            ),
            technique = "Clay-free quartz-dough press moulding followed by quartz-slip coating, mineral-oxide freehand brushwork, clear glazing, and single low-to-medium temperature firing.",
            artisanTraditionStory = "Kept alive by craft workshops across Jaipur and surrounding clusters such as Kot Jewar, where separate specialists prepare the quartz dough, mould vessels, paint cobalt motifs, and oversee careful kiln firing.",
            atAGlance = listOf(
                AtAGlanceItem("Origin", "Jaipur"),
                AtAGlanceItem("State", "Rajasthan"),
                AtAGlanceItem("Category", "Ceramic Art"),
                AtAGlanceItem("GI Tag", "Registered"),
                AtAGlanceItem("Signature Trait", "Clay-free quartz body"),
                AtAGlanceItem("Key Colors", "Cobalt blue & turquoise")
            ),
            relatedCraftIds = listOf("thanjavur-doll", "madhubani-painting", "odisha-pattachitra"),
            howItsMade = listOf(
                CraftStep(1, "Preparing Quartz Dough", "Quartz powder, glass dust, Multani mitti, borax, and gum are kneaded with water into a smooth dough."),
                CraftStep(2, "Moulding the Vessel", "The dough is rolled flat and pressed gently into plaster moulds dusted with wood ash to prevent sticking."),
                CraftStep(3, "Drying & Smoothing", "Unmoulded forms air-dry carefully before artisans sand away seams and coat the surface with a quartz slip."),
                CraftStep(4, "Hand-Painting Motifs", "Floral vines and geometric patterns are painted finely using mineral oxides such as cobalt and copper."),
                CraftStep(5, "Glazing & Single Firing", "Each piece is dipped in a clear glaze and fired carefully at low-to-medium temperature to reveal its glossy finish.")
            )
        ),
        CraftDetail(
            id = "odisha-pattachitra",
            name = "Pattachitra",
            region = "Raghurajpur",
            state = "Odisha",
            category = "Scroll Painting",
            imageRes = R.drawable.craft_odisha_pattachitra,
            imageContentDescription = "Classical Odisha Pattachitra painting depicting mythological boat scene on dark background",
            photoCredit = "Photo: Sumita Roy Dutta • CC BY-SA 4.0 • Wikimedia Commons",
            craftInformation = "Pattachitra (from Sanskrit patta meaning cloth and chitra meaning picture) is an intricate classical scroll-painting art created on prepared cotton canvas using stone-ground natural pigments and crisp, lyrical brushwork.",
            history = "Closely tied to the Jagannath temple traditions of Puri and the heritage craft village of Raghurajpur, Pattachitra has been practiced by Chitrakara artisan families for centuries and holds Geographical Indication (GI) protection.",
            culturalSignificance = "Each painting functions as both devotional art and visual storytelling, capturing episodes from Jagannath lore, the Ramayana, and Radha-Krishna legends within richly ornamented floral borders.",
            materials = listOf(
                "Treated cotton cloth (patta)",
                "Tamarind-seed glue",
                "Fine chalk powder (khadi)",
                "Conch-shell white, lampblack & stone colors",
                "Natural tree lacquer"
            ),
            tools = listOf(
                "Flat burnishing stones",
                "Fine handmade brushes",
                "Coconut-shell pigment cups",
                "Bamboo straightedges"
            ),
            technique = "Tamarind-primed cotton cloth burnished to a leathery finish, outlined directly with a brush, layered with stone-ground pigments, and sealed lightly with warm natural lacquer.",
            artisanTraditionStory = "Practiced as a collective household craft by Chitrakara families in Raghurajpur, where canvas preparation, pigment grinding, border framing, and narrative figure painting are passed down together.",
            atAGlance = listOf(
                AtAGlanceItem("Origin", "Raghurajpur / Puri"),
                AtAGlanceItem("State", "Odisha"),
                AtAGlanceItem("Category", "Scroll Painting"),
                AtAGlanceItem("GI Tag", "Registered"),
                AtAGlanceItem("Artisan Guild", "Chitrakara families"),
                AtAGlanceItem("Primary Base", "Tamarind-primed cloth")
            ),
            relatedCraftIds = listOf("madhubani-painting", "kanchipuram-silk", "jaipur-blue-pottery"),
            howItsMade = listOf(
                CraftStep(1, "Preparing the Patta Canvas", "Two layers of cotton cloth are bonded using tamarind-seed paste and coated repeatedly with soft chalk."),
                CraftStep(2, "Burnishing Smooth", "Once dry, the surface is rubbed gently with smooth stones until it takes on a fine, leather-like finish."),
                CraftStep(3, "Outlining Borders & Figures", "Artisans draw crisp ornamental borders first, then lay out balanced mythological figures directly with a brush."),
                CraftStep(4, "Applying Natural Pigments", "Flat mineral colors are filled in carefully from background tones to garments, followed by fine black linework."),
                CraftStep(5, "Warm Lacquer Polish", "The completed painting is gently warmed over charcoal embers while natural lacquer seals and deepens the hues.")
            )
        )
    )

    private val byId: Map<String, CraftDetail> = allCrafts.associateBy { it.id }

    fun findById(id: String): CraftDetail? = byId[id]

    fun findByState(stateName: String): CraftDetail? =
        allCrafts.firstOrNull { it.state.equals(stateName.trim(), ignoreCase = true) }

    fun relatedFor(craft: CraftDetail): List<CraftDetail> =
        craft.relatedCraftIds.mapNotNull { byId[it] }
}
