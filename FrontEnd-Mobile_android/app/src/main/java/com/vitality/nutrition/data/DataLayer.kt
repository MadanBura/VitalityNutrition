package com.vitality.nutrition.data

import com.vitality.nutrition.domain.*
import com.vitality.nutrition.network.ApiService
import com.vitality.nutrition.data.remote.dto.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : UserRepository {
    private val metricsFlow = MutableStateFlow(
        UserMetrics(
            heightCm = 175f,
            weightKg = 75f,
            ageYears = 45,
            biologicalSex = "Female", // Sarah Jenkins context
            activityLevel = "Moderate",
            targetGoal = "Weight Loss",
            medicalConditions = listOf("Type-2 Diabetes", "Hypertension"),
            dietaryPreferences = listOf("Low Carb", "Sugar-Free"),
            allergens = listOf("Peanuts", "Gluten")
        )
    )

    private val usernameFlow = MutableStateFlow("Guest")

    override fun getUserMetrics(): Flow<UserMetrics> = metricsFlow

    override fun getUsername(): Flow<String> = usernameFlow

    override suspend fun saveUserMetrics(metrics: UserMetrics) {
        try {
            apiService.updateMetrics(metrics.toDto())
            metricsFlow.emit(metrics)
        } catch (e: Exception) {
            // Offline fallback
            metricsFlow.emit(metrics)
        }
    }

    suspend fun refreshUserMetrics() {
        try {
            val userDto = apiService.getProfile()
            usernameFlow.emit(userDto.name)
            userDto.metrics?.let { metricsDto ->
                metricsFlow.emit(metricsDto.toDomain())
            }
        } catch (e: Exception) {
            // Keep existing metrics on error
        }
    }
}

@Singleton
class NutritionRepositoryImpl @Inject constructor(
    private val apiService: ApiService
) : NutritionRepository {
    private val mealsFlow = MutableStateFlow<List<Meal>>(emptyList())

    private val waterLogsFlow = MutableStateFlow<List<WaterLog>>(
        listOf(
            WaterLog(UUID.randomUUID().toString(), 250, LocalDate.now()),
            WaterLog(UUID.randomUUID().toString(), 500, LocalDate.now())
        )
    )

    override fun getMealLogs(date: LocalDate): Flow<List<Meal>> {
        // We trigger an asynchronous load of meals whenever logs are observed
        return mealsFlow
    }

    suspend fun refreshMealLogs(date: LocalDate) {
        try {
            val response = apiService.getMeals(date.toString())
            val domainMeals = response.map { it.toDomain() }
            val current = mealsFlow.value.toMutableList()
            current.removeAll { it.date == date }
            current.addAll(domainMeals)
            mealsFlow.emit(current)
        } catch (e: Exception) {
            // Keep existing on failure
        }
    }

    override suspend fun logMeal(meal: Meal) {
        try {
            val dto = meal.toDto()
            val mealId = meal.id.toLongOrNull()
            val savedDto = if (mealId != null && mealId > 0) {
                apiService.updateMeal(mealId, dto)
            } else {
                apiService.logMeal(dto)
            }
            val savedMeal = savedDto.toDomain()

            val current = mealsFlow.value.toMutableList()
            current.removeAll { it.id == meal.id || (savedMeal.id.isNotEmpty() && it.id == savedMeal.id) }
            current.add(savedMeal)
            mealsFlow.emit(current)
        } catch (e: Exception) {
            val current = mealsFlow.value.toMutableList()
            current.removeAll { it.id == meal.id }
            val newMeal = if (meal.id.isEmpty()) meal.copy(id = UUID.randomUUID().toString()) else meal
            current.add(newMeal)
            mealsFlow.emit(current)
        }
    }

    override suspend fun deleteMeal(mealId: String) {
        try {
            val id = mealId.toLongOrNull()
            if (id != null) {
                apiService.deleteMeal(id)
            }
        } catch (e: Exception) {
            // Ignore failure
        }
        val current = mealsFlow.value.toMutableList()
        current.removeAll { it.id == mealId }
        mealsFlow.emit(current)
    }

    override suspend fun searchFoodDatabase(query: String): List<Meal> {
        return try {
            val response = apiService.searchFood(query)
            response.map { it.toMeal() }
        } catch (e: Exception) {
            emptyList()
        }
    }

    override fun getWaterLogs(date: LocalDate): Flow<List<WaterLog>> {
        return waterLogsFlow.map { list -> list.filter { it.date == date } }
    }

    override suspend fun logWater(amountMl: Int, date: LocalDate) {
        val current = waterLogsFlow.value.toMutableList()
        current.add(WaterLog(UUID.randomUUID().toString(), amountMl, date))
        waterLogsFlow.emit(current)
    }
}

