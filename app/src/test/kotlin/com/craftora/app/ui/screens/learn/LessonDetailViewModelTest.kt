package com.craftora.app.ui.screens.learn

import com.craftora.app.data.repository.LearningProgressRepository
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
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LessonDetailViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Before fun setUp() = Dispatchers.setMain(dispatcher)
    @After fun tearDown() = Dispatchers.resetMain()

    @Test
    fun lessonDetail_tracksCompletionAndExposesNeighbors() = runTest {
        val repo = object : LearningProgressRepository {
            private val ids = MutableStateFlow<Set<String>>(emptySet())
            override val completedLessonIds: StateFlow<Set<String>> = ids.asStateFlow()
            override val quizzesCompleted: StateFlow<Int> = MutableStateFlow(0)
            override val bestQuizScore: StateFlow<Int> = MutableStateFlow(0)
            override val bestQuizTotal: StateFlow<Int> = MutableStateFlow(0)
            override fun toggleLessonCompleted(lessonId: String) {
                ids.update { if (it.contains(lessonId)) it - lessonId else it + lessonId }
            }
            override fun recordQuizCompleted(score: Int, total: Int) {}
        }

        val vm = LessonDetailViewModel("lesson-gi-tags", repo)
        val states = mutableListOf<LessonDetailUiState>()
        val job = launch { vm.uiState.collect { states.add(it) } }
        advanceUntilIdle()

        assertEquals(1, states.last().lessonNumber)
        assertNull(states.last().previousLessonId)
        assertNotNull(states.last().nextLessonId)
        assertFalse(states.last().isCompleted)

        vm.onToggleCompleted()
        advanceUntilIdle()
        assertTrue(states.last().isCompleted)
        job.cancel()
    }
}
