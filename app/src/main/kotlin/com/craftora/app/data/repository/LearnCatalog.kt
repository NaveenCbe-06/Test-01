package com.craftora.app.data.repository

import com.craftora.app.R
import com.craftora.app.data.model.ArtisanStory
import com.craftora.app.data.model.CraftLesson
import com.craftora.app.data.model.CraftTopic
import com.craftora.app.data.model.LessonDifficulty
import com.craftora.app.data.model.QuizQuestion

/**
 * Factual, verified lessons, community craft stories, and quiz questions for the Learning Center.
 */
object LearnCatalog {

    val lessons: List<CraftLesson> = listOf(
        CraftLesson(
            id = "lesson-gi-tags",
            title = "Understanding Geographical Indication (GI) Tags",
            summary = "How GI recognition protects authentic regional crafts and artisan communities across India.",
            topic = CraftTopic.HERITAGE,
            difficulty = LessonDifficulty.BEGINNER,
            readingTimeMinutes = 3,
            imageRes = R.drawable.craft_kalamkari,
            imageContentDescription = "Traditional Kalamkari narrative textile painting preserved in The British Museum",
            photoCredit = "Photo: The British Museum • CC BY-SA 4.0 • Wikimedia Commons",
            bodyParagraphs = listOf(
                "A Geographical Indication (GI) tag identifies crafts that originate in a specific town, district, or region and carry qualities tied directly to that place's materials and skills.",
                "In India, registered GI crafts such as Kanchipuram Silk, Thanjavur Doll, Madhubani Painting, Jaipur Blue Pottery, Odisha Pattachitra, and Bhavani Jamakkalam protect traditional guilds against imitation.",
                "When buying handmade items, checking for authentic regional provenance helps sustain multi-generational craft livelihoods."
            ),
            keyTakeaway = "GI tags safeguard both the cultural identity of a region and the authenticity of handmade goods."
        ),
        CraftLesson(
            id = "lesson-korvai-weaving",
            title = "The Korvai Technique in Kanchipuram Silk",
            summary = "Learn how two weavers coordinate three shuttles to interlock contrasting saree borders.",
            topic = CraftTopic.TEXTILES,
            difficulty = LessonDifficulty.INTERMEDIATE,
            readingTimeMinutes = 4,
            imageRes = R.drawable.craft_kanchipuram_silk,
            imageContentDescription = "Silk warp threads prepared on a traditional Kanchipuram pit handloom",
            photoCredit = "Photo: McKay Savage • CC BY 2.0 • Wikimedia Commons",
            bodyParagraphs = listOf(
                "Kanchipuram sarees are celebrated for contrast borders that appear fused seamlessly into the saree body rather than stitched on afterward.",
                "In the Korvai method, weavers work with three shuttles at once—locking the border weft threads directly onto the body warp at every throw.",
                "The result is a remarkably durable join using three-ply twisted mulberry silk and silver-gilt zari."
            ),
            keyTakeaway = "Three-shuttle interlocking gives Kanchipuram borders their signature crisp edge and heirloom strength."
        ),
        CraftLesson(
            id = "lesson-natural-pigments",
            title = "Natural Pigments in Mithila & Pattachitra Art",
            summary = "Explore how soot, turmeric, chalk, and stone-ground minerals create lasting folk colors.",
            topic = CraftTopic.PAINTING,
            difficulty = LessonDifficulty.INTERMEDIATE,
            readingTimeMinutes = 4,
            imageRes = R.drawable.craft_madhubani_painting,
            imageContentDescription = "Hand-painted Madhubani folk artwork with geometric borders and natural tones",
            photoCredit = "Photo: Bhuvana Meenakshi • CC BY-SA 3.0 • Wikimedia Commons",
            bodyParagraphs = listOf(
                "Traditional Indian painting guilds prepare their own palettes using plant extracts, earth clays, lampblack soot, and powdered shells.",
                "In Odisha Pattachitra, cotton cloth is primed with tamarind-seed glue and soft chalk before burnishing smooth with river stones.",
                "Madhubani artists traditionally worked with bamboo twigs and cotton-wrapped sticks, creating bold double-line contours before filling spaces with Bharni or Kachni patterns."
            ),
            keyTakeaway = "Surface preparation and mineral pigments give traditional scrolls and folk paintings long-lasting matte depth."
        ),
        CraftLesson(
            id = "lesson-quartz-pottery",
            title = "Why Jaipur Blue Pottery Uses No Clay",
            summary = "Discover the Turko-Persian quartz-and-glass recipe behind Jaipur's luminous glazed ceramics.",
            topic = CraftTopic.CERAMICS,
            difficulty = LessonDifficulty.INTERMEDIATE,
            readingTimeMinutes = 3,
            imageRes = R.drawable.craft_jaipur_blue_pottery,
            imageContentDescription = "Jaipur Blue Pottery vessels displayed at Albert Hall Museum",
            photoCredit = "Photo: Neek-Theri • CC BY-SA 4.0 • Wikimedia Commons",
            bodyParagraphs = listOf(
                "Unlike conventional earthenware shaped on a wheel from wet clay, Jaipur Blue Pottery is molded from crushed quartz stone powder, powdered glass, Multani mitti, borax, and natural gum.",
                "Mineral oxides—especially cobalt for deep blue and copper for turquoise—are brushed freehand onto the dried body before applying a clear glaze.",
                "Each vessel is fired carefully in a single firing cycle, resulting in its crisp translucent sheen."
            ),
            keyTakeaway = "Its clay-free quartz formula makes Jaipur Blue Pottery structurally distinct from terracotta."
        ),
        CraftLesson(
            id = "lesson-balanced-dolls",
            title = "Physics & Balance of the Thanjavur Doll",
            summary = "See how a curved, weighted clay base turns a handmade doll into a gentle bobbing sculpture.",
            topic = CraftTopic.CERAMICS,
            difficulty = LessonDifficulty.BEGINNER,
            readingTimeMinutes = 3,
            imageRes = R.drawable.craft_thanjavur_doll,
            imageContentDescription = "Hand-painted Thanjavur Thalaiyatti Bommai doll with curved weighted base",
            photoCredit = "Photo: Yercaud-elango • CC BY 4.0 • Wikimedia Commons",
            bodyParagraphs = listOf(
                "Known in Tamil as Thalaiyatti Bommai, the Thanjavur doll is molded in hollow halves from alluvial river clay and papier-mâché pulp.",
                "Artisans weight the broad rounded bottom carefully so the center of gravity always stays very low.",
                "When tilted gently, the figure oscillates softly in rhythm before returning naturally to its upright posture."
            ),
            keyTakeaway = "A low center of gravity combined with hollow upper molding produces the doll's iconic sway."
        ),
        CraftLesson(
            id = "lesson-regional-motifs",
            title = "Reading Traditional Indian Craft Motifs",
            summary = "Spot recurring peacocks, lotuses, temple borders, and geometric vines across states.",
            topic = CraftTopic.TEXTILES,
            difficulty = LessonDifficulty.ADVANCED,
            readingTimeMinutes = 5,
            imageRes = R.drawable.craft_banarasi_brocade,
            imageContentDescription = "Historic Varanasi Banarasi silk textile with woven gold zari floral motifs",
            photoCredit = "Photo: Public domain • Wikimedia Commons",
            bodyParagraphs = listOf(
                "Motifs in Indian crafts carry visual language rooted in regional ecology, temple architecture, and seasonal festivals.",
                "Temple-tip triangular borders appear in Manipur's Moirang Phee and South Indian silk weaves, while lotus and fish emblems symbolize prosperity in Mithila art.",
                "Recognizing recurring motifs turns every woven cloth or painted scroll into a readable map of cultural history."
            ),
            keyTakeaway = "Traditional motifs record regional nature, architecture, and ceremonial stories without written words."
        )
    )

