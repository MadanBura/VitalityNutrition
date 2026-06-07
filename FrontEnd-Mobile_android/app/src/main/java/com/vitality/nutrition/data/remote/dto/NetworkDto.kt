package com.vitality.nutrition.data.remote.dto

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val token: String,
    val email: String,
    val name: String,
    val role: String
)

data class RegisterRequest(
    val email: String,
    val password: String,
    val name: String,
    val role: String = "USER",
    
    val heightCm: Float? = null,
    val weightKg: Float? = null,
    val ageYears: Int? = null,
    val biologicalSex: String? = null,
    val activityLevel: String? = null,
    val targetGoal: String? = null,
    
    val medicalConditions: List<String> = emptyList(),
    val dietaryPreferences: List<String> = emptyList(),
    val allergens: List<String> = emptyList()
)

data class RegisterResponse(
    val message: String,
    val email: String
)

data class FoodItemDto(
    val id: Long?,
    val name: String,
    val category: String?,
    val calories: Int?,
    val proteinGrams: Int?,
    val carbGrams: Int?,
    val fatGrams: Int?,
    val barcode: String?,
    val allergens: List<String> = emptyList()
)

data class MealLogDto(
    val id: Long?,
    val title: String,
    val calories: Int?,
    val proteinGrams: Int?,
    val carbGrams: Int?,
    val fatGrams: Int?,
    val date: String, // "YYYY-MM-DD"
    val mealType: String,
    val servingMultiplier: Float? = 1.0f
)

data class CalorieSummaryDto(
    val totalCalories: Int,
    val totalProteinGrams: Int,
    val totalCarbGrams: Int,
    val totalFatGrams: Int,
    val targetCalories: Int,
    val targetProteinGrams: Int,
    val targetCarbGrams: Int,
    val targetFatGrams: Int
)

data class UserMetricsDto(
    val id: Long?,
    val heightCm: Float?,
    val weightKg: Float?,
    val ageYears: Int?,
    val biologicalSex: String?,
    val activityLevel: String?,
    val targetGoal: String?,
    val medicalConditions: List<String> = emptyList(),
    val dietaryPreferences: List<String> = emptyList(),
    val allergens: List<String> = emptyList()
)

data class UserDto(
    val id: Long?,
    val email: String,
    val name: String,
    val role: String,
    val metrics: UserMetricsDto?
)
