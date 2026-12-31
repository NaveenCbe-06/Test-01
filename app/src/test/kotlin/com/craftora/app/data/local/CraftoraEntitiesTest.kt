package com.craftora.app.data.local

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CraftoraEntitiesTest {

    @Test
    fun userPreferenceDefaults_matchEarthyDarkTheme() {
        val prefs = UserPreferenceEntity()
        assertEquals(UserPreferenceEntity.SINGLETON_ID, prefs.id)
        assertTrue(prefs.darkThemeEnabled)
        assertEquals("Craftora Learner", prefs.displayName)
    }

    @Test
    fun quizAndProgressEntities_storeExpectedValues() {
        val lesson = LessonProgressEntity(
            lessonId = "lesson-gi-tags",
            isCompleted = true,
            updatedAtEpochMs = 100L
        )
        val quiz = QuizResultEntity(
            score = 4,
            totalQuestions = 4,
            takenAtEpochMs = 200L
        )
        val saved = SavedCraftEntity(
            craftId = "thanjavur-doll",
            savedAtEpochMs = 300L
        )
        assertTrue(lesson.isCompleted)
        assertEquals(4, quiz.score)
        assertEquals("thanjavur-doll", saved.craftId)
    }
}
