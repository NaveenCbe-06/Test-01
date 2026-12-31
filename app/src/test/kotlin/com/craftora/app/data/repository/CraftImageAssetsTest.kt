package com.craftora.app.data.repository

import java.io.File
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Verifies local craft/lesson assets use lean WebP format and every craft & lesson carries attribution.
 */
class CraftImageAssetsTest {

    @Test
    fun localDrawableAssets_areVerifiedWebpWithNoDuplicateJpgs() {
        val dir = listOf(
            File("src/main/res/drawable-nodpi"),
            File("app/src/main/res/drawable-nodpi")
        ).firstOrNull { it.isDirectory }
            ?: error("Could not locate drawable-nodpi directory")

        val files = dir.listFiles().orEmpty()
        assertTrue("Expected at least 10 bundled WebP craft photos", files.count { it.extension == "webp" } >= 10)
        assertTrue("Found unoptimized jpg files in drawable-nodpi", files.none { it.extension == "jpg" || it.extension == "jpeg" })

        CraftCatalog.allCrafts.forEach { craft ->
            assertTrue("Missing photoCredit for ${craft.id}", craft.photoCredit.isNotBlank())
            assertTrue("Missing contentDescription for ${craft.id}", craft.imageContentDescription.isNotBlank())
        }

        LearnCatalog.lessons.forEach { lesson ->
            assertTrue("Missing photoCredit for ${lesson.id}", lesson.photoCredit.isNotBlank())
            assertTrue("Missing contentDescription for ${lesson.id}", lesson.imageContentDescription.isNotBlank())
        }
    }
}
