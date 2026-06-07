package com.vitality.nutrition.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Warning
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vitality.nutrition.domain.*
import com.vitality.nutrition.data.toMeal
import com.vitality.nutrition.ui.components.AppButton
import com.vitality.nutrition.ui.components.CommonCard
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.util.UUID
import com.vitality.nutrition.network.ApiService
import javax.inject.Inject

// ==========================================
// VIEWMODEL
// ==========================================

data class FoodSearchUiState(
    val isLoading: Boolean = false,
    val query: String = "",
    val searchResults: List<Meal> = emptyList(),
    val activeSafetyAlerts: List<SafetyAlert> = emptyList(),
    val isScanning: Boolean = false,
    val userMetrics: UserMetrics = UserMetrics(),
    val recentMeals: List<Meal> = emptyList()
)

@HiltViewModel
class FoodSearchViewModel @Inject constructor(
    private val nutritionRepository: NutritionRepository,
    private val userRepository: UserRepository,
    private val validateMealSafetyUseCase: ValidateMealSafetyUseCase,
    private val apiService: ApiService
) : ViewModel() {

    private val _uiState = MutableStateFlow(FoodSearchUiState())
    val uiState: StateFlow<FoodSearchUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            userRepository.getUserMetrics().collect {
                _uiState.value = _uiState.value.copy(userMetrics = it)
            }
        }
        viewModelScope.launch {
            // Fetch actual logged meals dynamically for recent logs section
            nutritionRepository.getMealLogs(LocalDate.now()).collect { meals ->
                _uiState.value = _uiState.value.copy(recentMeals = meals)
            }
        }
    }

    fun searchFood(query: String) {
        _uiState.value = _uiState.value.copy(query = query, isLoading = true)
        viewModelScope.launch {
            val results = nutritionRepository.searchFoodDatabase(query)
            _uiState.value = _uiState.value.copy(searchResults = results, isLoading = false)
        }
    }

    fun startBarcodeScan() {
        _uiState.value = _uiState.value.copy(isScanning = true)
        viewModelScope.launch {
            try {
                delay(800)
                val barcode = "1234567890" // Simulated scanned barcode (Avocado Toast)
                val foodDto = apiService.scanBarcode(barcode)
                val scannedMeal = foodDto.toMeal()
                _uiState.value = _uiState.value.copy(
                    searchResults = listOf(scannedMeal),
                    isScanning = false,
                    query = "Scanned Barcode: $barcode"
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    searchResults = emptyList(),
                    isScanning = false,
                    query = "Scan Failed"
                )
            }
        }
    }

    fun logSearchedMeal(meal: Meal, grams: Float, mealType: String, onLogged: () -> Unit) {
        viewModelScope.launch {
            val scaleFactor = grams / 100f
            val scaledMeal = meal.copy(
                id = UUID.randomUUID().toString(),
                calories = (meal.calories * scaleFactor).toInt(),
                proteinGrams = (meal.proteinGrams * scaleFactor).toInt(),
                carbGrams = (meal.carbGrams * scaleFactor).toInt(),
                fatGrams = (meal.fatGrams * scaleFactor).toInt(),
                mealType = mealType,
                date = LocalDate.now(),
                ingredients = meal.ingredients.map { it.copy(amountGrams = it.amountGrams * scaleFactor) }
            )

            val alerts = validateMealSafetyUseCase(scaledMeal, _uiState.value.userMetrics)
            val blockAlerts = alerts.filterIsInstance<SafetyAlert.BlockAlert>()

            if (blockAlerts.isNotEmpty()) {
                _uiState.value = _uiState.value.copy(activeSafetyAlerts = alerts)
            } else {
                nutritionRepository.logMeal(scaledMeal)
                if (alerts.isNotEmpty()) {
                    _uiState.value = _uiState.value.copy(activeSafetyAlerts = alerts)
                } else {
                    onLogged()
                }
            }
        }
    }

    fun dismissAlerts() {
        _uiState.value = _uiState.value.copy(activeSafetyAlerts = emptyList())
    }
}

// ==========================================
// COMPOSABLE SCREEN
// ==========================================

