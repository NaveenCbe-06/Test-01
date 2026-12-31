package com.craftora.app.ui.screens.map

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.craftora.app.data.local.CraftEntity
import com.craftora.app.data.model.IndiaMapData
import com.craftora.app.data.model.StateCraftSummary
import com.craftora.app.data.repository.AllIndiaCraftRecords
import com.craftora.app.data.repository.IndiaStateCatalog
import com.craftora.app.data.repository.RoomCraftCatalogRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MapUiState(
    val mapData: IndiaMapData? = null,
    val mapError: String? = null,
    val selectedState: StateCraftSummary = IndiaStateCatalog.findByName("Tamil Nadu")
        ?: IndiaStateCatalog.allStates.first(),
    val selectedCraftRecord: CraftEntity? = AllIndiaCraftRecords.findByState("Tamil Nadu"),
    val searchQuery: String = "",
    val searchMatches: List<CraftEntity> = emptyList(),
    val showDetailDialog: Boolean = false
)

class MapViewModel(
    private val craftCatalogRepository: RoomCraftCatalogRepository? = null
) : ViewModel() {

    private var cachedRecords: List<CraftEntity> = AllIndiaCraftRecords.allRecords

    private val _uiState = MutableStateFlow(MapUiState())
    val uiState: StateFlow<MapUiState> = _uiState.asStateFlow()

    init {
        if (craftCatalogRepository != null) {
            viewModelScope.launch {
                craftCatalogRepository.allCrafts.collect { entities ->
                    if (entities.isNotEmpty()) {
                        cachedRecords = entities
                        _uiState.update { current ->
                            val updatedRecord = findRecordByState(current.selectedState.name)
                            val updatedMatches = if (current.searchQuery.isBlank()) {
                                emptyList()
                            } else {
                                filterRecords(current.searchQuery)
                            }
                            current.copy(
                                selectedCraftRecord = updatedRecord ?: current.selectedCraftRecord,
                                searchMatches = updatedMatches
                            )
                        }
                    }
                }
            }
        }
    }

    private fun findRecordByState(stateName: String): CraftEntity? =
        cachedRecords.firstOrNull { it.state.equals(stateName.trim(), ignoreCase = true) }

    private fun filterRecords(query: String): List<CraftEntity> {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) return emptyList()
        return cachedRecords.filter { craft ->
            craft.name.contains(trimmed, ignoreCase = true) ||
                craft.state.contains(trimmed, ignoreCase = true) ||
                craft.region.contains(trimmed, ignoreCase = true) ||
                craft.category.contains(trimmed, ignoreCase = true) ||
                craft.materials.contains(trimmed, ignoreCase = true) ||
                craft.technique.contains(trimmed, ignoreCase = true)
        }
    }

    fun setMapData(data: IndiaMapData) {
        _uiState.update { it.copy(mapData = data, mapError = null) }
    }

    fun setMapError(message: String) {
        _uiState.update { it.copy(mapError = message) }
    }

    /**
     * Connects state selection (from map tap or search) directly to verified Room craft records.
     */
    fun onStateSelected(stateName: String) {
        val state = IndiaStateCatalog.findByName(stateName) ?: return
        val record = findRecordByState(state.name)
        _uiState.update {
            it.copy(
                selectedState = state,
                selectedCraftRecord = record,
                searchQuery = "",
                searchMatches = emptyList()
            )
        }
    }

    /**
     * Searches verified craft records dynamically by craft name, state, region, or material.
     */
    fun onSearchQueryChange(query: String) {
        val matches = filterRecords(query)
        val trimmed = query.trim()
        val exactMatch = matches.firstOrNull {
            it.state.equals(trimmed, ignoreCase = true) ||
                it.name.equals(trimmed, ignoreCase = true)
        }
        val matchedSummary = exactMatch?.let { IndiaStateCatalog.findByName(it.state) }

        _uiState.update { current ->
            current.copy(
                searchQuery = query,
                searchMatches = matches,
                selectedState = matchedSummary ?: current.selectedState,
                selectedCraftRecord = exactMatch ?: current.selectedCraftRecord
            )
        }
    }

    fun onClearSearch() {
        _uiState.update {
            it.copy(
                searchQuery = "",
                searchMatches = emptyList()
            )
        }
    }

    fun onOpenStateDetails() {
        _uiState.update { it.copy(showDetailDialog = true) }
    }

    fun onDismissStateDetails() {
        _uiState.update { it.copy(showDetailDialog = false) }
    }
}
