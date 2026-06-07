package com.vitality.nutrition.ui.screens

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vitality.nutrition.domain.*
import com.vitality.nutrition.data.NutritionRepositoryImpl
import com.vitality.nutrition.ui.components.CommonCard
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale
import javax.inject.Inject

// ==========================================
// VIEWMODEL
// ==========================================

data class CalendarUiState(
    val selectedDate: LocalDate = LocalDate.now(),
    val meals: List<Meal> = emptyList(),
    val totalCalories: Int = 0,
    val totalProtein: Int = 0,
    val totalCarbs: Int = 0,
    val totalFat: Int = 0
)

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val nutritionRepository: NutritionRepository
) : ViewModel() {

    private val _selectedDate = MutableStateFlow(LocalDate.now())
    val selectedDate: StateFlow<LocalDate> = _selectedDate

    init {
        viewModelScope.launch {
            if (nutritionRepository is NutritionRepositoryImpl) {
                nutritionRepository.refreshMealLogs(LocalDate.now())
            }
        }
    }

    val uiState: StateFlow<CalendarUiState> = combine(
        _selectedDate,
        nutritionRepository.getMealLogs(LocalDate.now())
    ) { date, allMeals ->
        val filtered = allMeals.filter { it.date == date }

        val c = filtered.sumOf { (it.calories * it.servingMultiplier).toInt() }
        val p = filtered.sumOf { (it.proteinGrams * it.servingMultiplier).toInt() }
        val carb = filtered.sumOf { (it.carbGrams * it.servingMultiplier).toInt() }
        val f = filtered.sumOf { (it.fatGrams * it.servingMultiplier).toInt() }

        CalendarUiState(
            selectedDate = date,
            meals = filtered,
            totalCalories = c,
            totalProtein = p,
            totalCarbs = carb,
            totalFat = f
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CalendarUiState()
    )

    fun selectDate(date: LocalDate) {
        _selectedDate.value = date
        viewModelScope.launch {
            if (nutritionRepository is NutritionRepositoryImpl) {
                nutritionRepository.refreshMealLogs(date)
            }
        }
    }

    fun updateServingMultiplier(mealId: String, multiplier: Float) {
        viewModelScope.launch {
            uiState.value.meals.firstOrNull { it.id == mealId }?.let { meal ->
                nutritionRepository.logMeal(meal.copy(servingMultiplier = multiplier))
            }
        }
    }

    fun removeMeal(mealId: String) {
        viewModelScope.launch {
            nutritionRepository.deleteMeal(mealId)
        }
    }
}

// ==========================================
// COMPOSABLE SCREEN
// ==========================================

@Composable
fun CalendarScreen(
    onNavigateToFoodSearch: () -> Unit,
    viewModel: CalendarViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val today = LocalDate.now()
    var calendarViewMode by remember { mutableStateOf("Weekly") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // User Profile Image with active green ring indicator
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
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToFoodSearch,
                backgroundColor = Color(0xFF006E2F),
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Schedule Meal")
            }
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
                verticalArrangement = Arrangement.spacedBy(24.dp),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                // Calendar navigation tab row
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp)
                            .background(Color(0xFFE5EEFF), RoundedCornerShape(24.dp))
                            .padding(4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf("Daily", "Weekly", "Monthly").forEach { mode ->
                            val isSel = calendarViewMode == mode
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(if (isSel) Color(0xFF006E2F) else Color.Transparent)
                                    .clickable { calendarViewMode = mode }
                                    .padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = mode,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = if (isSel) Color.White else Color(0xFF6D7B6C)
                                )
                            }
                        }
                    }
                }

                // Horizontal Day selection chips + Auto generate Weekly Plan button
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            LazyRow(
                                modifier = Modifier.weight(1f),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items((-3..3).toList()) { offset ->
                                    val date = today.plusDays(offset.toLong())
                                    val isSelected = date == state.selectedDate

                                    Card(
                                        modifier = Modifier
                                            .width(56.dp)
                                            .height(80.dp)
                                            .clickable { viewModel.selectDate(date) },
                                        shape = RoundedCornerShape(16.dp),
                                        backgroundColor = if (isSelected) Color(0xFF006E2F) else Color(0xFFEFF4FF),
                                        border = BorderStroke(1.dp, Color(0xFFF1F5F9)),
                                        elevation = if (isSelected) 3.dp else 0.dp
                                    ) {
                                        Column(
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.Center,
                                            modifier = Modifier.padding(4.dp)
                                        ) {
                                            Text(
                                                text = date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault()).uppercase(),
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isSelected) Color.White.copy(alpha = 0.8f) else Color(0xFF6D7B6C)
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = date.dayOfMonth.toString(),
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = if (isSelected) Color.White else Color(0xFF0B1C30)
                                            )
                                        }
                                    }
                                }
                            }

                            // Generate Weekly Plan action button
                            Card(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(24.dp))
                                    .clickable { },
                                shape = RoundedCornerShape(24.dp),
                                backgroundColor = Color.White,
                                border = BorderStroke(2.dp, Color(0xFF39B8FD).copy(alpha = 0.4f)),
                                elevation = 1.dp
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text("✨", fontSize = 16.sp)
                                    Text(
                                        text = "Generate Plan",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp,
                                        color = Color(0xFF006E2F)
                                    )
                                }
                            }
                        }
                    }
                }

                // Daily Schedule vertical timeline log
                item {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Daily Schedule",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = Color(0xFF0B1C30),
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        // Draw vertical timeline schedule items
                        val scheduleTimes = listOf(
                            Pair("08:00 AM", "Breakfast"),
                            Pair("10:30 AM", "Mid-Morning Snack"),
                            Pair("01:00 PM", "Lunch"),
                            Pair("04:00 PM", "Pre-Workout Snack"),
                            Pair("07:30 PM", "Dinner")
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 8.dp)
                        ) {
                            scheduleTimes.forEachIndexed { index, item ->
                                val correspondingMeal = state.meals.firstOrNull {
                                    it.mealType.lowercase().contains(item.second.lowercase().take(4)) ||
                                    item.second.lowercase().contains(it.mealType.lowercase().take(4))
                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(IntrinsicSize.Min)
                                ) {
                                    // Vertical Line + Node indicator
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        modifier = Modifier.fillMaxHeight()
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(16.dp)
                                                .background(
                                                    if (correspondingMeal != null) Color(0xFF006E2F) else Color(0xFF006591),
                                                    CircleShape
                                                )
                                                .border(4.dp, Color(0xFFF8F9FF), CircleShape)
                                        )

                                        if (index < scheduleTimes.lastIndex) {
                                            Canvas(
                                                modifier = Modifier
                                                    .width(2.dp)
                                                    .weight(1f)
                                            ) {
                                                drawLine(
                                                    color = Color(0xFFBCCBB9),
                                                    start = Offset(size.width / 2, 0f),
                                                    end = Offset(size.width / 2, size.height),
                                                    strokeWidth = 2.dp.toPx()
                                                )
                                            }
                                        }
                                    }

                                    // Timeline contents
                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .padding(start = 16.dp, bottom = 24.dp)
                                    ) {
                                        Text(
                                            text = item.first,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF6D7B6C)
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        CommonCard {
                                            Column(modifier = Modifier.padding(14.dp)) {
                                                Text(
                                                    text = item.second,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 14.sp,
                                                    color = if (correspondingMeal != null) Color(0xFF006E2F) else Color(0xFF006591)
                                                )
                                                Text(
                                                    text = correspondingMeal?.title ?: "No log found - click to add",
                                                    fontSize = 13.sp,
                                                    color = Color(0xFF0B1C30)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Detailed Meal Cards (Bento Style)
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Bottom
                        ) {
                            Text(
                                text = "Main Meals",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = Color(0xFF0B1C30)
                            )
                            Text(
                                text = "Target: ${state.totalCalories} kcal",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = Color(0xFF006E2F)
                            )
                        }

                        if (state.meals.isEmpty()) {
                            CommonCard {
                                Column(
                                    modifier = Modifier.padding(20.dp).fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text("🥗", fontSize = 32.sp)
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "No meals logged for this day",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = Color(0xFF0B1C30)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Tap any schedule item above or search items to log your meals.",
                                        fontSize = 12.sp,
                                        color = Color(0xFF6D7B6C),
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        } else {
                            state.meals.forEach { meal ->
                                CommonCard {
                                    Column(modifier = Modifier.padding(20.dp)) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .background(Color(0xFFE2F3E9), RoundedCornerShape(12.dp))
                                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                                            ) {
                                                Text(
                                                    text = "${meal.mealType.uppercase()} • 08:00",
                                                    fontSize = 10.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color(0xFF006E2F)
                                                )
                                            }

                                            IconButton(
                                                onClick = { viewModel.removeMeal(meal.id) },
                                                modifier = Modifier.size(24.dp)
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Delete,
                                                    contentDescription = "Delete",
                                                    tint = Color(0xFFBA1A1A),
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(10.dp))

                                        Text(
                                            text = meal.title,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 18.sp,
                                            color = Color(0xFF0B1C30)
                                        )

                                        Spacer(modifier = Modifier.height(16.dp))

                                        // Custom macros sliders (Protein, Carbs, Fats)
                                        val totalMacro = (meal.proteinGrams + meal.carbGrams + meal.fatGrams).toFloat().coerceAtLeast(1f)
                                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                            // Protein Progress Bar
                                            Column {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Text("Protein", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6D7B6C))
                                                    Text("${meal.proteinGrams}g", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                                                }
                                                Spacer(modifier = Modifier.height(4.dp))
                                                LinearProgressIndicator(
                                                    progress = (meal.proteinGrams / totalMacro).coerceIn(0.1f, 1f),
                                                    modifier = Modifier.fillMaxWidth().height(4.dp),
                                                    color = Color(0xFF22C55E),
                                                    backgroundColor = Color(0xFFF1F5F9)
                                                )
                                            }

                                            // Carbs Progress Bar
                                            Column {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Text("Carbs", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6D7B6C))
                                                    Text("${meal.carbGrams}g", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                                                }
                                                Spacer(modifier = Modifier.height(4.dp))
                                                LinearProgressIndicator(
                                                    progress = (meal.carbGrams / totalMacro).coerceIn(0.1f, 1f),
                                                    modifier = Modifier.fillMaxWidth().height(4.dp),
                                                    color = Color(0xFF006591),
                                                    backgroundColor = Color(0xFFF1F5F9)
                                                )
                                            }

                                            // Fat Progress Bar
                                            Column {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Text("Fat", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6D7B6C))
                                                    Text("${meal.fatGrams}g", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                                                }
                                                Spacer(modifier = Modifier.height(4.dp))
                                                LinearProgressIndicator(
                                                    progress = (meal.fatGrams / totalMacro).coerceIn(0.1f, 1f),
                                                    modifier = Modifier.fillMaxWidth().height(4.dp),
                                                    color = Color(0xFFFF8E4D),
                                                    backgroundColor = Color(0xFFF1F5F9)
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
}
