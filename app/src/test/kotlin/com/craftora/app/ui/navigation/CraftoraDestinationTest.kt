package com.craftora.app.ui.navigation

import org.junit.Assert.assertEquals
import org.junit.Test

class CraftoraDestinationTest {

    @Test
    fun destinations_containsExactlyFiveExpectedItems() {
        val destinations = CraftoraDestination.entries
        assertEquals(5, destinations.size)
        assertEquals(
            listOf("home", "map", "learn", "saved", "profile"),
            destinations.map { it.route }
        )
        assertEquals(
            listOf("Home", "Map", "Learn", "Saved", "Profile"),
            destinations.map { it.label }
        )
    }
}
