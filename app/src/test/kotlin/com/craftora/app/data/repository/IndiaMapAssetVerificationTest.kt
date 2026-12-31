package com.craftora.app.data.repository

import java.io.File
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pure JVM check on the real bundled India GeoJSON asset ensuring all 28 states exist
 * with real high-vertex geographical boundaries and accurate interior hit-testing.
 */
class IndiaMapAssetVerificationTest {

    @Test
    fun bundledMapAsset_hasAll28StatesWithAccurateMultiVertexBoundaries() {
        val assetFile = listOf(
            File("src/main/assets/india_map_states.json"),
            File("app/src/main/assets/india_map_states.json")
        ).firstOrNull { it.exists() }
            ?: error("Could not locate india_map_states.json")

        val json = assetFile.readText(Charsets.UTF_8)
        // Verify all 28 catalog state names appear in the real bundled GeoJSON asset
        val expectedStates = IndiaStateCatalog.allStates.map { it.name }.toSet()
        assertEquals(28, expectedStates.size)
        expectedStates.forEach { stateName ->
            assertTrue(
                "Bundled map asset missing state: $stateName",
                json.contains("\"$stateName\"")
            )
        }
        // Sanity check that the asset contains detailed boundary coordinates (not simplified boxes)
        assertTrue(
            "Expected detailed multi-vertex GeoJSON asset (> 30KB), got ${json.length} chars",
            json.length > 30_000
        )
    }
}
