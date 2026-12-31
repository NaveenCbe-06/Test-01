package com.craftora.app.ui.screens.saved

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.craftora.app.data.model.CraftDetail
import com.craftora.app.data.repository.BookmarkRepository
import com.craftora.app.data.repository.CraftCatalog
import com.craftora.app.data.repository.InMemoryBookmarkRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class SavedUiState(
    val savedCrafts: List<CraftDetail> = emptyList(),
    val recommendedCrafts: List<CraftDetail> = emptyList()
)

class SavedViewModel(
    private val bookmarkRepository: BookmarkRepository = InMemoryBookmarkRepository,
    private val catalog: List<CraftDetail> = CraftCatalog.allCrafts
) : ViewModel() {

    val uiState: StateFlow<SavedUiState> = bookmarkRepository.savedCraftIds
        .map { savedIds ->
            // Strictly disjoint: recommendations never appear inside savedCrafts
            SavedUiState(
                savedCrafts = catalog.filter { savedIds.contains(it.id) },
                recommendedCrafts = catalog.filterNot { savedIds.contains(it.id) }
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = SavedUiState(
                savedCrafts = catalog.filter { bookmarkRepository.savedCraftIds.value.contains(it.id) },
                recommendedCrafts = catalog.filterNot { bookmarkRepository.savedCraftIds.value.contains(it.id) }
            )
        )

    fun onToggleBookmark(craftId: String) {
        bookmarkRepository.toggleBookmark(craftId)
    }

    fun onRemoveBookmark(craftId: String) {
        bookmarkRepository.removeBookmark(craftId)
    }
}