// ==========================================
// DTO MAPPING HELPER FUNCTIONS
// ==========================================

fun UserMetricsDto.toDomain(): UserMetrics {
    return UserMetrics(
        heightCm = this.heightCm ?: 170f,
        weightKg = this.weightKg ?: 70f,
        ageYears = this.ageYears ?: 30,
        biologicalSex = this.biologicalSex ?: "Male",
        activityLevel = this.activityLevel ?: "Moderate",
        targetGoal = this.targetGoal ?: "Maintain",
        medicalConditions = this.medicalConditions,
        dietaryPreferences = this.dietaryPreferences,
        allergens = this.allergens
    )
}

fun UserMetrics.toDto(): UserMetricsDto {
    return UserMetricsDto(
        id = null,
        heightCm = this.heightCm,
        weightKg = this.weightKg,
        ageYears = this.ageYears,
        biologicalSex = this.biologicalSex,
        activityLevel = this.activityLevel,
        targetGoal = this.targetGoal,
        medicalConditions = this.medicalConditions,
        dietaryPreferences = this.dietaryPreferences,
        allergens = this.allergens
    )
}

fun MealLogDto.toDomain(): Meal {
    val dateParsed = try {
        LocalDate.parse(this.date)
    } catch (e: Exception) {
        LocalDate.now()
    }
    return Meal(
        id = this.id?.toString() ?: "",
        title = this.title,
        calories = this.calories ?: 0,
        proteinGrams = this.proteinGrams ?: 0,
        carbGrams = this.carbGrams ?: 0,
        fatGrams = this.fatGrams ?: 0,
        date = dateParsed,
        mealType = this.mealType,
        ingredients = emptyList(),
        servingMultiplier = this.servingMultiplier ?: 1.0f
    )
}

fun Meal.toDto(): MealLogDto {
    return MealLogDto(
        id = this.id.toLongOrNull(),
        title = this.title,
        calories = this.calories,
        proteinGrams = this.proteinGrams,
        carbGrams = this.carbGrams,
        fatGrams = this.fatGrams,
        date = this.date.toString(),
        mealType = this.mealType,
        servingMultiplier = this.servingMultiplier
    )
}

fun FoodItemDto.toMeal(): Meal {
    return Meal(
        id = this.id?.toString() ?: "",
        title = this.name,
        calories = this.calories ?: 0,
        proteinGrams = this.proteinGrams ?: 0,
        carbGrams = this.carbGrams ?: 0,
        fatGrams = this.fatGrams ?: 0,
        date = LocalDate.now(),
        mealType = "Breakfast",
        ingredients = emptyList(),
        servingMultiplier = 1.0f
    )
}