    private val byId: Map<String, CraftLesson> = lessons.associateBy { it.id }

    fun findLessonById(id: String): CraftLesson? = byId[id]

    fun previousLessonOf(id: String): CraftLesson? {
        val index = lessons.indexOfFirst { it.id == id }
        return if (index > 0) lessons[index - 1] else null
    }

    fun nextLessonOf(id: String): CraftLesson? {
        val index = lessons.indexOfFirst { it.id == id }
        return if (index >= 0 && index < lessons.lastIndex) lessons[index + 1] else null
    }

    val stories: List<ArtisanStory> = listOf(
        ArtisanStory(
            id = "story-raghurajpur",
            title = "The Painted Village Tradition",
            community = "Chitrakara painting families",
            state = "Odisha",
            summary = "How households in Raghurajpur preserve scroll and palm-leaf storytelling together.",
            storyBody = "In the heritage craft village of Raghurajpur near Puri, painting is practiced as a shared household tradition. While elders prepare tamarind-primed cotton canvases and stone pigments, younger learners practice border symmetry and delicate brushwork before attempting full mythological compositions."
        ),
        ArtisanStory(
            id = "story-kanchipuram",
            title = "Rhythm of the Pit Loom",
            community = "Hereditary silk weavers",
            state = "Tamil Nadu",
            summary = "Inside the collaborative coordination behind every interlocked silk border.",
            storyBody = "Weaving a traditional Korvai Kanchipuram saree requires quiet teamwork. Two weavers move three shuttles in steady synchronization across the pit loom so contrasting border hues lock cleanly into the central body—a rhythm passed down through patient apprenticeship."
        ),
        ArtisanStory(
            id = "story-mithila",
            title = "Courtyard Walls to Paper",
            community = "Women artists of Mithila",
            state = "Bihar",
            summary = "How seasonal home rituals transformed into an internationally celebrated folk art.",
            storyBody = "For generations, women across the Mithila region painted ceremonial murals on freshly mud-plastered home walls for weddings and festivals. Transitioning those compositions onto handmade paper allowed the visual language of geometric borders and natural pigments to endure year-round."
        ),
        ArtisanStory(
            id = "story-jaipur-potters",
            title = "Craft Without Clay",
            community = "Blue Pottery artisan workshops",
            state = "Rajasthan",
            summary = "Collective division of skill across quartz-dough moulding, painting, and kiln firing.",
            storyBody = "In Jaipur's Blue Pottery clusters, vessels emerge through careful teamwork rather than a single potter's wheel. Dough preparation from crushed quartz and glass, plaster-mould shaping, freehand cobalt floral brushwork, glazing, and low-temperature firing are each handled by experienced craft hands."
        ),
        ArtisanStory(
            id = "story-thanjavur-makers",
            title = "Keeping the Balance Alive",
            community = "Traditional doll-making households",
            state = "Tamil Nadu",
            summary = "How family workshops in Thanjavur protect the delicate physics of Thalaiyatti Bommai.",
            storyBody = "In Thanjavur's doll-making households, shaping a balanced Thalaiyatti Bommai involves patient drying and careful hand weighting inside the rounded base. Younger apprentices often begin with smoothing seams and painting simple border strokes before mastering expressive faces."
        )
    )

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "q1",
            prompt = "Which primary ingredient replaces conventional clay in Jaipur Blue Pottery?",
            options = listOf("Volcanic ash", "Crushed quartz stone powder", "Limestone plaster", "Sandstone gravel"),
            correctIndex = 1,
            explanation = "Jaipur Blue Pottery is molded from quartz stone powder, powdered glass, Multani mitti, borax, and natural gum."
        ),
        QuizQuestion(
            id = "q2",
            prompt = "How many shuttles are coordinated in the traditional Korvai weaving of Kanchipuram silk?",
            options = listOf("One shuttle", "Two shuttles", "Three shuttles", "Five shuttles"),
            correctIndex = 2,
            explanation = "The Korvai technique uses three shuttles so contrasting borders interlock directly into the saree body."
        ),
        QuizQuestion(
            id = "q3",
            prompt = "Which heritage village in Odisha is closely linked to classical Pattachitra painting?",
            options = listOf("Channapatna", "Raghurajpur", "Pochampally", "Kullu"),
            correctIndex = 1,
            explanation = "Raghurajpur near Puri is renowned for its Chitrakara families practicing Pattachitra."
        ),
        QuizQuestion(
            id = "q4",
            prompt = "What keeps a Thanjavur Doll returning upright after being gently nudged?",
            options = listOf("A wooden dowel inside", "A weighted curved base", "An internal metal spring", "A flat pedestal stand"),
            correctIndex = 1,
            explanation = "Its hollow upper body and weighted rounded bottom keep the center of gravity low so it sways back upright."
        ),
        QuizQuestion(
            id = "q5",
            prompt = "Which flower became the first from Tamil Nadu to receive a Geographical Indication (GI) tag (2012–13)?",
            options = listOf("Kanchipuram Lotus", "Madurai Malli", "Nilgiri Marigold", "Thanjavur Rose"),
            correctIndex = 1,
            explanation = "Madurai Malli (jasmine) received GI status in 2012–13 as the first flower from Tamil Nadu accorded that recognition."
        ),
        QuizQuestion(
            id = "q6",
            prompt = "In which district of Tamil Nadu are Pattamadai korai reed mats traditionally woven?",
            options = listOf("Erode", "Tirunelveli", "Madurai", "Kancheepuram"),
            correctIndex = 1,
            explanation = "Pattamadai Mats are handwoven along the Thamirabarani river in Tirunelveli district using split korai reed grass."
        ),
        QuizQuestion(
            id = "q7",
            prompt = "Bhavani Jamakkalam refers to GI-tagged handwoven blankets and carpets from which district?",
            options = listOf("Erode", "Thanjavur", "Kancheepuram", "Madurai"),
            correctIndex = 0,
            explanation = "Bhavani Jamakkalam is woven in Bhavani, Erode district, and received GI recognition in 2005–06."
        ),
        QuizQuestion(
            id = "q8",
            prompt = "Which distinctive drawing trait characterizes traditional Madhubani (Mithila) paintings?",
            options = listOf("Wet-on-wet oil blending", "Double-line contours & dense borders", "Molten wax engraving", "Monochrome charcoal shading"),
            correctIndex = 1,
            explanation = "Madhubani paintings are distinguished by bold double-line outlines and geometric borders filled via Kachni or Bharni techniques."
        )
    )
}
