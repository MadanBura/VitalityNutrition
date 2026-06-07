package com.vitality.nutrition.ui.screens

import com.vitality.nutrition.data.AuthRepository
import com.vitality.nutrition.data.remote.dto.LoginResponse
import com.vitality.nutrition.network.NetworkResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Mock
    private lateinit var authRepository: AuthRepository

    private lateinit var viewModel: LoginViewModel

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
        viewModel = LoginViewModel(authRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testLoginSuccessFlow() = runTest {
        val mockResponse = LoginResponse("token123", "sarah@example.com", "sarah", "USER")
        `when`(authRepository.login("sarah@example.com", "Password123!")).thenReturn(
            NetworkResult.Success(mockResponse)
        )

        // Trigger login
        viewModel.login("sarah@example.com", "Password123!")

        // Assert loading state
        assertEquals(NetworkResult.Loading, viewModel.loginState.value)

        // Resume scheduler to let launch run
        testScheduler.advanceUntilIdle()

        // Assert success state
        assertEquals(NetworkResult.Success(mockResponse), viewModel.loginState.value)
    }

    @Test
    fun testLoginFailureFlow() = runTest {
        val exception = Exception("Invalid credentials")
        `when`(authRepository.login("sarah@example.com", "wrong")).thenReturn(
            NetworkResult.Error(exception, "Invalid email or password")
        )

        // Trigger login
        viewModel.login("sarah@example.com", "wrong")

        // Assert loading state
        assertEquals(NetworkResult.Loading, viewModel.loginState.value)

        // Resume scheduler
        testScheduler.advanceUntilIdle()

        // Assert error state
        val errorState = viewModel.loginState.value as NetworkResult.Error
        assertEquals("Invalid email or password", errorState.message)
    }
}
