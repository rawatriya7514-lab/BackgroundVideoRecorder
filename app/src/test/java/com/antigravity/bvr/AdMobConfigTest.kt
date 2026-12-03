package com.antigravity.bvr

import com.antigravity.bvr.ads.AdManager
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class AdMobConfigTest {
    private fun locateRepoRoot(): File {
        var cur = File(System.getProperty("user.dir") ?: ".")
        repeat(4) {
            if (File(cur, "app-ads.txt").exists()) return cur
            cur = cur.parentFile ?: cur
        }
        return File(".")
    }

    @Test
    fun appAdsTxtContainsPublisherId() {
        val file = File(locateRepoRoot(), "app-ads.txt")
        assertTrue("app-ads.txt missing", file.exists())
        assertTrue(file.readText().contains("google.com, pub-7925407604309207, DIRECT, f08c47fec0942fa0"))
    }

    @Test
    fun admobXmlDeclaresAllIds() {
        val xml = File(locateRepoRoot(), "app/src/main/res/values/admob.xml").readText()
        assertTrue(xml.contains("admob_app_id"))
        assertTrue(xml.contains("admob_banner_ad_unit_id"))
        assertTrue(xml.contains("admob_interstitial_ad_unit_id"))
        assertTrue(xml.contains("admob_rewarded_ad_unit_id"))
        assertTrue(xml.contains("ca-app-pub-"))
    }

    @Test
    fun manifestDeclaresAdMobMetadata() {
        val manifest = File(locateRepoRoot(), "app/src/main/AndroidManifest.xml").readText()
        assertTrue(manifest.contains("com.google.android.gms.ads.APPLICATION_ID"))
        assertTrue(manifest.contains("com.google.android.gms.permission.AD_ID"))
    }

    @Test
    fun interstitialCooldownIsSafe() {
        assertTrue(AdManager.INTERSTITIAL_COOLDOWN_MS >= 60_000L)
    }
}
