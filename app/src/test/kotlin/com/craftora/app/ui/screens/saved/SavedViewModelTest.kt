package com.craftora.app.ui.screens.saved

import com.craftora.app.data.repository.BookmarkRepository
import com.craftora.app.data.repository.CraftCatalog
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
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class SavedViewModelTest {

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
    fun recommendations_areNeverShownAsSavedItems() = runTest {
        val repo = FakeBookmarkRepository()
        val viewModel = SavedViewModel(repo, CraftCatalog.allCrafts)

        val states = mutableListOf<SavedUiState>()
        val job = launch { viewModel.uiState.collect { states.add(it) } }
        advanceUntilIdle()

        // Initially empty saved; all crafts strictly in recommendations
        val initial = states.last()
        assertTrue(initial.savedCrafts.isEmpty())
        assertEquals(CraftCatalog.allCrafts.size, initial.recommendedCrafts.size)

        // Bookmark Thanjavur Doll -> moves to saved and leaves recommendations
        viewModel.onToggleBookmark("thanjavur-doll")
        advanceUntilIdle()

        val afterSave = states.last()
        assertEquals(listOf("thanjavur-doll"), afterSave.savedCrafts.map { it.id })
        assertTrue(afterSave.recommendedCrafts.none { it.id == "thanjavur-doll" })
        assertEquals(CraftCatalog.allCrafts.size - 1, afterSave.recommendedCrafts.size)

        // Remove bookmark -> returns to empty saved state
        viewModel.onRemoveBookmark("thanjavur-doll")
        advanceUntilIdle()

        val afterRemove = states.last()
        assertTrue(afterRemove.savedCrafts.isEmpty())
        assertEquals(CraftCatalog.allCrafts.size, afterRemove.recommendedCrafts.size)
        job.cancel()
    }
}

private class FakeBookmarkRepository : BookmarkRepository {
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
