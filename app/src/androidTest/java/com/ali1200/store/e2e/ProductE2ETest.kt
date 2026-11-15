package com.ali1200.store.e2e

import androidx.compose.ui.test.onFirst
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import org.junit.Assert.assertTrue
import org.junit.Test

/** Sprint 5: user opens a product, sees details and comments, and adds it to the cart. */
class ProductE2ETest : BaseE2ETest() {

    @Test
    fun openProduct_andAddToCart() {
        launchApp(loggedIn = true)

        waitForText("Leather Backpack")
        composeRule.onAllNodesWithText("Leather Backpack").onFirst().performClick()

        waitForText("A brown leather backpack")
        waitForText("Great quality!")
        composeRule.onNodeWithText("Add Product To Cart").performClick()

        waitForRequest("/addToCart")
        assertTrue(FakeBackend.lastBody("/addToCart").contains("\"productId\":\"1\""))
    }
}
