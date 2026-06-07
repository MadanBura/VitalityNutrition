package com.vitality.nutrition.network

import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException
import java.net.SocketTimeoutException

class NetworkResultTest {

    @Test
    fun testSocketTimeoutExceptionMapping() {
        val exception = SocketTimeoutException("Timeout")
        val result = exception.toNetworkResultError()
        assertEquals("Request timed out. Try again.", result.message)
    }

    @Test
    fun testIOExceptionMapping() {
        val exception = IOException("No internet connection")
        val result = exception.toNetworkResultError()
        assertEquals("Please check your connection.", result.message)
    }

    @Test
    fun testHttpExceptionParsing() {
        val jsonError = """
            {
                "success": false,
                "errorCode": "INVALID_EMAIL",
                "message": "Please enter a valid email address.",
                "timestamp": "2026-06-07T12:00:00Z"
            }
        """.trimIndent()

        val response = Response.error<Any>(
            400,
            jsonError.toResponseBody("application/json".toResponseBody().contentType())
        )
        val exception = HttpException(response)

        val result = exception.toNetworkResultError()
        assertEquals("Please enter a valid email address.", result.message)
    }

    @Test
    fun testHttpExceptionFallback() {
        val response = Response.error<Any>(
            500,
            "".toResponseBody("application/json".toResponseBody().contentType())
        )
        val exception = HttpException(response)

        val result = exception.toNetworkResultError()
        assertEquals("Something went wrong. Try again.", result.message)
    }
}
