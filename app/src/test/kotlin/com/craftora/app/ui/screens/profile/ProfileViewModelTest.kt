package com.craftora.app.ui.screens.profile

import com.craftora.app.data.repository.BookmarkRepository
import com.craftora.app.data.repository.LearnCatalog
import com.craftora.app.data.repository.LearningProgressRepository
import com.craftora.app.data.repository.UserPreferencesRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ProfileViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun profileState_unlocksAchievementsOnlyFromRealProgress() = runTest {
        val progress = FakeProgressRepo()
        val bookmarks = FakeProfileBookmarkRepo()
        val prefs = FakePrefsRepo()
        val viewModel = ProfileViewModel(progress, bookmarks, prefs, LearnCatalog.lessons)

        val states = mutableListOf<ProfileUiState>()
        val job = launch { viewModel.uiState.collect { states.add(it) } }
        advanceUntilIdle()

        val initial = states.last()
        assertEquals(0, initial.completedLessons.size)
        assertEquals(0, initial.savedCraftsCount)
        assertEquals(0, initial.quizzesCompletedCount)
        assertTrue(initial.achievements.none { it.isUnlocked })

        // Complete 1 lesson + bookmark 1 craft + finish 1 quiz
        progress.toggleLessonCompleted(LearnCatalog.lessons.first().id)
        bookmarks.toggleBookmark("thanjavur-doll")
        progress.recordQuizCompleted(3, 4)
        advanceUntilIdle()

        val updated = states.last()
        assertEquals(1, updated.completedLessons.size)
        assertEquals(1, updated.savedCraftsCount)
        assertEquals(1, updated.quizzesCompletedCount)
        assertEquals(3, updated.bestQuizScore)
        assertTrue(updated.achievements.first { it.id == "first-lesson" }.isUnlocked)
        assertTrue(updated.achievements.first { it.id == "craft-curator" }.isUnlocked)
        assertTrue(updated.achievements.first { it.id == "quiz-explorer" }.isUnlocked)
        assertFalse(updated.achievements.first { it.id == "sharp-scholar" }.isUnlocked) // 3/4 = 75% < 80%
        assertFalse(updated.achievements.first { it.id == "heritage-scholar" }.isUnlocked)

        // Scoring >= 80% unlocks Sharp Scholar
        progress.recordQuizCompleted(7, 8)
        advanceUntilIdle()
        assertTrue(states.last().achievements.first { it.id == "sharp-scholar" }.isUnlocked)

        // Theme toggle and profile update
        viewModel.onDarkThemeToggle(false)
        viewModel.onSaveProfile("Naveen", "Collector of regional weaves")
        advanceUntilIdle()

        val edited = states.last()
        assertFalse(edited.darkThemeEnabled)
        assertEquals("Naveen", edited.displayName)
        assertEquals("Collector of regional weaves", edited.learnerBio)
        job.cancel()
    }
}

private class FakeProgressRepo : LearningProgressRepository {
    private val _completed = MutableStateFlow<Set<String>>(emptySet())
    override val completedLessonIds: StateFlow<Set<String>> = _completed.asStateFlow()
    private val _quizzes = MutableStateFlow(0)
    override val quizzesCompleted: StateFlow<Int> = _quizzes.asStateFlow()
    private val _bestScore = MutableStateFlow(0)
    override val bestQuizScore: StateFlow<Int> = _bestScore.asStateFlow()
    private val _bestTotal = MutableStateFlow(0)
    override val bestQuizTotal: StateFlow<Int> = _bestTotal.asStateFlow()

    override fun toggleLessonCompleted(lessonId: String) {
        _completed.update { if (it.contains(lessonId)) it - lessonId else it + lessonId }
    }

    override fun recordQuizCompleted(score: Int, total: Int) {
        _quizzes.update { it + 1 }
        if (score >= _bestScore.value) {
            _bestScore.value = score
            _bestTotal.value = total
        }
    }
}

private class FakeProfileBookmarkRepo : BookmarkRepository {
    private val _ids = MutableStateFlow<Set<String>>(emptySet())
    override val savedCraftIds: StateFlow<Set<String>> = _ids.asStateFlow()
    override fun toggleBookmark(craftId: String) {
        _ids.update { if (it.contains(craftId)) it - craftId else it + craftId }
    }
    override fun removeBookmark(craftId: String) {
        _ids.update { it - craftId }
    }
    override fun isBookmarked(craftId: String): Boolean = _ids.value.contains(craftId)
}

private class FakePrefsRepo : UserPreferencesRepository {
    private val _dark = MutableStateFlow(true)
    override val darkThemeEnabled: StateFlow<Boolean> = _dark.asStateFlow()
    private val _name = MutableStateFlow("Craftora Learner")
    override val displayName: StateFlow<String> = _name.asStateFlow()
    private val _bio = MutableStateFlow("Exploring India's living craft heritage")
    override val learnerBio: StateFlow<String> = _bio.asStateFlow()
    override fun setDarkTheme(enabled: Boolean) { _dark.value = enabled }
    override fun updateProfile(name: String, bio: String) {
        if (name.trim().isNotEmpty()) _name.value = name.trim()
        if (bio.trim().isNotEmpty()) _bio.value = bio.trim()
    }
}
