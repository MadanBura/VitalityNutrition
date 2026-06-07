package utils

object AuthTokenManager {
    private var cachedToken: String? = null

    fun getToken(): String {
        if (cachedToken == null) {
            cachedToken = "mock-jwt-token-${TestDataBuilder.generateRandomString(16)}"
        }
        return cachedToken!!
    }

    fun invalidateToken() {
        cachedToken = null
    }
}
