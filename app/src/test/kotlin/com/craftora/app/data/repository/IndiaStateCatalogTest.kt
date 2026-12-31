package com.craftora.app.data.repository

import com.craftora.app.data.model.IndiaMapData
import com.craftora.app.data.model.IndiaMapRegion
import com.craftora.app.data.model.MapPoint
import com.craftora.app.data.model.MapPolygon
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class IndiaStateCatalogTest {

    @Test
    fun catalog_containsExactly28UniqueOfficialStates() {
        val states = IndiaStateCatalog.allStates
        assertEquals(28, states.size)
        assertEquals(28, states.map { it.name }.toSet().size)
        states.forEach { state ->
            assertTrue("Missing craft for ${state.name}", state.signatureCraft.isNotBlank())
            assertTrue("Missing region for ${state.name}", state.region.isNotBlank())
            assertTrue("Missing note for ${state.name}", state.heritageNote.isNotBlank())
        }
    }

    @Test
    fun search_findsStatesByNameAndCraft() {
        val byName = IndiaStateCatalog.search("Kerala")
        assertEquals(listOf("Kerala"), byName.map { it.name })

        val byCraft = IndiaStateCatalog.search("Pattachitra")
        assertEquals(listOf("Odisha"), byCraft.map { it.name })

        assertTrue(IndiaStateCatalog.search("   ").isEmpty())
    }

    @Test
    fun pointInPolygon_andHitTest_resolveCorrectState() {
        val square = listOf(
            MapPoint(0f, 0f),
            MapPoint(100f, 0f),
            MapPoint(100f, 100f),
            MapPoint(0f, 100f)
        )
        assertTrue(IndiaMapLoader.isPointInPolygon(50f, 50f, square))
        assertFalse(IndiaMapLoader.isPointInPolygon(150f, 50f, square))

        val mapData = IndiaMapData(
            viewBoxWidth = 200f,
            viewBoxHeight = 200f,
            regions = listOf(
                IndiaMapRegion(
                    name = "Tamil Nadu",
                    isState = true,
                    centroidX = 50f,
                    centroidY = 50f,
                    polygons = listOf(MapPolygon(square))
                )
            )
        )
        assertEquals("Tamil Nadu", IndiaMapLoader.findStateAtPoint(mapData, 40f, 60f))
        assertNull(IndiaMapLoader.findStateAtPoint(mapData, 150f, 150f))
        assertNotNull(IndiaStateCatalog.findByName("tamil nadu"))
    }
}
