package com.vitality.nutrition.domain

import kotlinx.coroutines.flow.Flow
import java.time.LocalDate

// ==========================================
// 1. DATA ENTITIES (DOMAIN MODELS)
// ==========================================

data class UserMetrics(
    val heightCm: Float = 170f,
    val weightKg: Float = 70f,
    val ageYears: Int = 30,
    val biologicalSex: String = "Male", // "Male" or "Female"
    val activityLevel: String = "Moderate", // "Sedentary", "Moderate", "Active"
    val targetGoal: String = "Maintain", // "Weight Loss", "Maintain", "Weight Gain"
    val medicalConditions: List<String> = emptyList(), // e.g., "Type-2 Diabetes", "Hypertension", "Celiac"
    val dietaryPreferences: List<String> = emptyList(), // e.g., "Vegetarian", "Keto", "Vegan"
    val allergens: List<String> = emptyList() // e.g., "Peanuts", "Gluten", "Dairy"
) {
    // Computed helper values
    val bmr: Float
        get() = if (biologicalSex == "Male") {
            (10 * weightKg) + (6.25f * heightCm) - (5 * ageYears) + 5
        } else {
            (10 * weightKg) + (6.25f * heightCm) - (5 * ageYears) - 161
        }

    val tdee: Float
        get() {
            val multiplier = when (activityLevel) {
                "Sedentary" -> 1.2f
                "Moderate" -> 1.55f
                "Active" -> 1.725f
                else -> 1.2f
            }
            return bmr * multiplier
        }

    val dailyCalorieGoal: Float
        get() = when (targetGoal) {
            "Weight Loss" -> tdee - 500f
            "Weight Gain" -> tdee + 500f
            else -> tdee
        }
}

data class MacroPlan(
    val calories: Int,
    val proteinGrams: Int,
    val carbGrams: Int,
    val fatGrams: Int
)

data class Ingredient(
    val name: String,
    val amountGrams: Float,
    val category: String // "Produce", "Dairy", "Pantry", etc.
)

data class Meal(
    val id: String,
    val title: String,
    val calories: Int,
    val proteinGrams: Int,
    val carbGrams: Int,
    val fatGrams: Int,
    val date: LocalDate,
    val mealType: String, // "Breakfast", "Lunch", "Dinner", "Snack"
    val ingredients: List<Ingredient> = emptyList(),
    val servingMultiplier: Float = 1.0f
)

data class Recipe(
    val id: String,
    val name: String,
    val calories: Int,
    val proteinGrams: Int,
    val carbGrams: Int,
    val fatGrams: Int,
    val ingredients: List<Ingredient>,
    val instructions: List<String>,
    val allergens: List<String> = emptyList(),
    val isDiabeticFriendly: Boolean = true,
    val isHypertensionFriendly: Boolean = true,
    val matchScore: Float = 100f
)

sealed class SafetyAlert {
    data class BlockAlert(val message: String) : SafetyAlert()
    data class WarningAlert(val message: String) : SafetyAlert()
}

data class WaterLog(
    val id: String,
    val amountMl: Int,
    val date: LocalDate
)

data class CoachNote(
    val id: String,
    val author: String,
    val message: String,
    val timestamp: String
)

data class CoachPortalState(
    val isConnected: Boolean = false,
    val dietitianName: String = "Dr. Evelyn Vance (RD)",
    val hasWritePermission: Boolean = false,
    val dietitianNotes: List<CoachNote> = emptyList()
)

// ==========================================
// 2. REPOSITORY INTERFACES
// ==========================================

interface UserRepository {
    fun getUserMetrics(): Flow<UserMetrics>
    suspend fun saveUserMetrics(metrics: UserMetrics)
    fun getUsername(): Flow<String>
}

interface NutritionRepository {
    fun getMealLogs(date: LocalDate): Flow<List<Meal>>
    suspend fun logMeal(meal: Meal)
    suspend fun deleteMeal(mealId: String)
    suspend fun searchFoodDatabase(query: String): List<Meal> // Simulated Food Query results
    fun getWaterLogs(date: LocalDate): Flow<List<WaterLog>>
    suspend fun logWater(amountMl: Int, date: LocalDate)
}

interface RecipeRepository {
    suspend fun getRecipes(): List<Recipe>
    suspend fun addRecipe(recipe: Recipe)
}

interface CoachRepository {
    fun getCoachPortalState(): Flow<CoachPortalState>
    suspend fun updateConnectionStatus(isConnected: Boolean)
    suspend fun updateWritePermission(hasPermission: Boolean)
    suspend fun addCoachNote(note: CoachNote)
}

// ==========================================
// 3. BUSINESS USE CASES
// ==========================================

