package com.craftora.app.data.repository

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TamilNaduFeaturedCatalogTest {

    @Test
    fun featuredItems_containsExactlyFiveVerifiedDistrictsAndItems() {
        val items = TamilNaduFeaturedCatalog.featuredItems
        assertEquals(5, items.size)

        val expectedPairs = listOf(
            "Kancheepuram" to "Kanchipuram Silk Sarees",
            "Thanjavur" to "Paintings and Dolls",
            "Madurai" to "Sungudi Sarees and Madurai Malli",
            "Tirunelveli" to "Pattamadai Mats",
            "Erode" to "Bhavani Jamakkalam"
        )
        assertEquals(
            expectedPairs,
            items.map { it.district to it.itemsTitle }
        )

        items.forEach { item ->
            assertTrue("Missing description for ${item.district}", item.description.isNotBlank())
            assertTrue("Missing materials for ${item.district}", item.materials.isNotBlank())
            assertTrue("Missing technique for ${item.district}", item.technique.isNotBlank())
            assertTrue("Missing imageSource for ${item.district}", item.imageSource.isNotBlank())
            assertTrue(
                "Invalid imageSourceUrl for ${item.district}",
                item.imageSourceUrl.startsWith("https://commons.wikimedia.org/") ||
                    item.imageSourceUrl.startsWith("https://en.wikipedia.org/")
            )
        }
    }
}
