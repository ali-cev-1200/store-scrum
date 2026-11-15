package com.ali1200.store.e2e

import android.app.Activity
import android.app.Instrumentation
import android.content.Intent
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.Intents.intended
import androidx.test.espresso.intent.Intents.intending
import androidx.test.espresso.intent.matcher.IntentMatchers.hasAction
import androidx.test.espresso.intent.matcher.IntentMatchers.hasData
import org.hamcrest.Matchers.allOf
import org.junit.After
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/** Sprint 8: user enters an address, submits the order and is sent to the payment page. */
class CheckoutE2ETest : BaseE2ETest() {

    @Before
    fun stubBrowser() {
        Intents.init()
        intending(hasAction(Intent.ACTION_VIEW))
            .respondWith(Instrumentation.ActivityResult(Activity.RESULT_OK, null))
    }

    @After
    fun releaseIntents() {
        Intents.release()
    }

    @Test
    fun purchase_submitsOrder_andOpensPaymentLink() {
        FakeBackend.cartQuantity = 1
        launchApp(loggedIn = true)

        waitForText("Duni Bazaar")
        composeRule.onNodeWithContentDescription("Cart").performClick()
        waitForText("Leather Backpack")
        composeRule.onNodeWithText("Let's Purchase !").performClick()

        waitForText("Add Location Data")
        field("your address...").performTextInput("Tehran, Azadi St")
        field("your postal code...").performTextInput("1234567890")
        composeRule.onNodeWithText("Ok").performClick()

        waitForRequest("/submitOrder")
        assertTrue(FakeBackend.lastBody("/submitOrder").contains("Tehran, Azadi St"))
        composeRule.waitForIdle()
        intended(allOf(hasAction(Intent.ACTION_VIEW), hasData(FakeBackend.PAYMENT_LINK)))
    }
}
