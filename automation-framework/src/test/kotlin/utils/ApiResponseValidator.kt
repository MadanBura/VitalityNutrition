package utils

import io.restassured.response.Response
import org.junit.jupiter.api.Assertions.assertNotNull

object ApiResponseValidator {
    fun validateResponseSchema(response: Response) {
        assertNotNull(response.body, "Response body was null")
    }
}