@Composable
fun FoodSearchScreen(
    onNavigateBack: () -> Unit,
    viewModel: FoodSearchViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    var selectedMealForLogging by remember { mutableStateOf<Meal?>(null) }
    var inputGrams by remember { mutableStateOf("100") }
    var selectedMealType by remember { mutableStateOf("Breakfast") }

    val isInputGramsValid = remember(inputGrams) {
        val floatVal = inputGrams.toFloatOrNull()
        floatVal != null && floatVal > 0f
    }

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
            // Search Input bar
            OutlinedTextField(
                value = state.query,
                onValueChange = { viewModel.searchFood(it) },
                placeholder = { Text("Search 1,000,000+ foods") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF6D7B6C)) },
                trailingIcon = {
                    Row(modifier = Modifier.padding(end = 8.dp)) {
                        Text(
                            text = "📷",
                            fontSize = 18.sp,
                            modifier = Modifier
                                .clickable { viewModel.startBarcodeScan() }
                                .padding(8.dp)
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    focusedBorderColor = Color(0xFF006591),
                    unfocusedBorderColor = Color(0xFFBCCBB9)
                )
            )

            // Dynamic view based on query status
            if (state.query.isEmpty()) {
                // Show Stitch Macros Donut and Recent Logs
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    // Macro donut card
                    item {
                        CommonCard {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.size(160.dp)
                                ) {
                                    // Simulated macro segments circle
                                    Canvas(modifier = Modifier.fillMaxSize()) {
                                        val strokeW = 12.dp.toPx()
                                        val radius = (size.minDimension - strokeW) / 2f
                                        // Draw base track
                                        drawCircle(
                                            color = Color(0xFFF1F5F9),
                                            radius = radius,
                                            style = Stroke(width = strokeW)
                                        )
                                        // Segment 1: Protein (30%, Green)
                                        drawArc(
                                            color = Color(0xFF22C55E),
                                            startAngle = -90f,
                                            sweepAngle = 0.3f * 360f,
                                            useCenter = false,
                                            style = Stroke(width = strokeW, cap = StrokeCap.Round)
                                        )
                                        // Segment 2: Carbs (45%, Orange)
                                        drawArc(
                                            color = Color(0xFFFF8E4D),
                                            startAngle = 18f,
                                            sweepAngle = 0.45f * 360f,
                                            useCenter = false,
                                            style = Stroke(width = strokeW, cap = StrokeCap.Round)
                                        )
                                        // Segment 3: Fats (25%, Blue)
                                        drawArc(
                                            color = Color(0xFF39B8FD),
                                            startAngle = 180f,
                                            sweepAngle = 0.25f * 360f,
                                            useCenter = false,
                                            style = Stroke(width = strokeW, cap = StrokeCap.Round)
                                        )
                                    }

                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = "1,840",
                                            fontSize = 32.sp,
                                            fontWeight = FontWeight.Black,
                                            color = Color(0xFF0B1C30)
                                        )
                                        Text(
                                            text = "kcal left",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF6D7B6C),
                                            letterSpacing = 1.sp
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(16.dp))

                                // Labels
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    listOf(
                                        Triple("Protein", "112g", Color(0xFF22C55E)),
                                        Triple("Carbs", "168g", Color(0xFFFF8E4D)),
                                        Triple("Fats", "42g", Color(0xFF39B8FD))
                                    ).forEach { (label, amt, color) ->
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Box(
                                                modifier = Modifier
                                                    .size(8.dp)
                                                    .background(color, CircleShape)
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Column {
                                                Text(label, fontSize = 11.sp, color = Color(0xFF6D7B6C))
                                                Text(amt, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Micronutrients progress sliders
                    item {
                        CommonCard {
                            Column(modifier = Modifier.padding(20.dp)) {
                                Text(
                                    text = "Micronutrients",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = Color(0xFF0B1C30),
                                    modifier = Modifier.padding(bottom = 16.dp)
                                )

                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    // Fiber
                                    Column {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text("Fiber", fontSize = 13.sp, color = Color(0xFF6D7B6C))
                                            Text("22g / 30g", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        LinearProgressIndicator(
                                            progress = 22f / 30f,
                                            modifier = Modifier.fillMaxWidth().height(4.dp),
                                            color = Color(0xFF006E2F),
                                            backgroundColor = Color(0xFFF1F5F9)
                                        )
                                    }

                                    // Sugar
                                    Column {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text("Sugar", fontSize = 13.sp, color = Color(0xFF6D7B6C))
                                            Text("12g / 45g", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        LinearProgressIndicator(
                                            progress = 12f / 45f,
                                            modifier = Modifier.fillMaxWidth().height(4.dp),
                                            color = Color(0xFF9D4300),
                                            backgroundColor = Color(0xFFF1F5F9)
                                        )
                                    }

                                    // Sodium
                                    Column {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Text("Sodium", fontSize = 13.sp, color = Color(0xFF6D7B6C))
                                            Text("1,200mg / 2,300mg", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        LinearProgressIndicator(
                                            progress = 1200f / 2300f,
                                            modifier = Modifier.fillMaxWidth().height(4.dp),
                                            color = Color(0xFF006591),
                                            backgroundColor = Color(0xFFF1F5F9)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Recent logs
                    if (state.recentMeals.isNotEmpty()) {
                        item {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Text(
                                    text = "Recent Log",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = Color(0xFF0B1C30)
                                )

                                state.recentMeals.forEach { meal ->
                                    val icon = when (meal.mealType.lowercase()) {
                                        "breakfast" -> "🥑"
                                        "lunch" -> "🥗"
                                        "dinner" -> "🍣"
                                        else -> "🍪"
                                    }
                                    CommonCard {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(14.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                                            ) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(44.dp)
                                                        .background(Color(0xFFF1F5F9), RoundedCornerShape(8.dp)),
                                                    contentAlignment = Alignment.Center
                                                ) {
                                                    Text(icon, fontSize = 24.sp)
                                                }

                                                Column {
                                                    Text(meal.title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF0B1C30))
                                                    Text("${meal.mealType} • ${meal.calories} kcal", fontSize = 12.sp, color = Color(0xFF6D7B6C))
                                                }
                                            }

                                            Box(
                                                modifier = Modifier
                                                    .size(36.dp)
                                                    .background(Color(0xFFE2F3E9), CircleShape)
                                                    .clickable {
                                                        val m = meal.copy(
                                                            id = UUID.randomUUID().toString(),
                                                            date = LocalDate.now()
                                                        )
                                                        viewModel.logSearchedMeal(m, 100f, m.mealType) {
                                                            onNavigateBack()
                                                        }
                                                    },
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text("+", color = Color(0xFF006E2F), fontWeight = FontWeight.Bold, fontSize = 18.sp)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                // Show search results / scanning overlay
                if (state.isScanning) {
                    Box(modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
                        CommonCard {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text("Simulating Barcode Camera View...", fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.height(16.dp))

                                CircularProgressIndicator(color = Color(0xFF006E2F))
                            }
                        }
                    }
                }

                if (state.isLoading) {
                    Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color(0xFF006E2F))
                    }
                } else {
                    if (state.searchResults.isEmpty()) {
                        Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                            Text("No food results found.", color = Color.Gray)
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            contentPadding = PaddingValues(vertical = 12.dp)
                        ) {
                            items(state.searchResults) { food ->
                                CommonCard(
                                    onClick = { selectedMealForLogging = food }
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(food.title, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                                            Text(
                                                text = "${food.calories} kcal per 100g",
                                                color = Color(0xFF6D7B6C),
                                                fontSize = 12.sp
                                            )
                                        }
                                        Text("P: ${food.proteinGrams}g | C: ${food.carbGrams}g", fontSize = 11.sp, color = Color(0xFF6D7B6C))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Serving Size & Category Logger modal
    selectedMealForLogging?.let { food ->
        AlertDialog(
            onDismissRequest = { selectedMealForLogging = null },
            title = { Text("Log: ${food.title}", fontWeight = FontWeight.Bold) },
            text = {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = inputGrams,
                        onValueChange = { inputGrams = it },
                        label = { Text("Weight (grams)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        isError = !isInputGramsValid
                    )

                    if (!isInputGramsValid) {
                        Text(
                            text = "Weight must be a positive number.",
                            color = MaterialTheme.colors.error,
                            fontSize = 12.sp,
                            modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Meal Category", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("Breakfast", "Lunch", "Dinner", "Snack").forEach { type ->
                                val isSel = selectedMealType == type
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (isSel) Color(0xFF006E2F) else Color(0xFFEFF4FF))
                                        .clickable { selectedMealType = type }
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Text(type, color = if (isSel) Color.White else Color(0xFF6D7B6C), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val grams = inputGrams.toFloatOrNull() ?: 100f
                        viewModel.logSearchedMeal(food, grams, selectedMealType) {
                            selectedMealForLogging = null
                            onNavigateBack()
                        }
                    },
                    enabled = isInputGramsValid,
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = Color(0xFF006E2F),
                        disabledBackgroundColor = Color(0xFFE2E8F0)
                    )
                ) {
                    Text("Add Log", color = if (isInputGramsValid) Color.White else Color(0xFF6D7B6C))
                }
            },
            dismissButton = {
                TextButton(onClick = { selectedMealForLogging = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    // Allergen Alert Dialog blocker
    if (state.activeSafetyAlerts.isNotEmpty()) {
        val hasBlocker = state.activeSafetyAlerts.any { it is SafetyAlert.BlockAlert }

        AlertDialog(
            onDismissRequest = { viewModel.dismissAlerts() },
            title = {
                Text(
                    text = if (hasBlocker) "ALLERGEN BLOCK ACTIVATED" else "DIETARY SAFETY WARNING",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFBA1A1A)
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    state.activeSafetyAlerts.forEach { alert ->
                        val text = when (alert) {
                            is SafetyAlert.BlockAlert -> alert.message
                            is SafetyAlert.WarningAlert -> alert.message
                        }
                        Text(text = text, fontSize = 13.sp)
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.dismissAlerts()
                        if (!hasBlocker) {
                            selectedMealForLogging = null
                            onNavigateBack()
                        }
                    },
                    colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF006E2F))
                ) {
                    Text("Acknowledge", color = Color.White)
                }
            }
        )
    }
}
