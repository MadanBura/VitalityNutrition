package com.vitality.nutrition.network

import com.google.gson.Gson
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException

sealed class NetworkResult<out T> {
    data class Success<out T>(val data: T) : NetworkResult<T>()
    data class Error(val exception: Throwable, val message: String? = null) : NetworkResult<Nothing>()
    object Loading : NetworkResult<Nothing>()
}

data class BackendErrorResponse(
    val success: Boolean,
    val errorCode: String?,
    val message: String?,
    val timestamp: String?
)

fun Throwable.toNetworkResultError(): NetworkResult.Error {
    return when (this) {
        is SocketTimeoutException -> {
            NetworkResult.Error(this, "Request timed out. Try again.")
        }
        is IOException -> {
            NetworkResult.Error(this, "Please check your connection.")
        }
        is HttpException -> {
            val errorBody = try {
                response()?.errorBody()?.string()
            } catch (e: Exception) {
                null
            }
            val parsedMessage = if (!errorBody.isNullOrEmpty()) {
                try {
                    val errorResponse = Gson().fromJson(errorBody, BackendErrorResponse::class.java)
                    errorResponse.message
                } catch (e: Exception) {
                    null
                }
            } else {
                null
            }
            NetworkResult.Error(this, parsedMessage ?: "Something went wrong. Try again.")
        }
        else -> {
            NetworkResult.Error(this, localizedMessage ?: "Something went wrong. Try again.")
        }
    }
}
