package com.craftora.app.data

import android.content.Context
import com.craftora.app.data.local.CraftoraDatabase
import com.craftora.app.data.repository.AllIndiaCraftRecords
import com.craftora.app.data.repository.BookmarkRepository
import com.craftora.app.data.repository.CraftoraRepository
import com.craftora.app.data.repository.DefaultCraftoraRepository
import com.craftora.app.data.repository.LearningProgressRepository
import com.craftora.app.data.repository.RoomBookmarkRepository
import com.craftora.app.data.repository.RoomCraftCatalogRepository
import com.craftora.app.data.repository.RoomLearningProgressRepository
import com.craftora.app.data.repository.RoomUserPreferencesRepository
import com.craftora.app.data.repository.UserPreferencesRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/**
 * Dependency container owning the Room database and repository instances for Craftora.
 */
class CraftoraAppContainer(context: Context) {

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    val database: CraftoraDatabase = CraftoraDatabase.getInstance(context)

    val homeRepository: CraftoraRepository = DefaultCraftoraRepository()

    val craftCatalogRepository = RoomCraftCatalogRepository(database.craftDao())

    val bookmarkRepository: BookmarkRepository =
        RoomBookmarkRepository(database.savedCraftDao(), appScope)

    val learningProgressRepository: LearningProgressRepository =
        RoomLearningProgressRepository(
            lessonProgressDao = database.lessonProgressDao(),
            quizResultDao = database.quizResultDao(),
            scope = appScope
        )

    private val roomUserPreferencesRepository =
        RoomUserPreferencesRepository(database.userPreferenceDao(), appScope)

    val userPreferencesRepository: UserPreferencesRepository = roomUserPreferencesRepository

    init {
        appScope.launch {
            craftCatalogRepository.seedIfEmpty(AllIndiaCraftRecords.allRecords)
            roomUserPreferencesRepository.ensureDefaultRow()
        }
    }
}
