package com.craftora.app.ui.screens.map

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class MapViewModelTest {

    @Test
    fun defaultSelection_isTamilNaduWithVerifiedRecord() {
        val viewModel = MapViewModel()
        assertEquals("Tamil Nadu", viewModel.uiState.value.selectedState.name)
        assertNotNull(viewModel.uiState.value.selectedCraftRecord)
        assertEquals("Thanjavur Doll", viewModel.uiState.value.selectedCraftRecord?.name)
    }

    @Test
    fun search_supportsCraftStateAndMaterial() {
        val viewModel = MapViewModel()

        // Search by state prefix
        viewModel.onSearchQueryChange("Rajas")
        assertEquals("Rajasthan", viewModel.uiState.value.searchMatches.single().state)

        // Search by craft name
        viewModel.onSearchQueryChange("Dhokra")
        assertEquals("Chhattisgarh", viewModel.uiState.value.searchMatches.single().state)

        // Search by material
        viewModel.onSearchQueryChange("quartz")
        assertEquals("Blue Pottery", viewModel.uiState.value.searchMatches.single().name)

        // Selecting a match dynamically updates state and verified craft record
        viewModel.onStateSelected("Chhattisgarh")
        assertEquals("Chhattisgarh", viewModel.uiState.value.selectedState.name)
        assertEquals("Bastar Dhokra", viewModel.uiState.value.selectedCraftRecord?.name)
        assertEquals("", viewModel.uiState.value.searchQuery)
        assertTrue(viewModel.uiState.value.searchMatches.isEmpty())
    }

    @Test
    fun exactSearchMatch_updatesSelectedStateAndCraftRecordImmediately() {
        val viewModel = MapViewModel()
        viewModel.onSearchQueryChange("Odisha")
        assertEquals("Odisha", viewModel.uiState.value.selectedState.name)
        assertEquals("Pattachitra", viewModel.uiState.value.selectedCraftRecord?.name)

        viewModel.onClearSearch()
        assertEquals("", viewModel.uiState.value.searchQuery)
    }

    @Test
    fun detailsDialog_togglesCleanly() {
        val viewModel = MapViewModel()
        viewModel.onOpenStateDetails()
        assertTrue(viewModel.uiState.value.showDetailDialog)

        viewModel.onDismissStateDetails()
        assertFalse(viewModel.uiState.value.showDetailDialog)
    }
}
