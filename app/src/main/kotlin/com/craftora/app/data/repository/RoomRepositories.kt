package com.craftora.app.data.repository

import com.craftora.app.data.local.CraftDao
import com.craftora.app.data.local.CraftEntity
import com.craftora.app.data.local.LessonProgressDao
import com.craftora.app.data.local.LessonProgressEntity
import com.craftora.app.data.local.QuizResultDao
import com.craftora.app.data.local.QuizResultEntity
import com.craftora.app.data.local.SavedCraftDao
import com.craftora.app.data.local.SavedCraftEntity
import com.craftora.app.data.local.UserPreferenceDao
import com.craftora.app.data.local.UserPreferenceEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * Room-backed access to the local crafts table.
 */
class RoomCraftCatalogRepository(
    private val craftDao: CraftDao
) {
    val allCrafts: Flow<List<CraftEntity>> = craftDao.observeAllCrafts()

    fun craftsByState(stateName: String): Flow<List<CraftEntity>> =
        craftDao.observeCraftsByState(stateName)

    fun searchCrafts(query: String): Flow<List<CraftEntity>> =
        craftDao.searchCrafts(query)

    suspend fun seedIfEmpty(seedCrafts: List<CraftEntity>) {
        if (craftDao.count() < seedCrafts.size) {
            craftDao.upsertAll(seedCrafts)
        }
    }
}

/**
 * Room-backed BookmarkRepository persisting saved crafts across app restarts.
 */
class RoomBookmarkRepository(
    private val savedCraftDao: SavedCraftDao,
    private val scope: CoroutineScope
) : BookmarkRepository {

    override val savedCraftIds: StateFlow<Set<String>> =
        savedCraftDao.observeSavedCraftIds()
            .map { it.toSet() }
            .stateIn(
                scope = scope,
                started = SharingStarted.Eagerly,
                initialValue = emptySet()
            )

    override fun toggleBookmark(craftId: String) {
        scope.launch(Dispatchers.IO) {
            if (savedCraftDao.isSaved(craftId)) {
                savedCraftDao.deleteById(craftId)
            } else {
                savedCraftDao.upsert(
                    SavedCraftEntity(
                        craftId = craftId,
                        savedAtEpochMs = System.currentTimeMillis()
                    )
                )
            }
        }
    }

    override fun removeBookmark(craftId: String) {
        scope.launch(Dispatchers.IO) {
            savedCraftDao.deleteById(craftId)
        }
    }

    override fun isBookmarked(craftId: String): Boolean = savedCraftIds.value.contains(craftId)
}

/**
 * Room-backed LearningProgressRepository persisting completed lessons and quiz results.
 */
class RoomLearningProgressRepository(
    private val lessonProgressDao: LessonProgressDao,
    private val quizResultDao: QuizResultDao,
    private val scope: CoroutineScope
) : LearningProgressRepository {

    override val completedLessonIds: StateFlow<Set<String>> =
        lessonProgressDao.observeCompletedLessonIds()
            .map { it.toSet() }
            .stateIn(
                scope = scope,
                started = SharingStarted.Eagerly,
                initialValue = emptySet()
            )

    override val quizzesCompleted: StateFlow<Int> =
        quizResultDao.observeAttemptCount()
            .stateIn(
                scope = scope,
                started = SharingStarted.Eagerly,
                initialValue = 0
            )

    override val bestQuizScore: StateFlow<Int> =
        quizResultDao.observeBestResult()
            .map { it?.score ?: 0 }
            .stateIn(
                scope = scope,
                started = SharingStarted.Eagerly,
                initialValue = 0
            )

    override val bestQuizTotal: StateFlow<Int> =
        quizResultDao.observeBestResult()
            .map { it?.totalQuestions ?: 0 }
            .stateIn(
                scope = scope,
                started = SharingStarted.Eagerly,
                initialValue = 0
            )

    override fun toggleLessonCompleted(lessonId: String) {
        scope.launch(Dispatchers.IO) {
            val currentlyCompleted = lessonProgressDao.isCompleted(lessonId) == true
            lessonProgressDao.upsert(
                LessonProgressEntity(
                    lessonId = lessonId,
                    isCompleted = !currentlyCompleted,
                    updatedAtEpochMs = System.currentTimeMillis()
                )
            )
        }
    }

    override fun recordQuizCompleted(score: Int, total: Int) {
        scope.launch(Dispatchers.IO) {
            quizResultDao.insert(
                QuizResultEntity(
                    score = score,
                    totalQuestions = total,
                    takenAtEpochMs = System.currentTimeMillis()
                )
            )
        }
    }
}

/**
 * Room-backed UserPreferencesRepository persisting theme choice and learner profile.
 */
class RoomUserPreferencesRepository(
    private val userPreferenceDao: UserPreferenceDao,
    private val scope: CoroutineScope
) : UserPreferencesRepository {

    private val defaultPrefs = UserPreferenceEntity()

    override val darkThemeEnabled: StateFlow<Boolean> =
        userPreferenceDao.observePreferences()
            .map { it?.darkThemeEnabled ?: defaultPrefs.darkThemeEnabled }
            .stateIn(
                scope = scope,
                started = SharingStarted.Eagerly,
                initialValue = defaultPrefs.darkThemeEnabled
            )

    override val displayName: StateFlow<String> =
        userPreferenceDao.observePreferences()
            .map { it?.displayName ?: defaultPrefs.displayName }
            .stateIn(
                scope = scope,
                started = SharingStarted.Eagerly,
                initialValue = defaultPrefs.displayName
            )

    override val learnerBio: StateFlow<String> =
        userPreferenceDao.observePreferences()
            .map { it?.learnerBio ?: defaultPrefs.learnerBio }
            .stateIn(
                scope = scope,
                started = SharingStarted.Eagerly,
                initialValue = defaultPrefs.learnerBio
            )

    suspend fun ensureDefaultRow() {
        if (userPreferenceDao.getPreferencesOnce() == null) {
            userPreferenceDao.upsert(defaultPrefs)
        }
    }

    override fun setDarkTheme(enabled: Boolean) {
        scope.launch(Dispatchers.IO) {
            val current = userPreferenceDao.getPreferencesOnce() ?: defaultPrefs
            userPreferenceDao.upsert(current.copy(darkThemeEnabled = enabled))
        }
    }

    override fun updateProfile(name: String, bio: String) {
        val cleanName = name.trim()
        val cleanBio = bio.trim()
        scope.launch(Dispatchers.IO) {
            val current = userPreferenceDao.getPreferencesOnce() ?: defaultPrefs
            userPreferenceDao.upsert(
                current.copy(
                    displayName = cleanName.ifEmpty { current.displayName },
                    learnerBio = cleanBio.ifEmpty { current.learnerBio }
                )
            )
        }
    }
}
