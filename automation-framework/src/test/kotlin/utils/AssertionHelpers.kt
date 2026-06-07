package utils

import org.junit.jupiter.api.Assertions.*
import io.restassured.response.Response

object AssertionHelpers {
    fun assertStatusCode(response: Response, expectedCode: Int) {
        assertEquals(expectedCode, response.statusCode, "API Response status code mismatch")
    }

    fun assertJsonValue(response: Response, jsonPath: String, expectedValue: Any) {
        val actualValue = response.jsonPath().get<Any>(jsonPath)
        assertEquals(expectedValue, actualValue, "JSON path '$jsonPath' value mismatch")
    }

    fun assertContainsText(actualText: String, expectedSubstring: String) {
        assertTrue(actualText.contains(expectedSubstring), "Expected text to contain '$expectedSubstring'")
    }
}
