package com.craftora.app.data.repository

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Automated integrity check verifying sequential making-process steps, techniques,
 * collective artisan stories, and absence of placeholder/fabricated strings.
 */
class CraftContentIntegrityTest {

    private val forbiddenPlaceholders = listOf("TODO", "Lorem", "John Doe", "Jane Doe", "placeholder")

    @Test
    fun craftCatalog_hasAccurateSequentialStepsAndVerifiedMetadata() {
        CraftCatalog.allCrafts.forEach { craft ->
            assertTrue("Missing technique for ${craft.id}", craft.technique.isNotBlank())
            assertTrue(
                "Missing artisan tradition story for ${craft.id}",
                craft.artisanTraditionStory.isNotBlank()
            )
            assertTrue("Expected >= 4 making steps for ${craft.id}", craft.howItsMade.size >= 4)
            assertEquals(
                "Non-sequential making step numbers for ${craft.id}",
                (1..craft.howItsMade.size).toList(),
                craft.howItsMade.map { it.stepNumber }
            )

            val combinedText = listOf(
                craft.craftInformation,
                craft.history,
                craft.culturalSignificance,
                craft.technique,
                craft.artisanTraditionStory
            ).joinToString(" ")
            forbiddenPlaceholders.forEach { bad ->
                assertFalse(
                    "Found forbidden placeholder '$bad' in ${craft.id}",
                    combinedText.contains(bad, ignoreCase = true)
                )
            }
        }
    }

    @Test
    fun learnStories_andTamilNaduMakingSteps_areCompleteAndClean() {
        assertTrue(LearnCatalog.stories.size >= 5)
        LearnCatalog.stories.forEach { story ->
            assertTrue(story.community.isNotBlank())
            assertTrue(story.storyBody.isNotBlank())
            forbiddenPlaceholders.forEach { bad ->
                assertFalse(story.storyBody.contains(bad, ignoreCase = true))
            }
        }

        assertEquals(5, TamilNaduFeaturedCatalog.featuredItems.size)
        TamilNaduFeaturedCatalog.featuredItems.forEach { item ->
            assertTrue("Missing makingSteps for ${item.district}", item.makingSteps.isNotEmpty())
        }
    }
}
