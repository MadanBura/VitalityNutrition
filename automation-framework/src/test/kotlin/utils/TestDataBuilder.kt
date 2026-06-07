package utils

import java.util.UUID

object TestDataBuilder {
    fun generateUniqueEmail(): String = "test-user-${UUID.randomUUID()}@example.com"
    fun generateRandomString(length: Int): String {
        val chars = ('a'..'z') + ('A'..'Z') + ('0'..'9')
        return (1..length).map { chars.random() }.joinToString("")
    }
    fun generateUUID(): String = UUID.randomUUID().toString()
}
