package com.vitality.nutrition.ui.screens

import com.vitality.nutrition.data.AuthRepository
import com.vitality.nutrition.data.remote.dto.RegisterRequest
import com.vitality.nutrition.data.remote.dto.RegisterResponse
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
class RegisterViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Mock
    private lateinit var authRepository: AuthRepository

    private lateinit var viewModel: RegisterViewModel

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
        viewModel = RegisterViewModel(authRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testRegisterSuccessFlow() = runTest {
        val request = RegisterRequest(
            email = "sarah@example.com",
            password = "Password123!",
            name = "sarah",
            heightCm = 165.5f,
            weightKg = 62.0f,
            ageYears = 30
        )
        val mockResponse = RegisterResponse("User registered successfully", "sarah@example.com")
        `when`(authRepository.register(request)).thenReturn(
            NetworkResult.Success(mockResponse)
        )

        // Trigger registration
        viewModel.register(request)

        // Assert loading state
        assertEquals(NetworkResult.Loading, viewModel.registerState.value)

        // Resume scheduler
        testScheduler.advanceUntilIdle()

        // Assert success state
        assertEquals(NetworkResult.Success(mockResponse), viewModel.registerState.value)
    }

    @Test
    fun testRegisterFailureFlow() = runTest {
        val request = RegisterRequest(
            email = "sarah@example.com",
            password = "weak",
            name = "sarah"
        )
        val exception = Exception("Validation error")
        `when`(authRepository.register(request)).thenReturn(
            NetworkResult.Error(exception, "Password must contain at least 8 characters, including uppercase, lowercase, number, and special character.")
        )

        // Trigger registration
        viewModel.register(request)

        // Assert loading state
        assertEquals(NetworkResult.Loading, viewModel.registerState.value)

        // Resume scheduler
        testScheduler.advanceUntilIdle()

        // Assert error state
        val errorState = viewModel.registerState.value as NetworkResult.Error
        assertEquals("Password must contain at least 8 characters, including uppercase, lowercase, number, and special character.", errorState.message)
    }
}