class CalculateMacrosUseCase {
    operator fun invoke(metrics: UserMetrics): MacroPlan {
        val calories = metrics.dailyCalorieGoal.toInt()
        // Protein: 1.5g per kg
        val proteinGrams = (metrics.weightKg * 1.5f).toInt()
        // Fats: 25% of energy
        val fatGrams = ((calories * 0.25f) / 9f).toInt()
        // Carbs: Remainder of energy
        val proteinCalories = proteinGrams * 4
        val fatCalories = fatGrams * 9
        val carbGrams = ((calories - proteinCalories - fatCalories) / 4).coerceAtLeast(0)

        return MacroPlan(calories, proteinGrams, carbGrams, fatGrams)
    }
}

class ValidateMealSafetyUseCase {
    operator fun invoke(meal: Meal, userMetrics: UserMetrics): List<SafetyAlert> {
        val alerts = mutableListOf<SafetyAlert>()

        // 1. Strict Allergen Lock Check (Blocking peanut allergens, etc.)
        val mealAllergens = meal.ingredients.flatMap { ing ->
            userMetrics.allergens.filter { allergen ->
                ing.name.contains(allergen, ignoreCase = true)
            }
        }.distinct()

        if (mealAllergens.isNotEmpty()) {
            alerts.add(
                SafetyAlert.BlockAlert(
                    "ALLERGEN DETECTED: This meal contains ${mealAllergens.joinToString(", ")}, which matches your allergen profile!"
                )
            )
        }

        // 2. Warning check for Sodium/Sugar levels
        val hasDiabetes = userMetrics.medicalConditions.contains("Type-2 Diabetes")
        val hasHypertension = userMetrics.medicalConditions.contains("Hypertension")

        // Estimate sugar/sodium levels
        val totalSugar = meal.carbGrams * 0.4f // Rough sugar estimation from carbs
        val estimatedSodiumMg = meal.calories * 0.5f // Rough sodium estimation (0.5mg per calorie)

        if (hasDiabetes && totalSugar > 20f) {
            alerts.add(
                SafetyAlert.WarningAlert(
                    "DIABETES WARNING: This meal has high sugar content (${totalSugar.toInt()}g), which exceeds safe levels for your profile."
                )
            )
        }

        if (hasHypertension && estimatedSodiumMg > 1000f) {
            alerts.add(
                SafetyAlert.WarningAlert(
                    "HYPERTENSION WARNING: This meal is high in sodium (estimated ${estimatedSodiumMg.toInt()}mg), which is over 50% of your daily limit."
                )
            )
        }

        return alerts
    }
}

class GetRecipeRecommendationsUseCase(private val recipeRepository: RecipeRepository) {
    suspend operator fun invoke(userMetrics: UserMetrics): List<Recipe> {
        val allRecipes = recipeRepository.getRecipes()

        return allRecipes.map { recipe ->
            var score = 100f

            // Filter allergens
            val hasAllergen = recipe.allergens.any { allergen ->
                userMetrics.allergens.any { userAllergen ->
                    allergen.contains(userAllergen, ignoreCase = true)
                }
            }
            if (hasAllergen) {
                score = -1f // Completely filtered out
            }

            // Adjust scores based on medical profiles
            if (score > 0) {
                if (userMetrics.medicalConditions.contains("Type-2 Diabetes") && !recipe.isDiabeticFriendly) {
                    score -= 40f
                }
                if (userMetrics.medicalConditions.contains("Hypertension") && !recipe.isHypertensionFriendly) {
                    score -= 40f
                }
                // Custom preferences match
                val prefMatches = recipe.ingredients.count { ing ->
                    userMetrics.dietaryPreferences.any { pref ->
                        ing.category.contains(pref, ignoreCase = true) || ing.name.contains(pref, ignoreCase = true)
                    }
                }
                score += (prefMatches * 5f)
            }

            recipe.copy(matchScore = score.coerceAtLeast(0f))
        }.filter { it.matchScore > 0f }.sortedByDescending { it.matchScore }
    }
}

class GetGroceryListUseCase {
    operator fun invoke(meals: List<Meal>): List<Ingredient> {
        val ingredientMap = mutableMapOf<String, Pair<Float, String>>()

        meals.forEach { meal ->
            val mult = meal.servingMultiplier
            meal.ingredients.forEach { ing ->
                val current = ingredientMap[ing.name]
                if (current == null) {
                    ingredientMap[ing.name] = Pair(ing.amountGrams * mult, ing.category)
                } else {
                    ingredientMap[ing.name] = Pair(current.first + (ing.amountGrams * mult), current.second)
                }
            }
        }

        return ingredientMap.map { entry ->
            Ingredient(entry.key, entry.value.first, entry.value.second)
        }.sortedBy { it.category }
    }
}
