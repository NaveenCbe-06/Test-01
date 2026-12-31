package com.craftora.app.ui.screens.learn

import com.craftora.app.data.model.CraftTopic
import com.craftora.app.data.repository.LearnCatalog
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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LearnViewModelTest {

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
    fun initialState_hasHonestZeroProgress() = runTest {
        val repo = FakeLearningProgressRepo()
        val viewModel = LearnViewModel(repo)
        val states = mutableListOf<LearnUiState>()
        val job = launch { viewModel.uiState.collect { states.add(it) } }
        advanceUntilIdle()

        assertEquals(0, states.last().completedCount)
        assertEquals(0f, states.last().progressFraction, 0.001f)
        job.cancel()
    }

    @Test
    fun topicFilter_andLessonCompletion_updateState() = runTest {
        val repo = FakeLearningProgressRepo()
        val viewModel = LearnViewModel(repo)
        val states = mutableListOf<LearnUiState>()
        val job = launch { viewModel.uiState.collect { states.add(it) } }
        advanceUntilIdle()

        viewModel.onTopicSelected(CraftTopic.TEXTILES)
        advanceUntilIdle()
        assertTrue(states.last().filteredLessons.all { it.topic == CraftTopic.TEXTILES })

        val lessonId = states.last().allLessons.first().id
        viewModel.onToggleLessonCompleted(lessonId)
        advanceUntilIdle()
        assertEquals(1, states.last().completedCount)
        assertTrue(states.last().progressFraction > 0f)

        viewModel.onToggleLessonCompleted(lessonId)
        advanceUntilIdle()
        assertEquals(0, states.last().completedCount)
        job.cancel()
    }

    @Test
    fun quizSession_tracksScoreAndRecordsCompletion() = runTest {
        val repo = FakeLearningProgressRepo()
        val viewModel = LearnViewModel(repo)
        val states = mutableListOf<LearnUiState>()
        val job = launch { viewModel.uiState.collect { states.add(it) } }
        advanceUntilIdle()

        viewModel.onStartQuiz()
        advanceUntilIdle()
        assertTrue(states.last().quizSession.isOpen)

        // Cannot advance without selecting an answer
        viewModel.onNextQuizQuestion()
        advanceUntilIdle()
        assertEquals(0, states.last().quizSession.questionIndex)
        assertTrue(states.last().quizSession.validationHint != null)

        val questions = states.last().quizQuestions
        assertEquals(8, questions.size)
        questions.forEachIndexed { idx, q ->
            viewModel.onSelectQuizOption(q.correctIndex)
            // Selecting again on the same question must not double-score
            viewModel.onSelectQuizOption((q.correctIndex + 1) % q.options.size)
            advanceUntilIdle()
            assertEquals(idx + 1, states.last().quizSession.answerResults.size)
            viewModel.onNextQuizQuestion()
            advanceUntilIdle()
        }
        advanceUntilIdle()

        val finished = states.last().quizSession
        assertTrue(finished.isFinished)
        assertEquals(questions.size, finished.score)
        assertEquals(100, finished.accuracyPercent)
        assertEquals(questions.size, finished.answerResults.count { it })
        assertEquals(1, repo.quizzesCompleted.value)
        assertEquals(questions.size, repo.bestQuizScore.value)

        viewModel.onDismissQuiz()
        advanceUntilIdle()
        assertFalse(states.last().quizSession.isOpen)
        job.cancel()
    }

    @Test
    fun lessons_haveDifficultyReadingTimeAndNavigationChain() {
        val lessons = LearnCatalog.lessons
        assertTrue(lessons.size >= 6)
        lessons.forEach { lesson ->
            assertTrue(lesson.readingTimeMinutes > 0)
            assertTrue(lesson.readTimeLabel.endsWith("min read"))
            assertTrue(lesson.difficulty.label.isNotBlank())
            assertTrue(lesson.bodyParagraphs.isNotEmpty())
        }

        val first = lessons.first()
        val second = lessons[1]
        val last = lessons.last()
        assertEquals(null, LearnCatalog.previousLessonOf(first.id))
        assertEquals(second.id, LearnCatalog.nextLessonOf(first.id)?.id)
        assertEquals(first.id, LearnCatalog.previousLessonOf(second.id)?.id)
        assertEquals(null, LearnCatalog.nextLessonOf(last.id))
    }
}

private class FakeLearningProgressRepo : LearningProgressRepository {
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
