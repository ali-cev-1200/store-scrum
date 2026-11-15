package com.ali1200.store.model.repository.cart

import com.ali1200.store.fakes.FakeSharedPreferences
import com.ali1200.store.model.data.CheckOut
import com.ali1200.store.model.data.SubmitOrder
import com.ali1200.store.model.net.ApiService
import com.ali1200.store.util.NO_PAYMENT
import com.ali1200.store.util.PAYMENT_SUCCESS
import com.google.gson.JsonObject
import io.mockk.coEvery
import io.mockk.mockk
import io.mockk.slot
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class CheckoutTest {

    private lateinit var apiService: ApiService
    private lateinit var repository: CartRepositoryImpl

    @Before
    fun setUp() {
        apiService = mockk()
        repository = CartRepositoryImpl(apiService, FakeSharedPreferences())
    }

    @Test
    fun submitOrder_savesOrderIdForLaterCheckout() = runBlocking {
        coEvery { apiService.submitOrder(any()) } returns SubmitOrder(true, 77, "https://pay.link")

        val result = repository.submitOrder("Tehran", "1234567890")

        assertEquals("https://pay.link", result.paymentLink)
        assertEquals("77", repository.getOrderId())
    }

    @Test
    fun submitOrder_sendsAddressAndPostalCode() = runBlocking {
        val body = slot<JsonObject>()
        coEvery { apiService.submitOrder(capture(body)) } returns SubmitOrder(true, 1, "")

        repository.submitOrder("Tehran", "1234567890")

        assertEquals("Tehran", body.captured.get("address").asString)
        assertEquals("1234567890", body.captured.get("postalCode").asString)
    }

    @Test
    fun checkOut_sendsSavedOrderId() = runBlocking {
        val body = slot<JsonObject>()
        coEvery { apiService.checkOut(capture(body)) } returns CheckOut(null, true)

        repository.checkOut("77")

        assertEquals("77", body.captured.get("orderId").asString)
    }

    @Test
    fun purchaseStatus_defaultsToNoPayment() {
        assertEquals(NO_PAYMENT, repository.getPurchaseStatus())
    }

    @Test
    fun purchaseStatus_isSaved() {
        repository.setPurchaseStatus(PAYMENT_SUCCESS)

        assertEquals(PAYMENT_SUCCESS, repository.getPurchaseStatus())
    }
}
