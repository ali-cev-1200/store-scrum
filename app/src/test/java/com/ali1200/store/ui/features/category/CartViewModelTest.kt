package com.ali1200.store.ui.features.category

import com.ali1200.store.fakes.MainDispatcherRule
import com.ali1200.store.fakes.fakeProduct
import com.ali1200.store.model.data.UserCartInfo
import com.ali1200.store.model.repository.cart.CartRepository
import com.ali1200.store.model.repository.user.UserRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class CartViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var cartRepository: CartRepository
    private lateinit var viewModel: CartViewModel

    @Before
    fun setUp() {
        cartRepository = mockk()
        val userRepository: UserRepository = mockk()
        viewModel = CartViewModel(cartRepository, userRepository)
    }

    @Test
    fun loadCartData_showsProductsAndTotalPrice() = runTest {
        val products = listOf(fakeProduct("1", quantity = "1"))
        coEvery { cartRepository.getUserCartInfo() } returns UserCartInfo(true, products, "", 100000)

        viewModel.loadCartData()
        advanceUntilIdle()

        assertEquals(products, viewModel.productList.value)
        assertEquals(100000, viewModel.totalPrice.value)
    }

    @Test
    fun addItem_success_reloadsCart() = runTest {
        coEvery { cartRepository.addToCart("1") } returns true
        coEvery { cartRepository.getUserCartInfo() } returns UserCartInfo(true, listOf(), "", 0)

        viewModel.addItem("1")
        advanceUntilIdle()

        coVerify { cartRepository.getUserCartInfo() }
        assertFalse(viewModel.isChangingNumber.value.second)
    }

    @Test
    fun removeItem_failure_doesNotReloadCart() = runTest {
        coEvery { cartRepository.removeFromCart("1") } returns false

        viewModel.removeItem("1")
        advanceUntilIdle()

        coVerify(exactly = 0) { cartRepository.getUserCartInfo() }
    }
}
