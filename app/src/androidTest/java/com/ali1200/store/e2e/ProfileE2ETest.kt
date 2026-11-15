package com.ali1200.store.e2e

import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertNull
import org.junit.Test

/** Sprint 7: user opens the profile, sees the account email and signs out. */
class ProfileE2ETest : BaseE2ETest() {

    @Test
    fun profile_showsEmail_andSignsOut() {
        launchApp(loggedIn = true)

        waitForText("Duni Bazaar")
        composeRule.onNodeWithContentDescription("Profile").performClick()

        waitForText("My Profile")
        waitForText(EMAIL)
        composeRule.onNodeWithText("Sign Out").performClick()

        waitForText("Sign Up")
        assertNull(prefs.getString("token", null))
    }
}
