package com.craftora.app.data.repository

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AllIndiaCraftRecordsTest {

    @Test
    fun records_coverAll28OfficialStatesWithVerifiedFields() {
        val records = AllIndiaCraftRecords.allRecords
        assertEquals(28, records.size)
        assertEquals(28, records.map { it.id }.toSet().size)

        val expectedStates = IndiaStateCatalog.allStates.map { it.name }.toSet()
        val actualStates = records.map { it.state }.toSet()
        assertEquals(expectedStates, actualStates)

        records.forEach { craft ->
            assertTrue("Missing name for ${craft.state}", craft.name.isNotBlank())
            assertTrue("Missing region for ${craft.state}", craft.region.isNotBlank())
            assertTrue("Missing category for ${craft.state}", craft.category.isNotBlank())
            assertTrue("Missing summary for ${craft.state}", craft.summary.isNotBlank())
            assertTrue("Missing materials for ${craft.state}", craft.materials.isNotBlank())
            assertTrue("Missing technique for ${craft.state}", craft.technique.isNotBlank())
            assertTrue("Missing imageSource for ${craft.state}", craft.imageSource.isNotBlank())
            assertTrue(
                "Invalid imageSourceUrl for ${craft.state}: ${craft.imageSourceUrl}",
                craft.imageSourceUrl.startsWith("https://commons.wikimedia.org/") ||
                    craft.imageSourceUrl.startsWith("https://en.wikipedia.org/")
            )
        }
    }
}
