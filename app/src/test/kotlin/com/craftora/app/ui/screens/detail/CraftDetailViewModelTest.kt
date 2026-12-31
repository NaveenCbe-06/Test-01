package com.craftora.app.ui.screens.detail

import com.craftora.app.data.repository.BookmarkRepository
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
class CraftDetailViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @Before fun setUp() = Dispatchers.setMain(dispatcher)
    @After fun tearDown() = Dispatchers.resetMain()

    @Test
    fun toggleBookmark_syncsCraftDetailStateWithRepository() = runTest {
        val repo = object : BookmarkRepository {
            private val ids = MutableStateFlow<Set<String>>(emptySet())
            override val savedCraftIds: StateFlow<Set<String>> = ids.asStateFlow()
            override fun toggleBookmark(craftId: String) {
                ids.update { if (it.contains(craftId)) it - craftId else it + craftId }
            }
            override fun removeBookmark(craftId: String) { ids.update { it - craftId } }
            override fun isBookmarked(craftId: String): Boolean = ids.value.contains(craftId)
        }

        val vm = CraftDetailViewModel("thanjavur-doll", repo)
        val states = mutableListOf<CraftDetailUiState>()
        val job = launch { vm.uiState.collect { states.add(it) } }
        advanceUntilIdle()

        assertEquals("Thanjavur Doll", states.last().craft?.name)
        assertFalse(states.last().isBookmarked)

        vm.onToggleBookmark()
        advanceUntilIdle()
        assertTrue(states.last().isBookmarked)
        assertTrue(repo.isBookmarked("thanjavur-doll"))
        job.cancel()
    }
}
