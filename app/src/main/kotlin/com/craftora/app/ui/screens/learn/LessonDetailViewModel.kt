package com.craftora.app.ui.screens.learn

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.craftora.app.data.model.CraftLesson
import com.craftora.app.data.repository.InMemoryLearningProgressRepository
import com.craftora.app.data.repository.LearnCatalog
import com.craftora.app.data.repository.LearningProgressRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class LessonDetailUiState(
    val lesson: CraftLesson? = null,
    val lessonNumber: Int = 0,
    val totalLessons: Int = LearnCatalog.lessons.size,
    val isCompleted: Boolean = false,
    val previousLessonId: String? = null,
    val nextLessonId: String? = null
)

class LessonDetailViewModel(
    lessonId: String,
    private val progressRepository: LearningProgressRepository = InMemoryLearningProgressRepository
) : ViewModel() {

    private val lesson: CraftLesson? = LearnCatalog.findLessonById(lessonId)
    private val lessonNumber: Int = lesson?.let { l ->
        LearnCatalog.lessons.indexOfFirst { it.id == l.id } + 1
    } ?: 0
    private val prevId: String? = lesson?.let { LearnCatalog.previousLessonOf(it.id)?.id }
    private val nextId: String? = lesson?.let { LearnCatalog.nextLessonOf(it.id)?.id }

    val uiState: StateFlow<LessonDetailUiState> = progressRepository.completedLessonIds
        .map { completedIds ->
            LessonDetailUiState(
                lesson = lesson,
                lessonNumber = lessonNumber,
                totalLessons = LearnCatalog.lessons.size,
                isCompleted = lesson != null && completedIds.contains(lesson.id),
                previousLessonId = prevId,
                nextLessonId = nextId
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = LessonDetailUiState(
                lesson = lesson,
                lessonNumber = lessonNumber,
                totalLessons = LearnCatalog.lessons.size,
                isCompleted = lesson != null && progressRepository.completedLessonIds.value.contains(lesson.id),
                previousLessonId = prevId,
                nextLessonId = nextId
            )
        )

    fun onToggleCompleted() {
        lesson?.let { progressRepository.toggleLessonCompleted(it.id) }
    }
}
