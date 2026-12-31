package com.craftora.app.data.model

import androidx.annotation.DrawableRes

/**
 * Topics available in the single Topics filter row of the Learning Center.
 */
enum class CraftTopic(val label: String) {
    ALL("All"),
    TEXTILES("Textiles"),
    PAINTING("Painting"),
    CERAMICS("Ceramics"),
    HERITAGE("Heritage")
}

/**
 * Difficulty level shown on lesson cards and inside the lesson reader.
 */
enum class LessonDifficulty(val label: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced")
}

data class CraftLesson(
    val id: String,
    val title: String,
    val summary: String,
    val topic: CraftTopic,
    val difficulty: LessonDifficulty,
    val readingTimeMinutes: Int,
    @param:DrawableRes val imageRes: Int,
    val imageContentDescription: String,
    val photoCredit: String,
    val bodyParagraphs: List<String>,
    val keyTakeaway: String
) {
    val readTimeLabel: String
        get() = "$readingTimeMinutes min read"
}

/**
 * Collective craft-tradition stories (no fabricated individual artisan names).
 */
data class ArtisanStory(
    val id: String,
    val title: String,
    val community: String,
    val state: String,
    val summary: String,
    val storyBody: String
)

data class QuizQuestion(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)
