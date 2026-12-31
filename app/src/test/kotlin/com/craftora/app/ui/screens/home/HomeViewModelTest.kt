package com.craftora.app.ui.screens.home

import com.craftora.app.data.model.AppOverview
import com.craftora.app.data.model.HomeCraftItem
import com.craftora.app.data.model.HomeFeed
import com.craftora.app.data.model.LearningHighlight
import com.craftora.app.data.repository.CraftoraRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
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
class HomeViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    private val sampleOverview = AppOverview(appName = "Craftora", tagline = "Heritage")
    private val sampleFeed = HomeFeed(
        overview = sampleOverview,
        greeting = "Namaste",
        craftOfTheDay = HomeCraftItem(
            id = "thanjavur-doll",
            name = "Thanjavur Doll",
            region = "Thanjavur",
            state = "Tamil Nadu",
            category = "Terracotta & Clay",
            summary = "Balanced clay doll.",
            isCraftOfTheDay = true
        ),
        popularCrafts = listOf(
            HomeCraftItem(
                id = "kanchipuram-silk",
                name = "Kanchipuram Silk",
                region = "Kanchipuram",
                state = "Tamil Nadu",
                category = "Handloom Textile",
                summary = "Mulberry silk saree."
            ),
            HomeCraftItem(
                id = "blue-pottery",
                name = "Blue Pottery",
                region = "Jaipur",
                state = "Rajasthan",
                category = "Ceramic Art",
                summary = "Glazed quartz pottery."
            )
        ),
        continueLearning = LearningHighlight(
            moduleTitle = "Foundations",
            moduleSubtitle = "Start learning",
            actionLabel = "Open Learn"
        )
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun uiState_emitsHomeFeedAndFiltersBySearchQuery() = runTest {
        val viewModel = HomeViewModel(FakeCraftoraRepository(sampleOverview, flowOf(sampleFeed)))

        val collected = mutableListOf<HomeUiState>()
        val job = launch { viewModel.uiState.collect { collected.add(it) } }
        advanceUntilIdle()

        val initial = collected.last() as HomeUiState.Success
        assertEquals("Namaste", initial.feed.greeting)
        assertEquals(2, initial.filteredPopularCrafts.size)
        assertTrue(initial.craftOfTheDayMatchesSearch)

        viewModel.onSearchQueryChange("Rajasthan")
        advanceUntilIdle()

        val filtered = collected.last() as HomeUiState.Success
        assertEquals(1, filtered.filteredPopularCrafts.size)
        assertEquals("Blue Pottery", filtered.filteredPopularCrafts.first().name)
        assertFalse(filtered.craftOfTheDayMatchesSearch)

        viewModel.onClearSearch()
        advanceUntilIdle()

        val cleared = collected.last() as HomeUiState.Success
        assertEquals("", cleared.searchQuery)
        assertEquals(2, cleared.filteredPopularCrafts.size)
        job.cancel()
    }

    @Test
    fun uiState_togglesNotificationsAndSelectedCraftDialogs() = runTest {
        val viewModel = HomeViewModel(FakeCraftoraRepository(sampleOverview, flowOf(sampleFeed)))

        val collected = mutableListOf<HomeUiState>()
        val job = launch { viewModel.uiState.collect { collected.add(it) } }
        advanceUntilIdle()

        viewModel.onOpenNotifications()
        advanceUntilIdle()
        assertTrue((collected.last() as HomeUiState.Success).showNotificationsDialog)

        viewModel.onDismissNotifications()
        advanceUntilIdle()
        assertFalse((collected.last() as HomeUiState.Success).showNotificationsDialog)

        viewModel.onSelectCraft(sampleFeed.craftOfTheDay)
        advanceUntilIdle()
        assertEquals(sampleFeed.craftOfTheDay, (collected.last() as HomeUiState.Success).selectedCraft)

        viewModel.onDismissCraftDialog()
        advanceUntilIdle()
        assertEquals(null, (collected.last() as HomeUiState.Success).selectedCraft)
        job.cancel()
    }

    @Test
    fun uiState_emitsErrorWhenRepositoryFails() = runTest {
        val failingFlow = flow<HomeFeed> { throw IllegalStateException("Load failed") }
        val viewModel = HomeViewModel(FakeCraftoraRepository(sampleOverview, failingFlow))

        val collected = mutableListOf<HomeUiState>()
        val job = launch { viewModel.uiState.collect { collected.add(it) } }
        advanceUntilIdle()

        assertTrue(collected.last() is HomeUiState.Error)
        assertEquals("Load failed", (collected.last() as HomeUiState.Error).message)
        job.cancel()
    }
}

private class FakeCraftoraRepository(
    overviewValue: AppOverview,
    override val homeFeed: Flow<HomeFeed>
) : CraftoraRepository {
    override val overview: Flow<AppOverview> = flowOf(overviewValue)
}
