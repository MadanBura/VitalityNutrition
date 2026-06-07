package com.vitality.nutrition.ui.screens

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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vitality.nutrition.domain.*
import com.vitality.nutrition.data.UserRepositoryImpl
import com.vitality.nutrition.data.NutritionRepositoryImpl
import com.vitality.nutrition.ui.components.CommonCard
import com.vitality.nutrition.ui.components.MacroRing
import com.vitality.nutrition.ui.components.WaterGlass
import com.vitality.nutrition.ui.theme.*
import dagger.hilt.android.lifecycle.HiltViewModel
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

data class HomeUiState(
    val isLoading: Boolean = false,
    val username: String = "Guest",
    val userMetrics: UserMetrics = UserMetrics(),
    val loggedMeals: List<Meal> = emptyList(),
    val macroPlan: MacroPlan = MacroPlan(2000, 100, 200, 65),
    val totalCaloriesConsumed: Int = 0,
    val totalProteinConsumed: Int = 0,
    val totalCarbsConsumed: Int = 0,
    val totalFatConsumed: Int = 0,
    val totalWaterConsumed: Int = 0,
    val activeWarnings: List<String> = emptyList()
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val nutritionRepository: NutritionRepository,
    private val calculateMacrosUseCase: CalculateMacrosUseCase,
    private val validateMealSafetyUseCase: ValidateMealSafetyUseCase
) : ViewModel() {

    init {
        viewModelScope.launch {
            if (userRepository is UserRepositoryImpl) {
                userRepository.refreshUserMetrics()
            }
            if (nutritionRepository is NutritionRepositoryImpl) {
                nutritionRepository.refreshMealLogs(LocalDate.now())
            }
        }
    }

    val uiState: StateFlow<HomeUiState> = combine(
        userRepository.getUserMetrics(),
        userRepository.getUsername(),
        nutritionRepository.getMealLogs(LocalDate.now()),
        nutritionRepository.getWaterLogs(LocalDate.now())
    ) { metrics, username, meals, waterLogs ->
        val macroPlan = calculateMacrosUseCase(metrics)

        val totalCalories = meals.sumOf { (it.calories * it.servingMultiplier).toInt() }
        val totalProtein = meals.sumOf { (it.proteinGrams * it.servingMultiplier).toInt() }
        val totalCarbs = meals.sumOf { (it.carbGrams * it.servingMultiplier).toInt() }
        val totalFat = meals.sumOf { (it.fatGrams * it.servingMultiplier).toInt() }
        val totalWater = waterLogs.sumOf { it.amountMl }

        // Evaluate dynamic warning threshold flags based on medical parameters
        val warnings = mutableListOf<String>()
        val hasDiabetes = metrics.medicalConditions.contains("Type-2 Diabetes")
        val hasHypertension = metrics.medicalConditions.contains("Hypertension")

        val dailySugarLimit = 40f
        val dailySodiumLimitMg = 2000f

        val estimatedSugar = totalCarbs * 0.4f
        val estimatedSodium = totalCalories * 0.5f

        if (hasDiabetes && estimatedSugar > (dailySugarLimit * 0.5f)) {
            warnings.add("Active Diabetic Sugar Alert: Today\'s sugars are near 50% limit!")
        }
        if (hasHypertension && estimatedSodium > (dailySodiumLimitMg * 0.5f)) {
            warnings.add("Active Sodium Warning: Estimated sodium intake is elevated today.")
        }

        HomeUiState(
            isLoading = false,
            username = username,
            userMetrics = metrics,
            loggedMeals = meals,
            macroPlan = macroPlan,
            totalCaloriesConsumed = totalCalories,
            totalProteinConsumed = totalProtein,
            totalCarbsConsumed = totalCarbs,
            totalFatConsumed = totalFat,
            totalWaterConsumed = totalWater,
            activeWarnings = warnings
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeUiState(isLoading = true)
    )

    fun deleteLoggedMeal(mealId: String) {
        viewModelScope.launch {
            nutritionRepository.deleteMeal(mealId)
        }
    }

    fun logMealDirectly(title: String, calories: Int, proteinGrams: Int, carbGrams: Int, fatGrams: Int, mealType: String = "Lunch") {
        viewModelScope.launch {
            val meal = Meal(
                id = java.util.UUID.randomUUID().toString(),
                title = title,
                calories = calories,
                proteinGrams = proteinGrams,
                carbGrams = carbGrams,
                fatGrams = fatGrams,
                date = LocalDate.now(),
                mealType = mealType
            )
            nutritionRepository.logMeal(meal)
        }
    }
}

// ==========================================
// COMPOSABLE SCREEN
// ==========================================

@Composable
fun HomeScreen(
    onNavigateToCalculator: () -> Unit,
    onNavigateToWaterTracker: () -> Unit,
    onNavigateToGroceryList: () -> Unit,
    onNavigateToCoachPortal: () -> Unit,
    onNavigateToFoodSearch: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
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
                        // User Profile Circle Avatar
                        Card(
                            shape = CircleShape,
                            border = BorderStroke(2.dp, PrimaryGreenContainer),
                            modifier = Modifier.size(40.dp),
                            elevation = 0.dp
                        ) {
                            androidx.compose.foundation.Image(
                                painter = coil.compose.rememberAsyncImagePainter(
                                    model = "https://lh3.googleusercontent.com/aida-public/AB6AXuAqvJcLvPQrQmIhhGqQN5cDxlmHBXF_UWLpwoBsfyhsTxQkXD7c9WgCwmYtETCxhertKMbChKlVy0ZUR4s1XkTAaWtkKFtQ9ewPeY6N4KlBujinn51xb0lePtmbeNC0Y-9F0e__yt14Ko4w74qS_aZFUNFQy8Xl14wq1wrUuWTgu14UBoChBA1dzTHeqqDLyaQ98PO6oDKkvOxUzZOin8p4sSliTfNB5qxgpEbauFD9J-AhD7veHyEHeA-nmgf5qV6vzlNq7LYDyq8"
                                ),
                                contentDescription = "User Avatar",
                                modifier = Modifier.fillMaxSize(),
                                contentScale = androidx.compose.ui.layout.ContentScale.Crop
                            )
                        }
                        Column {
                            Text(
                                text = "Good morning,",
                                style = MaterialTheme.typography.subtitle2,
                                color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
                            )
                            Text(
                                text = "${state.username} 👋",
                                style = MaterialTheme.typography.h6,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colors.onSurface
                            )
                        }
                    }
                },
                actions = {
                    IconButton(
                        onClick = onNavigateToCoachPortal,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colors.surface)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Alerts",
                            tint = MaterialTheme.colors.primary
                        )
                    }
                },
                backgroundColor = MaterialTheme.colors.background,
                contentColor = MaterialTheme.colors.onBackground,
                elevation = 0.dp
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToFoodSearch,
                backgroundColor = MaterialTheme.colors.primary,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Log Meal")
            }
        }
    ) { innerPadding ->
        if (state.isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = MaterialTheme.colors.primary)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colors.background)
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Dynamic Warning Banner
                if (state.activeWarnings.isNotEmpty()) {
                    items(state.activeWarnings) { alertMessage ->
                        Card(
                            backgroundColor = WarningColor.copy(alpha = 0.15f),
                            border = BorderStroke(1.dp, WarningColor),
                            shape = RoundedCornerShape(12.dp),
                            elevation = 0.dp
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = alertMessage,
                                    color = WarningColor,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }

                // 1. Hero Section: Today's Health Score
                item {
                    CommonCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Today's Health Score",
                                    style = MaterialTheme.typography.h5,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colors.onSurface
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "You're doing great! Your nutritional balance is optimal today.",
                                    style = MaterialTheme.typography.body2,
                                    color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Row(verticalAlignment = Alignment.Bottom) {
                                    Text(
                                        text = "88",
                                        style = MaterialTheme.typography.h3,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = MaterialTheme.colors.primary
                                    )
                                    Text(
                                        text = "/100",
                                        style = MaterialTheme.typography.h5,
                                        color = MaterialTheme.colors.onSurface.copy(alpha = 0.4f),
                                        modifier = Modifier.padding(bottom = 6.dp, start = 4.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            // Circular radial score indicator
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.size(100.dp)
                            ) {
                                Canvas(modifier = Modifier.fillMaxSize()) {
                                    val strokePx = 8.dp.toPx()
                                    val radius = (size.minDimension - strokePx) / 2f
                                    drawCircle(
                                        color = Color(0xFFE5EEFF),
                                        radius = radius,
                                        style = Stroke(width = strokePx)
                                    )
                                    drawArc(
                                        color = PrimaryGreen,
                                        startAngle = -90f,
                                        sweepAngle = 0.88f * 360f,
                                        useCenter = false,
                                        topLeft = Offset(strokePx / 2f, strokePx / 2f),
                                        size = Size(radius * 2f, radius * 2f),
                                        style = Stroke(width = strokePx, cap = StrokeCap.Round)
                                    )
                                }
                                Text(
                                    text = "88%",
                                    style = MaterialTheme.typography.h6,
                                    fontWeight = FontWeight.Bold,
                                    color = PrimaryGreen
                                )
                            }
                        }
                    }
                }

                // 2. Daily Nutrition (Three separate cards for Calories, Protein, Water)
                item {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Daily Nutrition",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.h6,
                            color = MaterialTheme.colors.onSurface
                        )
                        
                        val calProgress = if (state.macroPlan.calories > 0) state.totalCaloriesConsumed.toFloat() / state.macroPlan.calories.toFloat() else 0f
                        NutritionSummaryCard(
                            progress = calProgress,
                            emoji = "🔥",
                            label = "Calories",
                            value = "${state.totalCaloriesConsumed} / ${state.macroPlan.calories} kcal",
                            progressColor = PrimaryGreenContainer
                        )

                        val protProgress = if (state.macroPlan.proteinGrams > 0) state.totalProteinConsumed.toFloat() / state.macroPlan.proteinGrams.toFloat() else 0f
                        NutritionSummaryCard(
                            progress = protProgress,
                            emoji = "💪",
                            label = "Protein",
                            value = "${state.totalProteinConsumed}g / ${state.macroPlan.proteinGrams}g",
                            progressColor = SecondaryBlue
                        )

                        val waterProgress = state.totalWaterConsumed.toFloat() / 2500f
                        NutritionSummaryCard(
                            progress = waterProgress,
                            emoji = "💧",
                            label = "Water",
                            value = "${String.format("%.1f", state.totalWaterConsumed / 1000f)}L / 2.5L",
                            progressColor = SecondaryBlueContainer,
                            modifier = Modifier.clickable { onNavigateToWaterTracker() }
                        )
                    }
                }

                // Quick Navigation Column Actions
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = onNavigateToCalculator,
                            modifier = Modifier.weight(1f).height(48.dp),
                            shape = RoundedCornerShape(24.dp),
                            colors = ButtonDefaults.buttonColors(backgroundColor = MaterialTheme.colors.surface, contentColor = MaterialTheme.colors.onSurface),
                            border = BorderStroke(1.dp, Color(0xFFF1F5F9))
                        ) {
                            Text("BMR Calculator", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = onNavigateToGroceryList,
                            modifier = Modifier.weight(1f).height(48.dp),
                            shape = RoundedCornerShape(24.dp),
                            colors = ButtonDefaults.buttonColors(backgroundColor = MaterialTheme.colors.surface, contentColor = MaterialTheme.colors.onSurface),
                            border = BorderStroke(1.dp, Color(0xFFF1F5F9))
                        ) {
                            Text("Grocery List", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // 3. AI Recommendation Card
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = "AI Smart Recommendation",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.h6,
                            color = MaterialTheme.colors.onSurface
                        )

                        CommonCard(
                            modifier = Modifier.fillMaxWidth(),
                            border = BorderStroke(
                                width = 2.dp,
                                brush = Brush.linearGradient(
                                    colors = listOf(PrimaryGreen, SecondaryBlueContainer, AccentOrangeContainer)
                                )
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(24.dp),
                                verticalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                // Recipe Image
                                Card(
                                    shape = RoundedCornerShape(20.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(180.dp),
                                    elevation = 0.dp
                                ) {
                                    androidx.compose.foundation.Image(
                                        painter = coil.compose.rememberAsyncImagePainter(
                                            model = "https://lh3.googleusercontent.com/aida-public/AB6AXuAJDIVx51U_vaxKRutLdGl0KgbVtVmHgZ1Jyv8jELidwIt86YwIRbMg7yz2FZ0NAo3AT-C8Q91pkhYPjui3pKUHj1nXw3Hu74lJua1qr7GVB_-tdOUCFDsJ7Lc6LIhV7o8JYGqNS26OzAj9T90LKywit1XdFAGdw6j4cmbjqUhCJPUg0LrplAoVEu3snP1JcG87__Jl7DllnTUFRTwd9yj8c9phhGN-hzuGOZimEqIDPV4xsqJAl9GEGUH2SACyD3X_92Uz36GkRaw"
                                        ),
                                        contentDescription = "AI Choice Salad",
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = androidx.compose.ui.layout.ContentScale.Crop
                                    )
                                }

                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    // Sparkles Badge
                                    Row(
                                        modifier = Modifier
                                            .clip(CircleShape)
                                            .background(PrimaryGreen.copy(alpha = 0.1f))
                                            .padding(horizontal = 12.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text("✨", fontSize = 12.sp)
                                        Text(
                                            text = "AI SMART CHOICE",
                                            style = MaterialTheme.typography.subtitle2.copy(
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            ),
                                            color = PrimaryGreen
                                        )
                                    }

                                    Text(
                                        text = "High Protein Mediterranean Lunch",
                                        style = MaterialTheme.typography.h6,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colors.onSurface
                                    )

                                    Text(
                                        text = "Based on your weight loss goal and low protein intake this morning, I recommend a Quinoa & Chickpea bowl. It's rich in fiber and provides 28g of protein.",
                                        style = MaterialTheme.typography.body2,
                                        color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
                                    )
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Button(
                                        onClick = {
                                            viewModel.logMealDirectly("Quinoa & Chickpea Bowl", 480, 28, 65, 12, "Lunch")
                                        },
                                        shape = CircleShape,
                                        colors = ButtonDefaults.buttonColors(backgroundColor = PrimaryGreen, contentColor = Color.White),
                                        modifier = Modifier.weight(1f).height(48.dp)
                                    ) {
                                        Text("Add to Plan", fontWeight = FontWeight.Bold)
                                    }

                                    Button(
                                        onClick = onNavigateToFoodSearch,
                                        shape = CircleShape,
                                        colors = ButtonDefaults.buttonColors(backgroundColor = MaterialTheme.colors.surface, contentColor = MaterialTheme.colors.onSurface),
                                        border = BorderStroke(1.dp, Color(0xFFF1F5F9)),
                                        modifier = Modifier.weight(1f).height(48.dp)
                                    ) {
                                        Text("See Recipes", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }

                // 4. Meal Timeline Section
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Today's Timeline",
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.h6,
                            color = MaterialTheme.colors.onSurface
                        )
                        TextButton(onClick = onNavigateToFoodSearch) {
                            Text("Edit Day", color = PrimaryGreen, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Timeline Card Items
                item {
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        val slots = listOf(
                            Triple("Breakfast", "☀️", "Breakfast (Pending)"),
                            Triple("Lunch", "🍱", "Lunch (Pending)"),
                            Triple("Dinner", "🍣", "Dinner (Pending)"),
                            Triple("Snack", "🍪", "Snack (Pending)")
                        )

                        slots.forEach { (slotType, emoji, pendingTitle) ->
                            val correspondingMeal = state.loggedMeals.firstOrNull { it.mealType.equals(slotType, ignoreCase = true) }
                            if (correspondingMeal != null) {
                                TimelineItem(
                                    iconEmoji = emoji,
                                    title = correspondingMeal.title,
                                    timeText = "Logged",
                                    subText = "${correspondingMeal.calories} kcal",
                                    macrosText = "Protein ${correspondingMeal.proteinGrams}g | Carbs ${correspondingMeal.carbGrams}g | Fat ${correspondingMeal.fatGrams}g"
                                )
                            } else {
                                TimelineItem(
                                    iconEmoji = emoji,
                                    title = pendingTitle,
                                    timeText = "Upcoming",
                                    subText = "Log your $slotType to track progress",
                                    isPending = true,
                                    onLogClick = onNavigateToFoodSearch
                                )
                            }
                        }
                    }
                }

                item {
                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }
    }
}

@Composable
fun NutritionSummaryCard(
    progress: Float,
    emoji: String,
    label: String,
    value: String,
    progressColor: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        backgroundColor = MaterialTheme.colors.surface,
        border = BorderStroke(1.dp, Color(0xFFF1F5F9)),
        elevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(56.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val strokePx = 5.dp.toPx()
                    val radius = (size.minDimension - strokePx) / 2f
                    drawCircle(
                        color = Color(0xFFE5EEFF),
                        radius = radius,
                        style = Stroke(width = strokePx)
                    )
                    drawArc(
                        color = progressColor,
                        startAngle = -90f,
                        sweepAngle = progress.coerceIn(0f, 1f) * 360f,
                        useCenter = false,
                        topLeft = Offset(strokePx / 2f, strokePx / 2f),
                        size = Size(radius * 2f, radius * 2f),
                        style = Stroke(width = strokePx, cap = StrokeCap.Round)
                    )
                }
                Text(text = emoji, fontSize = 20.sp)
            }
            Column {
                Text(
                    text = label.uppercase(),
                    style = MaterialTheme.typography.subtitle2.copy(
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    ),
                    color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.h6,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colors.onSurface
                )
            }
        }
    }
}

@Composable
fun TimelineItem(
    iconEmoji: String,
    title: String,
    timeText: String,
    subText: String,
    imageModel: String? = null,
    macrosText: String? = null,
    isPending: Boolean = false,
    isPlanned: Boolean = false,
    onLogClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .alpha(if (isPlanned) 0.6f else 1f),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Timeline indicator (vertical line and circle icon)
        Box(
            modifier = Modifier
                .width(48.dp)
                .fillMaxHeight(),
            contentAlignment = Alignment.TopCenter
        ) {
            // Vertical line
            Canvas(modifier = Modifier.fillMaxHeight().width(3.dp)) {
                drawLine(
                    color = Color(0xFFE5EEFF),
                    start = Offset(size.width / 2f, 0f),
                    end = Offset(size.width / 2f, size.height),
                    strokeWidth = 3.dp.toPx()
                )
            }
            // Circle icon slot
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(if (isPending) PrimaryGreenContainer else Color.White)
                    .border(
                        width = 4.dp,
                        color = Color(0xFFF8F9FF),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = iconEmoji,
                    fontSize = 16.sp,
                    color = if (isPending) Color.White else Color.Unspecified
                )
            }
        }

        // Card Content
        Card(
            modifier = Modifier.weight(1f).padding(bottom = 16.dp),
            shape = RoundedCornerShape(24.dp),
            backgroundColor = Color.White,
            border = BorderStroke(
                width = if (isPending) 2.dp else 1.dp,
                color = if (isPending) PrimaryGreenContainer.copy(alpha = 0.4f) else Color(0xFFF1F5F9)
            ),
            elevation = 2.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (imageModel != null) {
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.size(64.dp),
                        elevation = 0.dp
                    ) {
                        androidx.compose.foundation.Image(
                            painter = coil.compose.rememberAsyncImagePainter(model = imageModel),
                            contentDescription = title,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = androidx.compose.ui.layout.ContentScale.Crop
                        )
                    }
                } else if (isPending) {
                    // Log Lunch Dotted Action Box
                    Box(
                        modifier = Modifier
                            .size(64.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color(0xFFF8F9FF))
                            .border(
                                width = 1.dp,
                                color = Color(0xFFBCCBB9),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .clickable { onLogClick?.invoke() },
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text("➕", fontSize = 16.sp)
                            Text("LOG", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6D7B6C))
                        }
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Text(
                            text = title,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.subtitle1,
                            color = if (isPending) PrimaryGreen else MaterialTheme.colors.onSurface
                        )
                        Text(
                            text = timeText,
                            style = MaterialTheme.typography.caption,
                            color = if (isPending) PrimaryGreen else MaterialTheme.colors.onSurface.copy(alpha = 0.4f)
                        )
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subText,
                        style = MaterialTheme.typography.body2,
                        color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f)
                    )
                    if (macrosText != null) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = macrosText,
                            style = MaterialTheme.typography.caption.copy(fontSize = 11.sp),
                            color = MaterialTheme.colors.onSurface.copy(alpha = 0.5f)
                        )
                    }
                }
            }
        }
    }
}
