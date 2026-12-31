package com.craftora.app.data.local

import android.content.Context
import android.graphics.BitmapFactory
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.craftora.app.data.repository.AllIndiaCraftRecords
import com.craftora.app.data.repository.CraftCatalog
import com.craftora.app.data.repository.IndiaMapLoader
import com.craftora.app.data.repository.LearnCatalog
import com.craftora.app.data.repository.TamilNaduFeaturedCatalog
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Verifies real on-disk Room SQLite persistence across database close/reopen,
 * offline GeoJSON map loading, and local WebP drawable decoding without internet.
 */
@RunWith(AndroidJUnit4::class)
class CraftoraOfflinePersistenceTest {

    private val dbName = "offline_persistence_test.db"

    @After
    fun tearDown() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        context.deleteDatabase(dbName)
    }

    @Test
    fun offlineDatabase_persistsAllEntitiesAcrossRestart() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()
        context.deleteDatabase(dbName)

        // Session 1: seed crafts and write user data
        val session1 = Room.databaseBuilder(context, CraftoraDatabase::class.java, dbName).build()
        session1.craftDao().upsertAll(AllIndiaCraftRecords.allRecords)
        session1.savedCraftDao().upsert(SavedCraftEntity("thanjavur-doll", 1000L))
        session1.lessonProgressDao().upsert(LessonProgressEntity("lesson-gi-tags", true, 2000L))
        session1.quizResultDao().insert(QuizResultEntity(score = 7, totalQuestions = 8, takenAtEpochMs = 3000L))
        session1.userPreferenceDao().upsert(
            UserPreferenceEntity(
                darkThemeEnabled = false,
                displayName = "Offline Learner",
                learnerBio = "Testing local persistence"
            )
        )
        session1.close()

        // Session 2: reopen fresh database instance simulating app restart with no internet
        val session2 = Room.databaseBuilder(context, CraftoraDatabase::class.java, dbName).build()
        assertEquals(28, session2.craftDao().count())
        assertTrue(session2.savedCraftDao().isSaved("thanjavur-doll"))
        assertEquals(listOf("lesson-gi-tags"), session2.lessonProgressDao().observeCompletedLessonIds().first())
        val bestQuiz = session2.quizResultDao().observeBestResult().first()
        assertEquals(7, bestQuiz?.score)
        assertEquals(8, bestQuiz?.totalQuestions)
        val prefs = session2.userPreferenceDao().getPreferencesOnce()
        assertNotNull(prefs)
        assertFalse(prefs!!.darkThemeEnabled)
        assertEquals("Offline Learner", prefs.displayName)
        session2.close()
    }

    @Test
    fun localImagesAndMapAsset_loadCompletelyOffline() = runTest {
        val context = ApplicationProvider.getApplicationContext<Context>()

        val imageResIds = buildSet {
            CraftCatalog.allCrafts.forEach { add(it.imageRes) }
            LearnCatalog.lessons.forEach { add(it.imageRes) }
            TamilNaduFeaturedCatalog.featuredItems.mapNotNull { it.imageRes }.forEach { add(it) }
        }
        assertTrue(imageResIds.size >= 10)
        imageResIds.forEach { resId ->
            val bitmap = BitmapFactory.decodeResource(context.resources, resId)
            assertNotNull("Failed to decode offline drawable $resId", bitmap)
            assertTrue(bitmap.width > 0 && bitmap.height > 0)
            bitmap.recycle()
        }

        val mapData = IndiaMapLoader.loadFromAssets(context)
        assertEquals(28, mapData.regions.count { it.isState })
    }
}
