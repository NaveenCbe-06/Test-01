package com.craftora.app.data.local

import java.io.File
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Pure JVM offline-readiness check verifying zero INTERNET requirement,
 * valid bundled WebP binary headers, and readable offline map assets.
 */
class CraftoraOfflineIntegrityTest {

    private fun locate(relativeFromApp: String): File =
        listOf(File(relativeFromApp), File("app/$relativeFromApp"))
            .firstOrNull { it.exists() }
            ?: error("Could not locate $relativeFromApp")

    @Test
    fun manifest_requiresNoInternetPermission() {
        val manifest = locate("src/main/AndroidManifest.xml").readText(Charsets.UTF_8)
        assertFalse(manifest.contains("android.permission.INTERNET"))
    }

    @Test
    fun allBundledWebpImages_haveValidRiffWebpHeaders() {
        val drawableDir = locate("src/main/res/drawable-nodpi")
        val webpFiles = drawableDir.listFiles().orEmpty().filter { it.extension == "webp" }
        assertTrue("Expected at least 10 local WebP images", webpFiles.size >= 10)

        webpFiles.forEach { file ->
            val bytes = file.readBytes()
            assertTrue("${file.name} unexpectedly tiny", bytes.size > 10_000)
            val riff = String(bytes, 0, 4, Charsets.US_ASCII)
            val webp = String(bytes, 8, 4, Charsets.US_ASCII)
            assertTrue("${file.name} invalid RIFF header: $riff", riff == "RIFF")
            assertTrue("${file.name} invalid WEBP header: $webp", webp == "WEBP")
        }
    }

    @Test
    fun indiaMapAsset_isBundledLocallyForOfflineUse() {
        val asset = locate("src/main/assets/india_map_states.json")
        assertTrue("india_map_states.json missing or empty", asset.length() > 30_000)
    }
}
