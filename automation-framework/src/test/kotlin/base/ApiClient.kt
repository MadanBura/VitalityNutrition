package base

import config.ConfigManager
import io.restassured.RestAssured
import io.restassured.builder.RequestSpecBuilder
import io.restassured.filter.log.RequestLoggingFilter
import io.restassured.filter.log.ResponseLoggingFilter
import io.restassured.http.ContentType
import io.restassured.response.Response
import io.restassured.specification.RequestSpecification
import utils.AuthTokenManager

abstract class ApiClient(protected val basePath: String) {
    protected val config = ConfigManager.config
    
    protected val requestSpec: RequestSpecification
        get() = RequestSpecBuilder()
            .setBaseUri(config.baseUrl)
            .setBasePath(basePath)
            .setContentType(ContentType.JSON)
            .addFilter(RequestLoggingFilter())
            .addFilter(ResponseLoggingFilter())
            .addHeader("Authorization", "Bearer ${AuthTokenManager.getToken()}")
            .build()

    fun get(endpoint: String): Response =
        RestAssured.given().spec(requestSpec).get(endpoint)

    fun post(endpoint: String, body: Any): Response =
        RestAssured.given().spec(requestSpec).body(body).post(endpoint)

    fun put(endpoint: String, body: Any): Response =
        RestAssured.given().spec(requestSpec).body(body).put(endpoint)

    fun delete(endpoint: String): Response =
        RestAssured.given().spec(requestSpec).delete(endpoint)
}
