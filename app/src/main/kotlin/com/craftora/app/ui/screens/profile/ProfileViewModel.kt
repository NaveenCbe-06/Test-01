package com.craftora.app.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.craftora.app.data.model.CraftLesson
import com.craftora.app.data.repository.BookmarkRepository
import com.craftora.app.data.repository.InMemoryBookmarkRepository
import com.craftora.app.data.repository.InMemoryLearningProgressRepository
import com.craftora.app.data.repository.InMemoryUserPreferencesRepository
import com.craftora.app.data.repository.LearnCatalog
import com.craftora.app.data.repository.LearningProgressRepository
import com.craftora.app.data.repository.UserPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class AchievementItem(
    val id: String,
    val title: String,
    val requirement: String,
    val isUnlocked: Boolean
)

data class ProfileUiState(
    val displayName: String = "Craftora Learner",
    val learnerBio: String = "Exploring India's living craft heritage",
    val darkThemeEnabled: Boolean = true,
    val completedLessons: List<CraftLesson> = emptyList(),
    val totalLessonCount: Int = LearnCatalog.lessons.size,
    val savedCraftsCount: Int = 0,
    val quizzesCompletedCount: Int = 0,
    val bestQuizScore: Int = 0,
    val bestQuizTotal: Int = 0,
    val achievements: List<AchievementItem> = emptyList(),
    val showEditProfileDialog: Boolean = false,
    val showAboutDialog: Boolean = false
)

class ProfileViewModel(
    private val progressRepository: LearningProgressRepository = InMemoryLearningProgressRepository,
    private val bookmarkRepository: BookmarkRepository = InMemoryBookmarkRepository,
    private val preferencesRepository: UserPreferencesRepository = InMemoryUserPreferencesRepository,
    private val lessonsCatalog: List<CraftLesson> = LearnCatalog.lessons
) : ViewModel() {

    private val showEditDialog = MutableStateFlow(false)
    private val showAboutDialog = MutableStateFlow(false)

    private fun buildUiState(
        name: String,
        bio: String,
        dark: Boolean,
        completedIds: Set<String>,
        quizzes: Int,
        bestScore: Int,
        bestTotal: Int,
        savedCount: Int,
        editOpen: Boolean,
        aboutOpen: Boolean
    ): ProfileUiState {
        val completedLessons = lessonsCatalog.filter { completedIds.contains(it.id) }
        val completedCount = completedLessons.size

        val achievements = listOf(
            AchievementItem(
                id = "first-lesson",
                title = "First Lesson",
                requirement = "Complete 1 lesson in Learn",
                isUnlocked = completedCount >= 1
            ),
            AchievementItem(
                id = "craft-curator",
                title = "Craft Curator",
                requirement = "Bookmark 1 craft to Saved",
                isUnlocked = savedCount >= 1
            ),
            AchievementItem(
                id = "quiz-explorer",
                title = "Quiz Explorer",
                requirement = "Finish 1 knowledge quiz",
                isUnlocked = quizzes >= 1
            ),
            AchievementItem(
                id = "sharp-scholar",
                title = "Sharp Scholar",
                requirement = "Score 80% or higher on a quiz",
                isUnlocked = bestTotal > 0 && (bestScore * 100) / bestTotal >= 80
            ),
            AchievementItem(
                id = "heritage-scholar",
                title = "Heritage Scholar",
                requirement = "Complete all ${lessonsCatalog.size} lessons",
                isUnlocked = lessonsCatalog.isNotEmpty() && completedCount >= lessonsCatalog.size
            )
        )

        return ProfileUiState(
            displayName = name,
            learnerBio = bio,
            darkThemeEnabled = dark,
            completedLessons = completedLessons,
            totalLessonCount = lessonsCatalog.size,
            savedCraftsCount = savedCount,
            quizzesCompletedCount = quizzes,
            bestQuizScore = bestScore,
            bestQuizTotal = bestTotal,
            achievements = achievements,
            showEditProfileDialog = editOpen,
            showAboutDialog = aboutOpen
        )
    }

    val uiState: StateFlow<ProfileUiState> = combine(
        combine(
            preferencesRepository.displayName,
            preferencesRepository.learnerBio,
            preferencesRepository.darkThemeEnabled
        ) { name, bio, dark -> Triple(name, bio, dark) },
        combine(
            progressRepository.completedLessonIds,
            progressRepository.quizzesCompleted,
            progressRepository.bestQuizScore,
            progressRepository.bestQuizTotal
        ) { completedIds, quizzes, bestScore, bestTotal ->
            QuizAndLessonsSnapshot(completedIds, quizzes, bestScore, bestTotal)
        },
        bookmarkRepository.savedCraftIds,
        showEditDialog,
        showAboutDialog
    ) { profile, progress, savedIds, editOpen, aboutOpen ->
        buildUiState(
            name = profile.first,
            bio = profile.second,
            dark = profile.third,
            completedIds = progress.completedIds,
            quizzes = progress.quizzes,
            bestScore = progress.bestScore,
            bestTotal = progress.bestTotal,
            savedCount = savedIds.size,
            editOpen = editOpen,
            aboutOpen = aboutOpen
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = buildUiState(
            name = preferencesRepository.displayName.value,
            bio = preferencesRepository.learnerBio.value,
            dark = preferencesRepository.darkThemeEnabled.value,
            completedIds = progressRepository.completedLessonIds.value,
            quizzes = progressRepository.quizzesCompleted.value,
            bestScore = progressRepository.bestQuizScore.value,
            bestTotal = progressRepository.bestQuizTotal.value,
            savedCount = bookmarkRepository.savedCraftIds.value.size,
            editOpen = false,
            aboutOpen = false
        )
    )

    fun onDarkThemeToggle(enabled: Boolean) {
        preferencesRepository.setDarkTheme(enabled)
    }

    fun onOpenEditProfile() {
        showEditDialog.value = true
    }

    fun onDismissEditProfile() {
        showEditDialog.value = false
    }

    fun onSaveProfile(name: String, bio: String) {
        preferencesRepository.updateProfile(name, bio)
        showEditDialog.value = false
    }

    fun onOpenAbout() {
        showAboutDialog.value = true
    }

    fun onDismissAbout() {
        showAboutDialog.value = false
    }

    private data class QuizAndLessonsSnapshot(
        val completedIds: Set<String>,
        val quizzes: Int,
        val bestScore: Int,
        val bestTotal: Int
    )
}
