package com.vitality.nutrition.ui.navigation

sealed class Screen(val route: String, val title: String) {
    object Login : Screen("login", "Login")
    object Register : Screen("register", "Register")
    object Home : Screen("home", "Dashboard")
    object Calculator : Screen("calculator", "Calorie Calc")
    object Calendar : Screen("calendar", "Meal Calendar")
    object RecipeRecommendations : Screen("recipe_recommendations", "Recipe AI")
    object FoodSearch : Screen("food_search", "Food Search")
    object GroceryList : Screen("grocery_list", "Grocery List")
    object ProgressTracking : Screen("progress_tracking", "Progress")
    object CoachPortal : Screen("coach_portal", "Coach Portal")
    object WaterTracker : Screen("water_tracker", "Hydration")
    object Profile : Screen("profile", "Profile")
}
