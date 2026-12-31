package com.craftora.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "crafts")
data class CraftEntity(
    @PrimaryKey val id: String,
    val name: String,
    val region: String,
    val state: String,
    val category: String,
    val summary: String,
    val materials: String = "",
    val technique: String = "",
    val imageSource: String = "",
    val imageSourceUrl: String = "",
    val isFeatured: Boolean = false
)

@Entity(tableName = "saved_crafts")
data class SavedCraftEntity(
    @PrimaryKey val craftId: String,
    val savedAtEpochMs: Long
)

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val isCompleted: Boolean,
    val updatedAtEpochMs: Long
)

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val score: Int,
    val totalQuestions: Int,
    val takenAtEpochMs: Long
)

@Entity(tableName = "user_preferences")
data class UserPreferenceEntity(
    @PrimaryKey val id: Int = SINGLETON_ID,
    val darkThemeEnabled: Boolean = true,
    val displayName: String = "Craftora Learner",
    val learnerBio: String = "Exploring India's living craft heritage"
) {
    companion object {
        const val SINGLETON_ID = 1
    }
}
