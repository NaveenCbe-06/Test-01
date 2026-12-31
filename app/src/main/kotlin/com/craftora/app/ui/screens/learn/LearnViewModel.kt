package com.craftora.app.ui.screens.learn

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.craftora.app.data.model.ArtisanStory
import com.craftora.app.data.model.CraftLesson
import com.craftora.app.data.model.CraftTopic
import com.craftora.app.data.model.QuizQuestion
import com.craftora.app.data.repository.InMemoryLearningProgressRepository
import com.craftora.app.data.repository.LearnCatalog
import com.craftora.app.data.repository.LearningProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update

data class QuizSessionState(
    val isOpen: Boolean = false,
    val questionIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val answerResults: List<Boolean> = emptyList(),
    val score: Int = 0,
    val validationHint: String? = null,
    val isFinished: Boolean = false
) {
    val accuracyPercent: Int
        get() = if (answerResults.isEmpty()) 0 else (score * 100) / answerResults.size
}

data class LearnUiState(
    val selectedTopic: CraftTopic = CraftTopic.ALL,
    val allLessons: List<CraftLesson> = LearnCatalog.lessons,
    val completedLessonIds: Set<String> = emptySet(),
    val stories: List<ArtisanStory> = LearnCatalog.stories,
    val quizQuestions: List<QuizQuestion> = LearnCatalog.quizQuestions,
    val activeLesson: CraftLesson? = null,
    val activeStory: ArtisanStory? = null,
    val quizSession: QuizSessionState = QuizSessionState()
) {
    val filteredLessons: List<CraftLesson>
        get() = if (selectedTopic == CraftTopic.ALL) {
            allLessons
        } else {
            allLessons.filter { it.topic == selectedTopic }
        }

    val completedCount: Int
        get() = completedLessonIds.count { id -> allLessons.any { it.id == id } }

    val progressFraction: Float
        get() = if (allLessons.isEmpty()) 0f else completedCount.toFloat() / allLessons.size.toFloat()
}

class LearnViewModel(
    private val progressRepository: LearningProgressRepository = InMemoryLearningProgressRepository
) : ViewModel() {

    private val selectedTopic = MutableStateFlow(CraftTopic.ALL)
    private val activeLesson = MutableStateFlow<CraftLesson?>(null)
    private val activeStory = MutableStateFlow<ArtisanStory?>(null)
    private val quizSession = MutableStateFlow(QuizSessionState())

    val uiState: StateFlow<LearnUiState> = combine(
        selectedTopic,
        progressRepository.completedLessonIds,
        activeLesson,
        activeStory,
        quizSession
    ) { topic, completedIds, lesson, story, quiz ->
        LearnUiState(
            selectedTopic = topic,
            completedLessonIds = completedIds,
            activeLesson = lesson,
            activeStory = story,
            quizSession = quiz
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = LearnUiState(
            completedLessonIds = progressRepository.completedLessonIds.value
        )
    )

    fun onTopicSelected(topic: CraftTopic) {
        selectedTopic.value = topic
    }

    fun onOpenLesson(lesson: CraftLesson) {
        activeLesson.value = lesson
    }

    fun onDismissLesson() {
        activeLesson.value = null
    }

    fun onToggleLessonCompleted(lessonId: String) {
        progressRepository.toggleLessonCompleted(lessonId)
    }

    fun onOpenStory(story: ArtisanStory) {
        activeStory.value = story
    }

    fun onDismissStory() {
        activeStory.value = null
    }

    fun onStartQuiz() {
        quizSession.value = QuizSessionState(
            isOpen = true,
            questionIndex = 0,
            selectedOptionIndex = null,
            score = 0,
            isFinished = false
        )
    }

    fun onSelectQuizOption(optionIndex: Int) {
        quizSession.update { session ->
            if (!session.isOpen || session.isFinished || session.selectedOptionIndex != null) {
                return@update session
            }
            val question = LearnCatalog.quizQuestions.getOrNull(session.questionIndex) ?: return@update session
            val isCorrect = optionIndex == question.correctIndex
            val nextScore = if (isCorrect) session.score + 1 else session.score
            session.copy(
                selectedOptionIndex = optionIndex,
                answerResults = session.answerResults + isCorrect,
                score = nextScore,
                validationHint = null
            )
        }
    }

    fun onNextQuizQuestion() {
        val session = quizSession.value
        if (!session.isOpen) return
        if (session.selectedOptionIndex == null) {
            quizSession.value = session.copy(validationHint = "Please select an answer before continuing.")
            return
        }
        val nextIndex = session.questionIndex + 1
        if (nextIndex >= LearnCatalog.quizQuestions.size) {
            progressRepository.recordQuizCompleted(session.score, LearnCatalog.quizQuestions.size)
            quizSession.value = session.copy(isFinished = true, validationHint = null)
        } else {
            quizSession.value = session.copy(
                questionIndex = nextIndex,
                selectedOptionIndex = null,
                validationHint = null
            )
        }
    }

    fun onDismissQuiz() {
        quizSession.value = QuizSessionState(isOpen = false)
    }
}
