package com.vitality.nutrition.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.BottomNavigation
import androidx.compose.material.BottomNavigationItem
import androidx.compose.material.Icon
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.Alignment
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.collectAsState
import com.vitality.nutrition.data.AuthRepository
import com.vitality.nutrition.ui.screens.*

data class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector
)

@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),
    authRepository: AuthRepository
) {
    val isLoggedIn by authRepository.isLoggedIn.collectAsState(initial = null)

    if (isLoggedIn == null) {
        Box(
            modifier = Modifier.fillMaxSize().background(Color(0xFFF8F9FF)),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Color(0xFF006E2F))
        }
        return
    }

    val startRoute = if (isLoggedIn == true) Screen.Home.route else Screen.Login.route

    val bottomNavItems = listOf(
        BottomNavItem(Screen.Home.route, Screen.Home.title, Icons.Default.Home),
        BottomNavItem(Screen.Calendar.route, Screen.Calendar.title, Icons.Default.DateRange),
        BottomNavItem(Screen.RecipeRecommendations.route, Screen.RecipeRecommendations.title, Icons.Default.Menu),
        BottomNavItem(Screen.ProgressTracking.route, Screen.ProgressTracking.title, Icons.Default.PlayArrow),
        BottomNavItem(Screen.Profile.route, Screen.Profile.title, Icons.Default.Person)
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (bottomNavItems.any { it.route == currentRoute }) {
                BottomNavigation(
                    backgroundColor = MaterialTheme.colors.surface,
                    contentColor = MaterialTheme.colors.onSurface
                ) {
                    bottomNavItems.forEach { item ->
                        BottomNavigationItem(
                            icon = { Icon(item.icon, contentDescription = item.title) },
                            label = { Text(item.title, style = MaterialTheme.typography.subtitle2) },
                            selected = currentRoute == item.route,
                            onClick = {
                                if (currentRoute != item.route) {
                                    navController.navigate(item.route) {
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startRoute,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate(Screen.Register.route)
                    }
                )
            }
            composable(Screen.Register.route) {
                RegisterScreen(
                    onRegisterSuccess = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Register.route) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = {
                        navController.popBackStack()
                    }
                )
            }
            composable(Screen.Home.route) {
                HomeScreen(
                    onNavigateToCalculator = { navController.navigate(Screen.Calculator.route) },
                    onNavigateToWaterTracker = { navController.navigate(Screen.WaterTracker.route) },
                    onNavigateToGroceryList = { navController.navigate(Screen.GroceryList.route) },
                    onNavigateToCoachPortal = { navController.navigate(Screen.CoachPortal.route) },
                    onNavigateToFoodSearch = { navController.navigate(Screen.FoodSearch.route) }
                )
            }
            composable(Screen.Calculator.route) {
                CalculatorScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Calendar.route) {
                CalendarScreen(
                    onNavigateToFoodSearch = { navController.navigate(Screen.FoodSearch.route) }
                )
            }
            composable(Screen.RecipeRecommendations.route) {
                RecipeRecommendationsScreen()
            }
            composable(Screen.FoodSearch.route) {
                FoodSearchScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.GroceryList.route) {
                GroceryListScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.ProgressTracking.route) {
                ProgressTrackingScreen()
            }
            composable(Screen.CoachPortal.route) {
                CoachPortalScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.WaterTracker.route) {
                WaterTrackerScreen(
                    onNavigateBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Profile.route) {
                ProfileScreen(
                    onLogoutComplete = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
