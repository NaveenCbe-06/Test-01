package com.craftora.app.data.local

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class CraftoraDatabaseTest {

    private lateinit var db: CraftoraDatabase

    @Before
    fun setUp() {
        db = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            CraftoraDatabase::class.java
        ).allowMainThreadQueries().build()
    }

    @After
    fun tearDown() {
        db.close()
    }

    @Test
    fun savedCrafts_lessonsQuizzesAndPreferences_persistAccurately() = runTest {
        // Saved crafts add / remove
        val savedDao = db.savedCraftDao()
        savedDao.upsert(SavedCraftEntity("thanjavur-doll", 100L))
        assertTrue(savedDao.isSaved("thanjavur-doll"))
        assertEquals(listOf("thanjavur-doll"), savedDao.observeSavedCraftIds().first())

        savedDao.deleteById("thanjavur-doll")
        assertFalse(savedDao.isSaved("thanjavur-doll"))
        assertTrue(savedDao.observeSavedCraftIds().first().isEmpty())

        // Lesson progress persistence
        val lessonDao = db.lessonProgressDao()
        lessonDao.upsert(LessonProgressEntity("lesson-gi-tags", true, 200L))
        assertEquals(listOf("lesson-gi-tags"), lessonDao.observeCompletedLessonIds().first())

        // Quiz results pick highest percentage (4/4 = 100% beats 6/8 = 75%)
        val quizDao = db.quizResultDao()
        quizDao.insert(QuizResultEntity(score = 6, totalQuestions = 8, takenAtEpochMs = 300L))
        quizDao.insert(QuizResultEntity(score = 4, totalQuestions = 4, takenAtEpochMs = 301L))
        assertEquals(2, quizDao.observeAttemptCount().first())
        val best = quizDao.observeBestResult().first()
        assertEquals(4, best?.score)
        assertEquals(4, best?.totalQuestions)

        // User preferences persistence
        val prefsDao = db.userPreferenceDao()
        prefsDao.upsert(
            UserPreferenceEntity(
                darkThemeEnabled = false,
                displayName = "Naveen",
                learnerBio = "South Indian textile enthusiast"
            )
        )
        val storedPrefs = prefsDao.observePreferences().first()
        assertFalse(storedPrefs?.darkThemeEnabled ?: true)
        assertEquals("Naveen", storedPrefs?.displayName)
    }
}
