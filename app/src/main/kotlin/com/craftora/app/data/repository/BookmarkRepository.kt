package com.craftora.app.data.repository

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Contract for observing and toggling bookmarked crafts.
 * Will be backed by Room in the database persistence step.
 */
interface BookmarkRepository {
    val savedCraftIds: StateFlow<Set<String>>
    fun toggleBookmark(craftId: String)
    fun removeBookmark(craftId: String)
    fun isBookmarked(craftId: String): Boolean
}

/**
 * Shared in-memory bookmark store keeping Saved and Craft Details synchronized immediately.
 */
object InMemoryBookmarkRepository : BookmarkRepository {
    private val _savedCraftIds = MutableStateFlow<Set<String>>(emptySet())
    override val savedCraftIds: StateFlow<Set<String>> = _savedCraftIds.asStateFlow()

    override fun toggleBookmark(craftId: String) {
        _savedCraftIds.update { current ->
            if (current.contains(craftId)) current - craftId else current + craftId
        }
    }

    override fun removeBookmark(craftId: String) {
        _savedCraftIds.update { it - craftId }
    }

    override fun isBookmarked(craftId: String): Boolean = _savedCraftIds.value.contains(craftId)
}
