package com.craftora.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.craftora.app.data.model.HomeCraftItem
import com.craftora.app.data.model.HomeFeed
import com.craftora.app.data.repository.CraftoraRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Error(val message: String) : HomeUiState
    data class Success(
        val feed: HomeFeed,
        val searchQuery: String,
        val filteredPopularCrafts: List<HomeCraftItem>,
        val craftOfTheDayMatchesSearch: Boolean,
        val selectedCraft: HomeCraftItem? = null,
        val showNotificationsDialog: Boolean = false
    ) : HomeUiState
}

class HomeViewModel(
    repository: CraftoraRepository
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")
    private val selectedCraft = MutableStateFlow<HomeCraftItem?>(null)
    private val showNotifications = MutableStateFlow(false)

    val uiState: StateFlow<HomeUiState> = combine(
        repository.homeFeed,
        searchQuery,
        selectedCraft,
        showNotifications
    ) { feed, query, selected, notificationsOpen ->
        val trimmed = query.trim()
        val matchesCraft: (HomeCraftItem) -> Boolean = { item ->
            trimmed.isEmpty() ||
                item.name.contains(trimmed, ignoreCase = true) ||
                item.state.contains(trimmed, ignoreCase = true) ||
                item.region.contains(trimmed, ignoreCase = true) ||
                item.category.contains(trimmed, ignoreCase = true) ||
                item.materials.contains(trimmed, ignoreCase = true)
        }

        HomeUiState.Success(
            feed = feed,
            searchQuery = query,
            filteredPopularCrafts = feed.popularCrafts.filter(matchesCraft),
            craftOfTheDayMatchesSearch = matchesCraft(feed.craftOfTheDay),
            selectedCraft = selected,
            showNotificationsDialog = notificationsOpen
        ) as HomeUiState
    }
        .catch { emit(HomeUiState.Error(it.message ?: "Unable to load Craftora")) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState.Loading
        )

    fun onSearchQueryChange(value: String) {
        searchQuery.value = value
    }

    fun onClearSearch() {
        searchQuery.value = ""
    }

    fun onSelectCraft(item: HomeCraftItem) {
        selectedCraft.value = item
    }

    fun onDismissCraftDialog() {
        selectedCraft.value = null
    }

    fun onOpenNotifications() {
        showNotifications.value = true
    }

    fun onDismissNotifications() {
        showNotifications.value = false
    }
}
