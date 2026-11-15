package com.ali1200.store.ui.features.product

import com.ali1200.store.fakes.MainDispatcherRule
import com.ali1200.store.fakes.fakeProduct
import com.ali1200.store.model.data.Comment
import com.ali1200.store.model.repository.cart.CartRepository
import com.ali1200.store.model.repository.comment.CommentRepository
import com.ali1200.store.model.repository.product.ProductRepository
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
class ProductViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private lateinit var productRepository: ProductRepository
    private lateinit var commentRepository: CommentRepository
    private lateinit var cartRepository: CartRepository
    private lateinit var viewModel: ProductViewModel

    @Before
    fun setUp() {
        productRepository = mockk()
        commentRepository = mockk()
        cartRepository = mockk()
        viewModel = ProductViewModel(productRepository, commentRepository, cartRepository)
    }

    @Test
    fun loadData_online_loadsProductCommentsAndBadge() = runTest {
        val product = fakeProduct("1")
        val comments = listOf(Comment("c1", "Nice", "user@mail.com"))
        coEvery { productRepository.getProductById("1") } returns product
        coEvery { commentRepository.getAllComments("1") } returns comments
        coEvery { cartRepository.getCartSize() } returns 2

        viewModel.loadData("1", isInternetConnected = true)
        advanceUntilIdle()

        assertEquals(product, viewModel.thisProduct.value)
        assertEquals(comments, viewModel.comments.value)
        assertEquals(2, viewModel.badgeNumber.value)
    }

    @Test
    fun loadData_offline_doesNotCallServer() = runTest {
        coEvery { productRepository.getProductById("1") } returns fakeProduct("1")

        viewModel.loadData("1", isInternetConnected = false)
        advanceUntilIdle()

        coVerify(exactly = 0) { commentRepository.getAllComments(any()) }
        coVerify(exactly = 0) { cartRepository.getCartSize() }
    }

    @Test
    fun addProductToCart_success_reportsAdded() = runTest {
        coEvery { cartRepository.addToCart("1") } returns true

        var message = ""
        viewModel.addProductToCart("1") { message = it }
        advanceUntilIdle()

        assertEquals("Product Added to Cart", message)
        assertFalse(viewModel.isAddingProduct.value)
    }

    @Test
    fun addProductToCart_failure_reportsNotAdded() = runTest {
        coEvery { cartRepository.addToCart("1") } returns false

        var message = ""
        viewModel.addProductToCart("1") { message = it }
        advanceUntilIdle()

        assertEquals("Product not Added", message)
    }
}
