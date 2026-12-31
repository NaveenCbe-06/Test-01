package com.craftora.app.ui.screens.detail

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

data class CraftDetailUiState(
    val craft: CraftDetail? = null,
    val relatedCrafts: List<CraftDetail> = emptyList(),
    val isBookmarked: Boolean = false
)

class CraftDetailViewModel(
    private val craftId: String,
    private val bookmarkRepository: BookmarkRepository = InMemoryBookmarkRepository
) : ViewModel() {

    private val craft: CraftDetail? = CraftCatalog.findById(craftId)
    private val related: List<CraftDetail> = craft?.let { CraftCatalog.relatedFor(it) } ?: emptyList()

    val uiState: StateFlow<CraftDetailUiState> = bookmarkRepository.savedCraftIds
        .map { savedIds ->
            CraftDetailUiState(
                craft = craft,
                relatedCrafts = related,
                isBookmarked = craft != null && savedIds.contains(craft.id)
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = CraftDetailUiState(
                craft = craft,
                relatedCrafts = related,
                isBookmarked = craft != null && bookmarkRepository.isBookmarked(craft.id)
            )
        )

    fun onToggleBookmark() {
        craft?.let { bookmarkRepository.toggleBookmark(it.id) }
    }
}