@Singleton
class RecipeRepositoryImpl @Inject constructor() : RecipeRepository {
    private val recipes = mutableListOf(
        Recipe(
            id = "rec1",
            name = "Sugar-Free Blueberry Glazed Salmon",
            calories = 450,
            proteinGrams = 38,
            carbGrams = 8,
            fatGrams = 24,
            ingredients = listOf(
                Ingredient("Salmon Fillet", 180f, "Seafood"),
                Ingredient("Fresh Blueberries", 40f, "Produce"),
                Ingredient("Stevia Sweetener", 2f, "Pantry"),
                Ingredient("Lemon Juice", 10f, "Produce")
            ),
            instructions = listOf(
                "Preheat air fryer or oven to 400°F (200°C).",
                "Mash blueberries with lemon juice and stevia to create glaze.",
                "Coat the salmon fillet with glaze.",
                "Bake for 12-15 minutes until salmon flakes easily."
            ),
            allergens = emptyList(),
            isDiabeticFriendly = true,
            isHypertensionFriendly = true
        ),
        Recipe(
            id = "rec2",
            name = "Gluten-Free High Protein Pancake",
            calories = 380,
            proteinGrams = 30,
            carbGrams = 32,
            fatGrams = 8,
            ingredients = listOf(
                Ingredient("Gluten-Free Oat Flour", 40f, "Pantry"),
                Ingredient("Whey Protein Powder", 30f, "Pantry"),
                Ingredient("Egg Whites", 100f, "Dairy"),
                Ingredient("Blueberries", 30f, "Produce")
            ),
            instructions = listOf(
                "Whisk gluten-free flour, protein powder, and egg whites.",
                "Heat a non-stick griddle over medium heat.",
                "Pour batter and drop fresh blueberries on top.",
                "Flip when bubbles pop and cook until golden brown."
            ),
            allergens = emptyList(),
            isDiabeticFriendly = true,
            isHypertensionFriendly = true
        ),
        Recipe(
            id = "rec3",
            name = "Peanut Butter Oats Bowl",
            calories = 520,
            proteinGrams = 18,
            carbGrams = 62,
            fatGrams = 20,
            ingredients = listOf(
                Ingredient("Rolled Oats", 60f, "Pantry"),
                Ingredient("Peanuts", 20f, "Pantry"),
                Ingredient("Banana", 100f, "Produce"),
                Ingredient("Milk", 150f, "Dairy")
            ),
            instructions = listOf(
                "Cook oats in milk until creamy.",
                "Stir in peanut chunks.",
                "Top with sliced banana and serve warm."
            ),
            allergens = listOf("Peanuts", "Dairy"),
            isDiabeticFriendly = false, // High carbs
            isHypertensionFriendly = true
        )
    )

    override suspend fun getRecipes(): List<Recipe> {
        return recipes
    }

    override suspend fun addRecipe(recipe: Recipe) {
        recipes.add(recipe)
    }
}

@Singleton
class CoachRepositoryImpl @Inject constructor() : CoachRepository {
    private val coachState = MutableStateFlow(
        CoachPortalState(
            isConnected = true,
            dietitianName = "Dr. Evelyn Vance (RD)",
            hasWritePermission = true,
            dietitianNotes = listOf(
                CoachNote(
                    id = "n1",
                    author = "Dr. Evelyn Vance",
                    message = "Please focus on keeping carbs below 45g per meal. I've updated your breakfast recommendation.",
                    timestamp = "10:30 AM"
                ),
                CoachNote(
                    id = "n2",
                    author = "Dr. Evelyn Vance",
                    message = "Great compliance this week. Your average glycemic load is falling nicely.",
                    timestamp = "Yesterday"
                )
            )
        )
    )

    override fun getCoachPortalState(): Flow<CoachPortalState> = coachState

    override suspend fun updateConnectionStatus(isConnected: Boolean) {
        val current = coachState.value
        coachState.emit(current.copy(isConnected = isConnected))
    }

    override suspend fun updateWritePermission(hasPermission: Boolean) {
        val current = coachState.value
        coachState.emit(current.copy(hasWritePermission = hasPermission))
    }

    override suspend fun addCoachNote(note: CoachNote) {
        val current = coachState.value
        val updatedNotes = current.dietitianNotes.toMutableList()
        updatedNotes.add(0, note)
        coachState.emit(current.copy(dietitianNotes = updatedNotes))
    }
}
