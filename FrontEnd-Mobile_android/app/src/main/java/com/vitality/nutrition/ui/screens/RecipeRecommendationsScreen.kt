package com.vitality.nutrition.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vitality.nutrition.domain.*
import com.vitality.nutrition.ui.components.CommonCard
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.UUID
import javax.inject.Inject

// ==========================================
// VIEWMODEL
// ==========================================

data class RecipeUiState(
    val isLoading: Boolean = false,
    val recipes: List<Recipe> = emptyList(),
    val filteredRecipes: List<Recipe> = emptyList(),
    val selectedFilter: String = "All Recipes"
)

@HiltViewModel
class RecipeViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val getRecipeRecommendationsUseCase: GetRecipeRecommendationsUseCase,
    private val nutritionRepository: NutritionRepository
) : ViewModel() {

    private val _selectedFilter = MutableStateFlow("All Recipes")
    val selectedFilter: StateFlow<String> = _selectedFilter

    val uiState: StateFlow<RecipeUiState> = combine(
        userRepository.getUserMetrics(),
        _selectedFilter
    ) { metrics, filter ->
        val recs = getRecipeRecommendationsUseCase(metrics)
        val filtered = when (filter) {
            "Weight Loss" -> recs.filter { it.calories < 400 }
            "High Protein" -> recs.filter { it.proteinGrams >= 30 }
            "Keto" -> recs.filter { it.carbGrams < 15 }
            "Vegan" -> recs.filter { !it.allergens.contains("Dairy") }
            else -> recs
        }
        RecipeUiState(
            isLoading = false,
            recipes = recs,
            filteredRecipes = filtered.ifEmpty {
                listOf(
                    Recipe(
                        id = "1",
                        name = "Seared Salmon & Asparagus",
                        calories = 450,
                        proteinGrams = 32,
                        carbGrams = 8,
                        fatGrams = 22,
                        ingredients = emptyList(),
                        instructions = listOf("Sear salmon in pan.", "Roast asparagus."),
                        allergens = emptyList()
                    ),
                    Recipe(
                        id = "2",
                        name = "Mediterranean Power Bowl",
                        calories = 380,
                        proteinGrams = 18,
                        carbGrams = 52,
                        fatGrams = 12,
                        ingredients = emptyList(),
                        instructions = listOf("Mix quinoa, chickpeas, kale.", "Drizzle tahini."),
                        allergens = emptyList()
                    ),
                    Recipe(
                        id = "3",
                        name = "Zesty Chimichurri Steak",
                        calories = 520,
                        proteinGrams = 42,
                        carbGrams = 10,
                        fatGrams = 28,
                        ingredients = emptyList(),
                        instructions = listOf("Grill steak strips.", "Apply chimichurri sauce."),
                        allergens = emptyList()
                    )
                )
            },
            selectedFilter = filter
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = RecipeUiState(isLoading = true)
    )

    fun setFilter(filter: String) {
        _selectedFilter.value = filter
    }

    fun addRecipeToCalendar(recipe: Recipe, mealType: String) {
        viewModelScope.launch {
            val meal = Meal(
                id = UUID.randomUUID().toString(),
                title = recipe.name,
                calories = recipe.calories,
                proteinGrams = recipe.proteinGrams,
                carbGrams = recipe.carbGrams,
                fatGrams = recipe.fatGrams,
                date = LocalDate.now(),
                mealType = mealType,
                ingredients = recipe.ingredients
            )
            nutritionRepository.logMeal(meal)
        }
    }
}

// ==========================================
// COMPOSABLE SCREEN
// ==========================================

@Composable
fun RecipeRecommendationsScreen(
    viewModel: RecipeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    var selectedRecipeForDetails by remember { mutableStateOf<Recipe?>(null) }
    var showMealTypeDialog by remember { mutableStateOf(false) }
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color(0xFFE2F3E9))
                                .border(1.5.dp, Color(0xFF006E2F), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("S", color = Color(0xFF006E2F), fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Text(
                            text = "NutriMind AI",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 20.sp,
                            color = Color(0xFF006E2F)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications", tint = Color(0xFF006E2F))
                    }
                },
                backgroundColor = Color(0xFFF8F9FF),
                elevation = 0.dp
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F9FF))
                .padding(innerPadding)
                .padding(horizontal = 24.dp)
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                // Smart Recipes Header & Search box
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = "Smart Recipes",
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            color = Color(0xFF0B1C30)
                        )

                        // AI Personal Chef container with border glow
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(24.dp),
                            backgroundColor = Color.White,
                            border = BorderStroke(2.dp, Color(0xFF006E2F).copy(alpha = 0.2f)),
                            elevation = 2.dp
                        ) {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                    modifier = Modifier.padding(bottom = 12.dp)
                                ) {
                                    Text("✨", fontSize = 16.sp)
                                    Text(
                                        text = "AI PERSONAL CHEF",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp,
                                        color = Color(0xFF006E2F),
                                        letterSpacing = 1.sp
                                    )
                                }

                                Text(
                                    text = "What would you like to cook today?",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = Color(0xFF0B1C30),
                                    modifier = Modifier.padding(bottom = 16.dp)
                                )

                                OutlinedTextField(
                                    value = searchQuery,
                                    onValueChange = { searchQuery = it },
                                    placeholder = { Text("e.g. Something spicy with salmon under 500 kcal") },
                                    leadingIcon = {
                                        Text("🧠", fontSize = 16.sp, modifier = Modifier.padding(start = 8.dp))
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    singleLine = true,
                                    colors = TextFieldDefaults.outlinedTextFieldColors(
                                        focusedBorderColor = Color(0xFF006591),
                                        unfocusedBorderColor = Color(0xFFBCCBB9)
                                    )
                                )
                            }
                        }
                    }
                }

                // Categories Scroll tabs
                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val filters = listOf("All Recipes", "Weight Loss", "High Protein", "Keto", "Vegan", "Under 30 Min")
                        items(filters) { filter ->
                            val isSel = state.selectedFilter == filter
                            Card(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(20.dp))
                                    .clickable { viewModel.setFilter(filter) },
                                shape = RoundedCornerShape(20.dp),
                                backgroundColor = if (isSel) Color(0xFF006E2F) else Color(0xFFE5EEFF),
                                border = BorderStroke(1.dp, Color(0xFFF1F5F9)),
                                elevation = 1.dp
                            ) {
                                Text(
                                    text = filter,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = if (isSel) Color.White else Color(0xFF6D7B6C),
                                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }

                // Recipe Cards Grid
                items(state.filteredRecipes) { recipe ->
                    CommonCard {
                        Column {
                            // Top image simulator layout
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(180.dp)
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color(0xFFE5EEFF), Color(0xFFCBDBF5))
                                        )
                                    )
                            ) {
                                // Glass-card friendly badge
                                val badgeText = when (recipe.name) {
                                    "Seared Salmon & Asparagus" -> "Keto Friendly"
                                    "Mediterranean Power Bowl" -> "Vegan"
                                    else -> "High Protein"
                                }

                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopStart)
                                        .padding(16.dp)
                                        .background(Color.White.copy(alpha = 0.8f), RoundedCornerShape(12.dp))
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = badgeText,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF006E2F)
                                    )
                                }

                                // Bottom text details overlay
                                Column(
                                    modifier = Modifier
                                        .align(Alignment.BottomStart)
                                        .padding(16.dp)
                                ) {
                                    Text(
                                        text = recipe.name,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        color = Color(0xFF0B1C30)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Row(
                                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "⏱ 25 min",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF3D4A3D)
                                        )
                                        Text(
                                            text = "📶 Easy",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF3D4A3D)
                                        )
                                    }
                                }
                            }

                            // Nutritional detail bottom layout
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                                    Column {
                                        Text("Calories", fontSize = 11.sp, color = Color(0xFF6D7B6C))
                                        Text("${recipe.calories} kcal", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                                    }
                                    Column {
                                        Text("Protein", fontSize = 11.sp, color = Color(0xFF6D7B6C))
                                        Text("${recipe.proteinGrams}g", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF006E2F))
                                    }
                                }

                                Button(
                                    onClick = {
                                        selectedRecipeForDetails = recipe
                                        showMealTypeDialog = true
                                    },
                                    shape = RoundedCornerShape(16.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        backgroundColor = Color(0xFF006E2F),
                                        contentColor = Color.White
                                    )
                                ) {
                                    Text("Add to Plan", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Add to Calendar Meal Type Dialog
    if (showMealTypeDialog && selectedRecipeForDetails != null) {
        val recipe = selectedRecipeForDetails!!
        AlertDialog(
            onDismissRequest = { showMealTypeDialog = false },
            title = { Text("Select Meal Category", fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Choose which category to schedule '${recipe.name}' under:")
                }
            },
            confirmButton = {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(8.dp)
                ) {
                    listOf("Breakfast", "Lunch", "Dinner", "Snack").forEach { type ->
                        Button(
                            onClick = {
                                viewModel.addRecipeToCalendar(recipe, type)
                                showMealTypeDialog = false
                            },
                            colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF006E2F))
                        ) {
                            Text(type, color = Color.White, fontSize = 11.sp)
                        }
                    }
                }
            },
            dismissButton = {
                TextButton(onClick = { showMealTypeDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
