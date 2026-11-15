package com.ali1200.store.e2e

import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.performClick
import org.junit.Test

/** Sprint 6: user opens the cart, sees items and total, and increases a quantity. */
class CartE2ETest : BaseE2ETest() {

    @Test
    fun cart_showsTotal_andIncreasesQuantity() {
        FakeBackend.cartQuantity = 2
        launchApp(loggedIn = true)

        waitForText("Duni Bazaar")
        composeRule.onNodeWithContentDescription("Cart").performClick()

        waitForText("My Cart")
        waitForText("Leather Backpack")
        waitForText("total : 500,000 Tomans")
        composeRule.onNodeWithContentDescription("Increase").performClick()

        waitForRequest("/addToCart")
    }
}
