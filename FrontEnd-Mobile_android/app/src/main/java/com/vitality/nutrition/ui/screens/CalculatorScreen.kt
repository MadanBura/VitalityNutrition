package com.vitality.nutrition.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vitality.nutrition.domain.*
import com.vitality.nutrition.ui.components.AppButton
import com.vitality.nutrition.ui.components.CommonCard
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val calculateMacrosUseCase: CalculateMacrosUseCase
) : ViewModel() {

    private val _metricsState = MutableStateFlow(UserMetrics())
    val metricsState: StateFlow<UserMetrics> = _metricsState.asStateFlow()

    private val _calculatedPlan = MutableStateFlow<MacroPlan?>(null)
    val calculatedPlan: StateFlow<MacroPlan?> = _calculatedPlan.asStateFlow()

    init {
        viewModelScope.launch {
            userRepository.getUserMetrics().collect {
                _metricsState.value = it
                _calculatedPlan.value = calculateMacrosUseCase(it)
            }
        }
    }

    fun updateMetrics(metrics: UserMetrics) {
        _metricsState.value = metrics
        _calculatedPlan.value = calculateMacrosUseCase(metrics)
    }

    fun saveMetrics() {
        viewModelScope.launch {
            userRepository.saveUserMetrics(_metricsState.value)
        }
    }
}

@Composable
fun Material2Chip(
    selected: Boolean,
    onClick: () -> Unit,
    label: String
) {
    Surface(
        color = if (selected) Color(0xFF006E2F) else Color(0xFFEFF4FF),
        contentColor = if (selected) Color.White else Color(0xFF6D7B6C),
        shape = RoundedCornerShape(20.dp),
        border = if (selected) null else BorderStroke(1.dp, Color(0xFFE2E8F0)),
        modifier = Modifier
            .clickable { onClick() }
            .clip(RoundedCornerShape(20.dp))
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )
    }
}

