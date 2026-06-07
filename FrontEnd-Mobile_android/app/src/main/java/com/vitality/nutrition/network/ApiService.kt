package com.vitality.nutrition.network

import com.vitality.nutrition.data.remote.dto.*
import retrofit2.http.*

interface ApiService {

    @POST("api/auth/register")
    suspend fun register(@Body request: RegisterRequest): RegisterResponse

    @POST("api/auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @GET("api/auth/profile")
    suspend fun getProfile(): UserDto

    @PUT("api/auth/metrics")
    suspend fun updateMetrics(@Body metrics: UserMetricsDto): UserMetricsDto

    @GET("api/foods/search")
    suspend fun searchFood(@Query("query") query: String): List<FoodItemDto>

    @GET("api/foods/scan/{barcode}")
    suspend fun scanBarcode(@Path("barcode") barcode: String): FoodItemDto

    @GET("api/meals")
    suspend fun getMeals(@Query("date") date: String): List<MealLogDto>

    @POST("api/meals")
    suspend fun logMeal(@Body dto: MealLogDto): MealLogDto

    @PUT("api/meals/{id}")
    suspend fun updateMeal(@Path("id") id: Long, @Body dto: MealLogDto): MealLogDto

    @DELETE("api/meals/{id}")
    suspend fun deleteMeal(@Path("id") id: Long)

    @GET("api/meals/summary")
    suspend fun getCalorieSummary(@Query("date") date: String): CalorieSummaryDto
}
