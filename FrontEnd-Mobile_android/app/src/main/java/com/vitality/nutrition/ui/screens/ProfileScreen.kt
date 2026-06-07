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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vitality.nutrition.domain.*
import com.vitality.nutrition.data.AuthRepository
import com.vitality.nutrition.data.UserRepositoryImpl
import com.vitality.nutrition.ui.components.AppButton
import com.vitality.nutrition.ui.components.CommonCard
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Locale
import javax.inject.Inject

// ==========================================
// VIEWMODEL
// ==========================================

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userRepository: UserRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    init {
        viewModelScope.launch {
            if (userRepository is UserRepositoryImpl) {
                userRepository.refreshUserMetrics()
            }
        }
    }

    val userMetrics: StateFlow<UserMetrics> = userRepository.getUserMetrics()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = UserMetrics()
        )

    fun saveMetrics(metrics: UserMetrics) {
        viewModelScope.launch {
            userRepository.saveUserMetrics(metrics)
        }
    }

    fun logout(onComplete: () -> Unit) {
        viewModelScope.launch {
            authRepository.logout()
            onComplete()
        }
    }
}

// ==========================================
// COMPOSABLE SCREEN
// ==========================================

@Composable
fun ProfileScreen(
    onLogoutComplete: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val metrics by viewModel.userMetrics.collectAsState()
    val scrollState = rememberScrollState()

    var showEditDialog by remember { mutableStateOf(false) }
    var editField by remember { mutableStateOf("") }
    var editValue by remember { mutableStateOf("") }

    // Toggleable preferences list
    val dietaryPreferences = listOf("High Protein", "Keto", "Low Carb", "Vegan", "Paleo", "Intermittent Fasting")
    var selectedPreferences by remember { mutableStateOf(setOf("High Protein", "Low Carb")) }

    // Allergies and conditions states
    val activeAllergens = remember(metrics.allergens) { mutableStateListOf<String>().apply { addAll(metrics.allergens.ifEmpty { listOf("Nuts", "Dairy") }) } }
    val activeConditions = remember(metrics.medicalConditions) { mutableStateListOf<String>().apply { addAll(metrics.medicalConditions.ifEmpty { listOf("Hypertension") }) } }

    var selectedGoal by remember(metrics.targetGoal) { mutableStateOf(metrics.targetGoal.ifEmpty { "Weight Loss" }) }
    var activityLevel by remember(metrics.activityLevel) { mutableStateOf(metrics.activityLevel.ifEmpty { "Moderate" }) }

    var heightVal by remember(metrics.heightCm) { mutableStateOf(metrics.heightCm) }
    var weightVal by remember(metrics.weightKg) { mutableStateOf(metrics.weightKg) }
    var ageVal by remember(metrics.ageYears) { mutableStateOf(metrics.ageYears) }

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
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Profile Header Section
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Health Profile",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp,
                        color = Color(0xFF0B1C30)
                    )
                    Text(
                        text = "Personalized metrics and dietary configuration",
                        fontSize = 14.sp,
                        color = Color(0xFF6D7B6C)
                    )
                }

                Card(
                    modifier = Modifier.clickable { },
                    shape = RoundedCornerShape(20.dp),
                    backgroundColor = Color(0xFF006E2F),
                    elevation = 2.dp
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text("🔄", fontSize = 12.sp)
                        Text(
                            text = "Sync Health",
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            color = Color.White
                        )
                    }
                }
            }

            // Personal Metrics Bento Grid (Grid of 6 items)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                val bmi = String.format(Locale.US, "%.1f", weightVal / ((heightVal / 100) * (heightVal / 100)))

                val items = listOf(
                    listOf(
                        Triple("Age", "${ageVal}", "🎂"),
                        Triple("Height", "${heightVal.toInt()}cm", "📏")
                    ),
                    listOf(
                        Triple("Weight", "${weightVal.toInt()}kg", "⚖️"),
                        Triple("BMI", bmi, "⚡")
                    ),
                    listOf(
                        Triple("Body Fat", "20%", "💪"),
                        Triple("Activity", activityLevel, "🏃")
                    )
                )

                items.forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        rowItems.forEach { (label, value, icon) ->
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable {
                                        editField = label
                                        editValue = when (label) {
                                            "Age" -> ageVal.toString()
                                            "Height" -> heightVal.toString()
                                            "Weight" -> weightVal.toString()
                                            "Activity" -> activityLevel
                                            else -> ""
                                        }
                                        if (editValue.isNotEmpty()) {
                                            showEditDialog = true
                                        }
                                    },
                                shape = RoundedCornerShape(24.dp),
                                backgroundColor = Color.White,
                                border = BorderStroke(
                                    1.dp,
                                    if (label == "Weight") Color(0xFF006E2F) else Color(0xFFF1F5F9)
                                ),
                                elevation = 1.dp
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Text(icon, fontSize = 20.sp)
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = label.uppercase(),
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF6D7B6C),
                                        letterSpacing = 1.sp
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = value,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color(0xFF0B1C30)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Primary Wellness Goal Selection
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("🎯", fontSize = 18.sp)
                    Text(
                        text = "Primary Wellness Goal",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF0B1C30)
                    )
                }

                val goals = listOf(
                    Triple("Weight Loss", "Caloric deficit with high nutrient density focus.", "📉"),
                    Triple("Muscle Gain", "Protein-forward surplus for optimal recovery.", "🏋️"),
                    Triple("Better Health", "Longevity and metabolic balance focus.", "🍃")
                )

                goals.forEach { (title, desc, icon) ->
                    val isSel = selectedGoal == title
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { selectedGoal = title },
                        shape = RoundedCornerShape(24.dp),
                        backgroundColor = Color.White,
                        border = BorderStroke(
                            2.dp,
                            if (isSel) Color(0xFF22C55E) else Color(0xFFF1F5F9)
                        ),
                        elevation = 1.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(icon, fontSize = 24.sp)
                                Column {
                                    Text(
                                        text = title,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp,
                                        color = Color(0xFF0B1C30)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = desc,
                                        fontSize = 13.sp,
                                        color = Color(0xFF6D7B6C)
                                    )
                                }
                            }

                            if (isSel) {
                                Box(
                                    modifier = Modifier
                                        .size(24.dp)
                                        .background(Color(0xFF006E2F), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("✓", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }
                            }
                        }
                    }
                }
            }

            // Dietary Preferences
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("🥗", fontSize = 18.sp)
                    Text(
                        text = "Dietary Preferences",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF0B1C30)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Render wrap preference chips
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        dietaryPreferences.chunked(3).forEach { chunk ->
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                chunk.forEach { pref ->
                                    val isSel = selectedPreferences.contains(pref)
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(20.dp))
                                            .background(if (isSel) Color(0xFF006E2F) else Color(0xFFEFF4FF))
                                            .clickable {
                                                selectedPreferences = if (isSel) {
                                                    selectedPreferences - pref
                                                } else {
                                                    selectedPreferences + pref
                                                }
                                            }
                                            .padding(horizontal = 14.dp, vertical = 8.dp)
                                    ) {
                                        Text(
                                            text = pref,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = if (isSel) Color.White else Color(0xFF6D7B6C)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Clinical & Allergies Section
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("🏥", fontSize = 18.sp)
                    Text(
                        text = "Clinical & Allergies",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF0B1C30)
                    )
                }

                CommonCard {
                    Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        // Conditions
                        Column {
                            Text("Conditions", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6D7B6C), letterSpacing = 1.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                activeConditions.forEach { condition ->
                                    Box(
                                        modifier = Modifier
                                            .background(Color(0xFFFF8E4D).copy(alpha = 0.15f), RoundedCornerShape(12.dp))
                                            .padding(horizontal = 12.dp, vertical = 6.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(condition, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF9D4300))
                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = "Remove",
                                                tint = Color(0xFF9D4300),
                                                modifier = Modifier
                                                    .size(14.dp)
                                                    .clickable { activeConditions.remove(condition) }
                                            )
                                        }
                                    }
                                }

                                Box(
                                    modifier = Modifier
                                        .border(1.dp, Color(0xFFBCCBB9), RoundedCornerShape(12.dp))
                                        .clickable { activeConditions.add("Diabetes") }
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(Icons.Default.Add, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(12.dp))
                                        Text("Add Condition", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                    }
                                }
                            }
                        }

                        // Allergies
                        Column {
                            Text("Allergies", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6D7B6C), letterSpacing = 1.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                activeAllergens.forEach { allergen ->
                                    Box(
                                        modifier = Modifier
                                            .background(Color(0xFFBA1A1A).copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                                            .padding(horizontal = 12.dp, vertical = 6.dp)
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(allergen, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFFBA1A1A))
                                            Icon(
                                                imageVector = Icons.Default.Close,
                                                contentDescription = "Remove",
                                                tint = Color(0xFFBA1A1A),
                                                modifier = Modifier
                                                    .size(14.dp)
                                                    .clickable { activeAllergens.remove(allergen) }
                                            )
                                        }
                                    }
                                }

                                Box(
                                    modifier = Modifier
                                        .border(1.dp, Color(0xFFBCCBB9), RoundedCornerShape(12.dp))
                                        .clickable { activeAllergens.add("Soy") }
                                        .padding(horizontal = 12.dp, vertical = 6.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(Icons.Default.Add, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(12.dp))
                                        Text("Add Allergy", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // AI Coach suggestion card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                backgroundColor = Color.White,
                border = BorderStroke(2.dp, Color(0xFF006E2F).copy(alpha = 0.2f)),
                elevation = 2.dp
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .background(Color(0xFFE2F3E9), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("🧠", fontSize = 20.sp)
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "AI Coach Suggestion",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color(0xFF006E2F)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "\"Based on your BMI of  and hypertension, I've adjusted your sodium limits and prioritized potassium-rich 'Keto' meals for this week's planner.\"",
                            fontSize = 12.sp,
                            color = Color(0xFF3D4A3D)
                        )
                    }

                    Button(
                        onClick = { },
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            backgroundColor = Color(0xFF006591),
                            contentColor = Color.White
                        )
                    ) {
                        Text("View Plan", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Save Action Button
            AppButton(
                text = "Save Profile Information",
                onClick = {
                    val updatedMetrics = metrics.copy(
                        heightCm = heightVal,
                        weightKg = weightVal,
                        ageYears = ageVal,
                        targetGoal = selectedGoal,
                        activityLevel = activityLevel,
                        allergens = activeAllergens.toList(),
                        medicalConditions = activeConditions.toList()
                    )
                    viewModel.saveMetrics(updatedMetrics)
                }
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedButton(
                onClick = {
                    viewModel.logout(onLogoutComplete)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(25.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color(0xFFBA1A1A)
                ),
                border = BorderStroke(1.dp, Color(0xFFBA1A1A))
            ) {
                Text("Sign Out", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }

    // Edit metrics dialog helper
    if (showEditDialog) {
        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            title = { Text("Update $editField", fontWeight = FontWeight.Bold) },
            text = {
                OutlinedTextField(
                    value = editValue,
                    onValueChange = { editValue = it },
                    label = { Text("Enter new value") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        when (editField) {
                            "Age" -> editValue.toIntOrNull()?.let { ageVal = it }
                            "Height" -> editValue.toFloatOrNull()?.let { heightVal = it }
                            "Weight" -> editValue.toFloatOrNull()?.let { weightVal = it }
                            "Activity" -> activityLevel = editValue
                        }
                        showEditDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF006E2F))
                ) {
                    Text("Save", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
