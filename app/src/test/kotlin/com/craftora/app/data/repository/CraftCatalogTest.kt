package com.craftora.app.data.repository

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class CraftCatalogTest {

    @Test
    fun allCrafts_haveCompleteVerifiedDetailSections() {
        val crafts = CraftCatalog.allCrafts
        assertTrue(crafts.isNotEmpty())
        assertEquals(crafts.size, crafts.map { it.id }.toSet().size)

        crafts.forEach { craft ->
            assertTrue("Missing credit for ${craft.id}", craft.photoCredit.isNotBlank())
            assertTrue("Missing info for ${craft.id}", craft.craftInformation.isNotBlank())
            assertTrue("Missing history for ${craft.id}", craft.history.isNotBlank())
            assertTrue("Missing cultural significance for ${craft.id}", craft.culturalSignificance.isNotBlank())
            assertTrue("Missing materials for ${craft.id}", craft.materials.isNotEmpty())
            assertTrue("Missing tools for ${craft.id}", craft.tools.isNotEmpty())
            assertTrue("Missing At a Glance for ${craft.id}", craft.atAGlance.isNotEmpty())
            assertTrue("Missing How It's Made for ${craft.id}", craft.howItsMade.isNotEmpty())

            val related = CraftCatalog.relatedFor(craft)
            assertEquals(craft.relatedCraftIds.size, related.size)
            assertFalse("Craft must not link to itself: ${craft.id}", craft.relatedCraftIds.contains(craft.id))
            assertNotNull(CraftCatalog.findById(craft.id))
        }
    }
}
