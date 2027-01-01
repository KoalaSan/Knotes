/* SPDX-License-Identifier: Apache-2.0 */
package es.koalasan.suite.update

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.URL

class SuiteUpdatesTest {
    @Test
    fun onlyHttpsGithubHostsAreAccepted() {
        listOf(
            "https://api.github.com/repos/KoalaSan/Knotes/releases/latest",
            "https://github.com/KoalaSan/Knotes/releases/download/v0.1.4/update.json",
            "https://release-assets.githubusercontent.com/object",
            "https://objects.githubusercontent.com/object",
        ).forEach { assertTrue(SuiteUpdates.validUrl(URL(it))) }
        listOf(
            "http://github.com/",
            "https://github.com.evil.example/",
            "https://evil.example/?github.com",
            "https://user@github.com/",
            "https://github.com:444/",
        ).forEach { assertFalse(SuiteUpdates.validUrl(URL(it))) }
    }

    @Test
    fun packageVersionAndExactSignerSetAreRequired() {
        val signer = setOf("release-cert")
        fun valid(pkg: String = "es.koalasan.knotes", version: Long = 21, signers: Set<String> = signer, expected: Long = 21) =
            SuiteUpdates.matchesIdentity("es.koalasan.knotes", 20, signer, pkg, version, signers, expected)

        assertTrue(valid())
        assertFalse(valid(pkg = "com.opennotes.play"))
        assertFalse(valid(pkg = "com.opennotes"))
        assertFalse(valid(pkg = "es.koalasan.knotes.debug"))
        assertFalse(valid(version = 20, expected = 20))
        assertFalse(valid(version = 19, expected = 19))
        assertFalse(valid(version = 22))
        assertFalse(valid(signers = emptySet()))
        assertFalse(valid(signers = setOf("debug-cert")))
        assertFalse(valid(signers = signer + "another-cert"))
        assertFalse(SuiteUpdates.matchesIdentity("es.koalasan.knotes", 20, emptySet(), "es.koalasan.knotes", 21, emptySet(), 21))
    }
}
