package com.vitality.nutrition.data

import com.vitality.nutrition.data.remote.dto.*
import com.vitality.nutrition.network.ApiService
import com.vitality.nutrition.network.NetworkResult
import com.vitality.nutrition.network.TokenManager
import com.vitality.nutrition.network.toNetworkResultError
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val apiService: ApiService,
    private val tokenManager: TokenManager
) {
    val isLoggedIn: Flow<Boolean> = tokenManager.tokenFlow.map { token ->
        !token.isNullOrEmpty()
    }

    suspend fun login(email: String, password: String): NetworkResult<LoginResponse> {
        return try {
            val response = apiService.login(LoginRequest(email, password))
            tokenManager.saveToken(response.token)
            NetworkResult.Success(response)
        } catch (e: Exception) {
            e.toNetworkResultError()
        }
    }

    suspend fun register(request: RegisterRequest): NetworkResult<RegisterResponse> {
        return try {
            val response = apiService.register(request)
            NetworkResult.Success(response)
        } catch (e: Exception) {
            e.toNetworkResultError()
        }
    }

    suspend fun logout(): NetworkResult<Unit> {
        return try {
            // Optional backend call (may fail if token expired)
            try {
                apiService.register(RegisterRequest("", "", "")) // Dummy check or standard call
            } catch (e: Exception) {
                // Ignore backend call failures on logout
            }
            tokenManager.clearToken()
            NetworkResult.Success(Unit)
        } catch (e: Exception) {
            tokenManager.clearToken()
            NetworkResult.Success(Unit)
        }
    }
}
