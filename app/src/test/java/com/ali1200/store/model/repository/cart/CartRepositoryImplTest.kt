package com.ali1200.store.model.repository.cart

import com.ali1200.store.fakes.FakeSharedPreferences
import com.ali1200.store.fakes.fakeProduct
import com.ali1200.store.model.data.CartResponse
import com.ali1200.store.model.data.UserCartInfo
import com.ali1200.store.model.net.ApiService
import com.google.gson.JsonObject
import io.mockk.coEvery
import io.mockk.mockk
import io.mockk.slot
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class CartRepositoryImplTest {

    private lateinit var apiService: ApiService
    private lateinit var repository: CartRepositoryImpl

    @Before
    fun setUp() {
        apiService = mockk()
        repository = CartRepositoryImpl(apiService, FakeSharedPreferences())
    }

    @Test
    fun getCartSize_sumsQuantities() = runBlocking {
        val products = listOf(
            fakeProduct("1", quantity = "2"),
            fakeProduct("2", quantity = "3"),
            fakeProduct("3", quantity = null)
        )
        coEvery { apiService.getUserCart() } returns UserCartInfo(true, products, "", 0)

        assertEquals(5, repository.getCartSize())
    }

    @Test
    fun getCartSize_failure_returnsZero() = runBlocking {
        coEvery { apiService.getUserCart() } returns UserCartInfo(false, listOf(), "error", 0)

        assertEquals(0, repository.getCartSize())
    }

    @Test
    fun addToCart_sendsProductId() = runBlocking {
        val body = slot<JsonObject>()
        coEvery { apiService.addProductToCart(capture(body)) } returns CartResponse("ok", true)

        assertTrue(repository.addToCart("42"))
        assertEquals("42", body.captured.get("productId").asString)
    }

    @Test
    fun removeFromCart_failure_returnsFalse() = runBlocking {
        coEvery { apiService.removeFromCart(any()) } returns CartResponse("error", false)

        assertFalse(repository.removeFromCart("42"))
    }
}
