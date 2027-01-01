/* SPDX-License-Identifier: Apache-2.0 */
package com.opennotes

import android.os.SystemClock
import androidx.compose.ui.test.hasScrollAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollToNode
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.opennotes.notes.presentation.MainActivity
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class KnotesUpdaterEntryTest {
    @get:Rule
    val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun manualSettingsActionShowsUpdateResult() {
        val settings = compose.activity.getString(R.string.settings_desc)
        val title = compose.activity.getString(R.string.settings_github_update_title)
        compose.waitUntil(30_000) {
            compose.onAllNodesWithContentDescription(settings).fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithContentDescription(settings).performClick()
        compose.onNode(hasScrollAction()).performScrollToNode(hasText(title))
        compose.onNodeWithText(title).performClick()

        // Real GitHub networking in the app, no injected endpoint/token or fake result.
        // Old release has no update.json; the safe result is "No updates". Network denial
        // is also a valid UI error path; neither is evidence of a completed installation.
        val expected = listOf("No updates", "Sin actualizaciones", "Update check failed", "No se pudo comprobar")
        val end = SystemClock.elapsedRealtime() + 120_000L
        while (SystemClock.elapsedRealtime() < end) {
            for (text in expected) {
                try {
                    onView(withText(text)).check(matches(isDisplayed()))
                    println("Knotes manual updater result: $text")
                    return
                } catch (_: AssertionError) {
                } catch (_: androidx.test.espresso.NoMatchingViewException) {
                }
            }
            SystemClock.sleep(500)
        }
        throw AssertionError("The updater action did not display a safe result")
    }
}
