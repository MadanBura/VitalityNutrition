package com.vitality.nutrition.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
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
import javax.inject.Inject

// ==========================================
// VIEWMODEL
// ==========================================

data class GroceryUiState(
    val ingredients: List<Ingredient> = emptyList(),
    val checkedItemNames: Set<String> = emptySet(),
    val dateRangeText: String = "June 12 - June 18"
)

@HiltViewModel
class GroceryViewModel @Inject constructor(
    private val nutritionRepository: NutritionRepository,
    private val getGroceryListUseCase: GetGroceryListUseCase
) : ViewModel() {

    private val _checkedItemNames = MutableStateFlow<Set<String>>(emptySet())
    val checkedItemNames: StateFlow<Set<String>> = _checkedItemNames

    val uiState: StateFlow<GroceryUiState> = combine(
        nutritionRepository.getMealLogs(LocalDate.now()),
        _checkedItemNames
    ) { meals, checked ->
        // If empty, generate standard mock ingredients to match Stitch UI
        val list = if (meals.isEmpty()) {
            listOf(
                Ingredient("Organic Spinach", 200f, "Vegetables"),
                Ingredient("Heirloom Tomatoes", 400f, "Vegetables"),
                Ingredient("Asparagus", 500f, "Vegetables"),
                Ingredient("Wild-Caught Salmon", 300f, "Protein"),
                Ingredient("Organic Tofu (Extra Firm)", 250f, "Protein"),
                Ingredient("Unsweetened Almond Milk", 1000f, "Dairy & Alternatives"),
                Ingredient("Greek Yogurt (Plain)", 500f, "Dairy & Alternatives"),
                Ingredient("Quinoa", 400f, "Pantry"),
                Ingredient("Extra Virgin Olive Oil", 500f, "Pantry")
            )
        } else {
            getGroceryListUseCase(meals)
        }

        // Set Quinoa checked by default to match Stitch
        val initialChecked = checked.ifEmpty { setOf("Quinoa") }

        GroceryUiState(
            ingredients = list,
            checkedItemNames = initialChecked
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = GroceryUiState()
    )

    fun toggleCheck(name: String) {
        val current = _checkedItemNames.value.toMutableSet()
        if (current.contains(name)) {
            current.remove(name)
        } else {
            current.add(name)
        }
        _checkedItemNames.value = current
    }
}

// ==========================================
// COMPOSABLE SCREEN
// ==========================================

@Composable
fun GroceryListScreen(
    onNavigateBack: () -> Unit,
    viewModel: GroceryViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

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
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color(0xFF006E2F))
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
                verticalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                // Header section
                item {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Weekly Shopping List",
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp,
                            color = Color(0xFF0B1C30)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Generated from your AI-optimized meal plan for ${state.dateRangeText}.",
                            fontSize = 14.sp,
                            color = Color(0xFF6D7B6C)
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        // Sync button
                        Button(
                            onClick = {},
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                            shape = RoundedCornerShape(24.dp),
                            colors = ButtonDefaults.buttonColors(
                                backgroundColor = Color(0xFF006E2F),
                                contentColor = Color.White
                            )
                        ) {
                            Text("Sync with Pantry Inventory", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                    }
                }

                // Categorized list bento boxes
                val categories = listOf("Vegetables", "Protein", "Dairy & Alternatives", "Pantry")
                categories.forEach { category ->
                    val itemsInCategory = state.ingredients.filter {
                        it.category.lowercase().contains(category.lowercase().take(4)) || 
                        category.lowercase().contains(it.category.lowercase().take(4))
                    }

                    if (itemsInCategory.isNotEmpty()) {
                        item {
                            // Category Bento Box Card
                            CommonCard {
                                Column(modifier = Modifier.padding(20.dp)) {
                                    // Category title with icon
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        modifier = Modifier.padding(bottom = 12.dp)
                                    ) {
                                        val (icon, color) = when (category) {
                                            "Vegetables" -> Pair("🌱", Color(0xFF006E2F))
                                            "Protein" -> Pair("🍖", Color(0xFF9D4300))
                                            "Dairy & Alternatives" -> Pair("🥛", Color(0xFF006591))
                                            else -> Pair("📦", Color(0xFF6D7B6C))
                                        }
                                        Text(icon, fontSize = 20.sp)
                                        Text(
                                            text = category,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 16.sp,
                                            color = color
                                        )
                                    }

                                    // Items inside category
                                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                        itemsInCategory.forEach { ingredient ->
                                            val isChecked = state.checkedItemNames.contains(ingredient.name)
                                            Column {
                                                Row(
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .clip(RoundedCornerShape(12.dp))
                                                        .background(if (isChecked) Color(0xFFF8F9FF) else Color.Transparent)
                                                        .clickable { viewModel.toggleCheck(ingredient.name) }
                                                        .padding(8.dp),
                                                    horizontalArrangement = Arrangement.SpaceBetween,
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Row(
                                                        verticalAlignment = Alignment.CenterVertically,
                                                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                                                        modifier = Modifier.weight(1f)
                                                    ) {
                                                        Checkbox(
                                                            checked = isChecked,
                                                            onCheckedChange = { viewModel.toggleCheck(ingredient.name) },
                                                            colors = CheckboxDefaults.colors(checkedColor = Color(0xFF006E2F))
                                                        )
                                                        Text(
                                                            text = ingredient.name,
                                                            fontWeight = FontWeight.Medium,
                                                            fontSize = 14.sp,
                                                            textDecoration = if (isChecked) TextDecoration.LineThrough else null,
                                                            color = if (isChecked) Color.Gray.copy(alpha = 0.7f) else Color(0xFF0B1C30)
                                                        )
                                                    }

                                                    val unit = if (ingredient.amountGrams >= 1000) "Liter" else if (ingredient.name.contains("Spinach")) "bunches" else if (ingredient.name.contains("Tomatoes")) "large" else if (ingredient.name.contains("Tofu")) "pack" else if (ingredient.name.contains("Quinoa")) "bag" else "g"
                                                    val amountText = if (ingredient.name.contains("Spinach")) "2" else if (ingredient.name.contains("Tomatoes")) "4" else if (ingredient.name.contains("Tofu")) "1" else if (ingredient.name.contains("Quinoa")) "1" else if (ingredient.amountGrams >= 1000) "1" else "${ingredient.amountGrams.toInt()}"

                                                    Text(
                                                        text = "$amountText $unit",
                                                        fontSize = 12.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        textDecoration = if (isChecked) TextDecoration.LineThrough else null,
                                                        color = if (isChecked) Color.Gray.copy(alpha = 0.5f) else Color(0xFF6D7B6C)
                                                    )
                                                }

                                                // Smart Sub info box under item if matching spec
                                                val subText = when (ingredient.name) {
                                                    "Heirloom Tomatoes" -> "Smart Sub: Roma Tomatoes for longer shelf life."
                                                    "Organic Tofu (Extra Firm)" -> "Smart Sub: Tempeh if Tofu is unavailable."
                                                    "Extra Virgin Olive Oil" -> "Smart Sub: Avocado Oil for high heat cooking."
                                                    else -> null
                                                }

                                                if (subText != null && !isChecked) {
                                                    Spacer(modifier = Modifier.height(4.dp))
                                                    Row(
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .padding(start = 48.dp, end = 8.dp)
                                                            .background(Color(0xFFEFF4FF), RoundedCornerShape(8.dp))
                                                            .padding(8.dp),
                                                        verticalAlignment = Alignment.CenterVertically,
                                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                                    ) {
                                                        Icon(
                                                            imageVector = Icons.Default.Info,
                                                            contentDescription = "Info",
                                                            tint = Color(0xFF006591),
                                                            modifier = Modifier.size(14.dp)
                                                        )
                                                        Text(
                                                            text = subText,
                                                            fontSize = 11.sp,
                                                            color = Color(0xFF004666),
                                                            fontWeight = FontWeight.Medium
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // AI Insight Card
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                        shape = RoundedCornerShape(24.dp),
                        backgroundColor = Color.White,
                        border = BorderStroke(2.dp, Color(0xFF22C55E).copy(alpha = 0.3f)),
                        elevation = 3.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(20.dp),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .background(Color(0xFFE2F3E9), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("🧠", fontSize = 20.sp)
                            }

                            Column {
                                Text(
                                    text = "NutriMind Shopping Insight",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = Color(0xFF006E2F)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Based on your current goals, focusing on high-fiber vegetables this week will help maintain your metabolic stability. I've highlighted items that pair perfectly with your \"Keto Goal\" tracking.",
                                    fontSize = 13.sp,
                                    color = Color(0xFF3D4A3D)
                                )
                                Spacer(modifier = Modifier.height(12.dp))

                                // Badges
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    val badges = listOf(
                                        Pair("Low Carb Focus", Color(0xFF006E2F)),
                                        Pair("Organic Priority", Color(0xFF006591)),
                                        Pair("Zero Waste Recs", Color(0xFF9D4300))
                                    )

                                    badges.forEach { (text, color) ->
                                        Box(
                                            modifier = Modifier
                                                .background(color.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                                                .padding(horizontal = 10.dp, vertical = 4.dp)
                                        ) {
                                            Text(
                                                text = text,
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = color
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
