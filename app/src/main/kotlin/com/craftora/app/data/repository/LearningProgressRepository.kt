package com.craftora.app.data.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Shared learning progress contract used by Learn and Profile screens.
 * Will be persisted in Room in the database step.
 */
interface LearningProgressRepository {
    val completedLessonIds: StateFlow<Set<String>>
    val quizzesCompleted: StateFlow<Int>
    val bestQuizScore: StateFlow<Int>
    val bestQuizTotal: StateFlow<Int>

    fun toggleLessonCompleted(lessonId: String)
    fun recordQuizCompleted(score: Int, total: Int)
}

object InMemoryLearningProgressRepository : LearningProgressRepository {
    private val _completedLessonIds = MutableStateFlow<Set<String>>(emptySet())
    override val completedLessonIds: StateFlow<Set<String>> = _completedLessonIds.asStateFlow()

    private val _quizzesCompleted = MutableStateFlow(0)
    override val quizzesCompleted: StateFlow<Int> = _quizzesCompleted.asStateFlow()

    private val _bestQuizScore = MutableStateFlow(0)
    override val bestQuizScore: StateFlow<Int> = _bestQuizScore.asStateFlow()

    private val _bestQuizTotal = MutableStateFlow(0)
    override val bestQuizTotal: StateFlow<Int> = _bestQuizTotal.asStateFlow()

    override fun toggleLessonCompleted(lessonId: String) {
        _completedLessonIds.update { current ->
            if (current.contains(lessonId)) current - lessonId else current + lessonId
        }
    }

    override fun recordQuizCompleted(score: Int, total: Int) {
        _quizzesCompleted.update { it + 1 }
        if (score >= _bestQuizScore.value) {
            _bestQuizScore.value = score
            _bestQuizTotal.value = total
        }
    }
}