@Composable
fun CalculatorScreen(
    onNavigateBack: () -> Unit,
    viewModel: CalculatorViewModel = hiltViewModel()
) {
    val metrics by viewModel.metricsState.collectAsState()
    val calculatedPlan by viewModel.calculatedPlan.collectAsState()

    var heightInput by remember(metrics.heightCm) { mutableStateOf(metrics.heightCm.toString()) }
    var weightInput by remember(metrics.weightKg) { mutableStateOf(metrics.weightKg.toString()) }
    var ageInput by remember(metrics.ageYears) { mutableStateOf(metrics.ageYears.toString()) }

    var selectedSex by remember(metrics.biologicalSex) { mutableStateOf(metrics.biologicalSex) }
    var selectedActivity by remember(metrics.activityLevel) { mutableStateOf(metrics.activityLevel) }
    var selectedGoal by remember(metrics.targetGoal) { mutableStateOf(metrics.targetGoal) }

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
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Column(modifier = Modifier.padding(top = 16.dp)) {
                Text(
                    text = "BMR & Macros Calculator",
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = Color(0xFF0B1C30)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Enter your current metrics below to calculate calorie and macro recommendations.",
                    fontSize = 14.sp,
                    color = Color(0xFF6D7B6C)
                )
            }

            // Sex Selection
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Biological Sex", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF0B1C30))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier
                            .clickable {
                                selectedSex = "Male"
                                viewModel.updateMetrics(metrics.copy(biologicalSex = "Male"))
                            }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedSex == "Male",
                            onClick = {
                                selectedSex = "Male"
                                viewModel.updateMetrics(metrics.copy(biologicalSex = "Male"))
                            },
                            colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF006E2F))
                        )
                        Text("Male", modifier = Modifier.padding(start = 8.dp), fontSize = 15.sp, color = Color(0xFF0B1C30))
                    }
                    Row(
                        modifier = Modifier
                            .clickable {
                                selectedSex = "Female"
                                viewModel.updateMetrics(metrics.copy(biologicalSex = "Female"))
                            }
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = selectedSex == "Female",
                            onClick = {
                                selectedSex = "Female"
                                viewModel.updateMetrics(metrics.copy(biologicalSex = "Female"))
                            },
                            colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF006E2F))
                        )
                        Text("Female", modifier = Modifier.padding(start = 8.dp), fontSize = 15.sp, color = Color(0xFF0B1C30))
                    }
                }
            }

            // Numeric inputs height & weight
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = heightInput,
                    onValueChange = {
                        heightInput = it
                        it.toFloatOrNull()?.let { h ->
                            viewModel.updateMetrics(metrics.copy(heightCm = h))
                        }
                    },
                    label = { Text("Height (cm)") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor = Color(0xFF006E2F),
                        unfocusedBorderColor = Color(0xFFE2E8F0),
                        focusedLabelColor = Color(0xFF006E2F),
                        unfocusedLabelColor = Color(0xFF6D7B6C)
                    )
                )

                OutlinedTextField(
                    value = weightInput,
                    onValueChange = {
                        weightInput = it
                        it.toFloatOrNull()?.let { w ->
                            viewModel.updateMetrics(metrics.copy(weightKg = w))
                        }
                    },
                    label = { Text("Weight (kg)") },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedBorderColor = Color(0xFF006E2F),
                        unfocusedBorderColor = Color(0xFFE2E8F0),
                        focusedLabelColor = Color(0xFF006E2F),
                        unfocusedLabelColor = Color(0xFF6D7B6C)
                    )
                )
            }

            // Age input
            OutlinedTextField(
                value = ageInput,
                onValueChange = {
                    ageInput = it
                    it.toIntOrNull()?.let { a ->
                        viewModel.updateMetrics(metrics.copy(ageYears = a))
                    }
                },
                label = { Text("Age (years)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    focusedBorderColor = Color(0xFF006E2F),
                    unfocusedBorderColor = Color(0xFFE2E8F0),
                    focusedLabelColor = Color(0xFF006E2F),
                    unfocusedLabelColor = Color(0xFF6D7B6C)
                )
            )

            // Activity level Selection
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Activity Level", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF0B1C30))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Sedentary", "Moderate", "Active").forEach { act ->
                        Material2Chip(
                            selected = selectedActivity == act,
                            onClick = {
                                selectedActivity = act
                                viewModel.updateMetrics(metrics.copy(activityLevel = act))
                            },
                            label = act
                        )
                    }
                }
            }

            // Goal Selection
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Target Goal", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF0B1C30))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Weight Loss", "Maintain", "Weight Gain").forEach { goal ->
                        Material2Chip(
                            selected = selectedGoal == goal,
                            onClick = {
                                selectedGoal = goal
                                viewModel.updateMetrics(metrics.copy(targetGoal = goal))
                            },
                            label = goal
                        )
                    }
                }
            }

            // Output Calculations Card
            calculatedPlan?.let { plan ->
                CommonCard {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = "Estimated Daily Targets",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF006E2F)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("Calories", fontSize = 11.sp, color = Color(0xFF6D7B6C))
                                Text("${plan.calories} kcal", fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color(0xFF0B1C30))
                            }
                            Column {
                                Text("Protein", fontSize = 11.sp, color = Color(0xFF6D7B6C))
                                Text("${plan.proteinGrams}g", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                            }
                            Column {
                                Text("Carbs", fontSize = 11.sp, color = Color(0xFF6D7B6C))
                                Text("${plan.carbGrams}g", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                            }
                            Column {
                                Text("Fat", fontSize = 11.sp, color = Color(0xFF6D7B6C))
                                Text("${plan.fatGrams}g", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                            }
                        }
                    }
                }
            }

            AppButton(
                text = "Apply Calculations & Save",
                onClick = {
                    viewModel.saveMetrics()
                    onNavigateBack()
                }
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
