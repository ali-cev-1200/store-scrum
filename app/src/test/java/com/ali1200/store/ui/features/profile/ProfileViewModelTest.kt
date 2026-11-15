package com.ali1200.store.ui.features.profile

import com.ali1200.store.fakes.FakeSharedPreferences
import com.ali1200.store.model.net.ApiService
import com.ali1200.store.model.repository.TokenInMemory
import com.ali1200.store.model.repository.user.UserRepositoryImpl
import io.mockk.mockk
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class ProfileViewModelTest {

    private lateinit var userRepository: UserRepositoryImpl
    private lateinit var viewModel: ProfileViewModel

    @Before
    fun setUp() {
        val apiService: ApiService = mockk()
        userRepository = UserRepositoryImpl(apiService, FakeSharedPreferences())
        userRepository.saveUserName("user@mail.com")
        viewModel = ProfileViewModel(userRepository)
    }

    @After
    fun tearDown() {
        TokenInMemory.refreshToken(null, null)
    }

    @Test
    fun loadUserData_withoutLocation_showsDefaultText() {
        viewModel.loadUserData()

        assertEquals("user@mail.com", viewModel.email.value)
        assertEquals("click to add", viewModel.address.value)
        assertEquals("click to add", viewModel.postalCode.value)
    }

    @Test
    fun setUserLocation_isShownAfterReload() {
        viewModel.setUserLocation("Tehran, Azadi St", "1234567890")
        viewModel.loadUserData()

        assertEquals("Tehran, Azadi St", viewModel.address.value)
        assertEquals("1234567890", viewModel.postalCode.value)
    }

    @Test
    fun signOut_clearsSession() {
        userRepository.saveToken("token")
        userRepository.loadToken()

        viewModel.signOut()

        assertNull(TokenInMemory.token)
        assertNull(userRepository.getToken())
    }
}
