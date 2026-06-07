package com.vitality.nutrition.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import com.vitality.nutrition.ui.components.AppButton
import com.vitality.nutrition.ui.components.CommonCard
import com.vitality.nutrition.ui.theme.PrimaryGreen
import com.vitality.nutrition.ui.theme.SecondaryBlue
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

// ==========================================
// VIEWMODEL
// ==========================================

data class WeightLog(
    val date: String,
    val weight: Float
)

data class ProgressUiState(
    val weightLogs: List<WeightLog> = listOf(
        WeightLog("Week 1", 76.5f),
        WeightLog("Week 2", 76.1f),
        WeightLog("Week 3", 75.8f),
        WeightLog("Week 4", 75.0f),
        WeightLog("Today", 74.2f)
    )
)

@HiltViewModel
class ProgressViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(ProgressUiState())
    val uiState: StateFlow<ProgressUiState> = _uiState.asStateFlow()

    fun addWeightLog(weight: Float, day: String) {
        val current = _uiState.value.weightLogs.toMutableList()
        current.add(WeightLog(day, weight))
        _uiState.value = ProgressUiState(weightLogs = current.takeLast(5))
    }
}

// ==========================================
// COMPOSABLE SCREEN
// ==========================================

@Composable
fun ProgressTrackingScreen(
    viewModel: ProgressViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()

    var newWeightInput by remember { mutableStateOf("") }
    var selectDayInput by remember { mutableStateOf("Today") }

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
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.Start
        ) {
            // Goal Progress Header
            Column(modifier = Modifier.padding(top = 16.dp)) {
                Text(
                    text = "Goal Progress",
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    color = Color(0xFF0B1C30)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "You're 85% of the way to your monthly milestone. Keep it up!",
                    fontSize = 14.sp,
                    color = Color(0xFF6D7B6C)
                )
            }

            // Weight Tracking Card (Curved Line Chart)
            CommonCard {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("Current Weight", fontSize = 11.sp, color = Color(0xFF6D7B6C), fontWeight = FontWeight.Bold)
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text("74.2", fontSize = 32.sp, fontWeight = FontWeight.Black, color = Color(0xFF006E2F))
                                Text("kg", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6D7B6C), modifier = Modifier.padding(bottom = 4.dp, start = 2.dp))
                            }
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text("Target", fontSize = 11.sp, color = Color(0xFF6D7B6C), fontWeight = FontWeight.Bold)
                            Row(verticalAlignment = Alignment.Bottom) {
                                Text("70.0", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                                Text("kg", fontSize = 13.sp, color = Color(0xFF6D7B6C), modifier = Modifier.padding(bottom = 2.dp, start = 2.dp))
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Line chart Canvas
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(160.dp)
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val width = size.width
                            val height = size.height

                            val points = listOf(
                                Offset(0f, height * 0.8f),
                                Offset(width * 0.25f, height * 0.6f),
                                Offset(width * 0.5f, height * 0.5f),
                                Offset(width * 0.75f, height * 0.45f),
                                Offset(width, height * 0.3f)
                            )

                            // Draw gradient under path
                            val gradientPath = Path().apply {
                                moveTo(points[0].x, points[0].y)
                                quadraticBezierTo(points[0].x + width * 0.12f, points[0].y - height * 0.1f, points[1].x, points[1].y)
                                quadraticBezierTo(points[1].x + width * 0.12f, points[1].y - height * 0.05f, points[2].x, points[2].y)
                                quadraticBezierTo(points[2].x + width * 0.12f, points[2].y - height * 0.02f, points[3].x, points[3].y)
                                quadraticBezierTo(points[3].x + width * 0.12f, points[3].y - height * 0.08f, points[4].x, points[4].y)
                                lineTo(width, height)
                                lineTo(0f, height)
                                close()
                            }

                            drawPath(
                                path = gradientPath,
                                brush = Brush.verticalGradient(
                                    colors = listOf(Color(0xFF22C55E).copy(alpha = 0.3f), Color.Transparent),
                                    startY = height * 0.2f,
                                    endY = height
                                )
                            )

                            // Draw Line path
                            val path = Path().apply {
                                moveTo(points[0].x, points[0].y)
                                quadraticBezierTo(points[0].x + width * 0.12f, points[0].y - height * 0.1f, points[1].x, points[1].y)
                                quadraticBezierTo(points[1].x + width * 0.12f, points[1].y - height * 0.05f, points[2].x, points[2].y)
                                quadraticBezierTo(points[2].x + width * 0.12f, points[2].y - height * 0.02f, points[3].x, points[3].y)
                                quadraticBezierTo(points[3].x + width * 0.12f, points[3].y - height * 0.08f, points[4].x, points[4].y)
                            }

                            drawPath(
                                path = path,
                                brush = Brush.horizontalGradient(
                                    colors = listOf(Color(0xFF22C55E), Color(0xFF39B8FD))
                                ),
                                style = Stroke(width = 8f, cap = StrokeCap.Round)
                            )

                            // Nodes
                            points.forEachIndexed { index, pt ->
                                val isToday = index == points.lastIndex
                                drawCircle(
                                    color = if (isToday) Color(0xFF39B8FD) else Color(0xFF006E2F),
                                    radius = if (isToday) 14f else 8f,
                                    center = pt
                                )
                                drawCircle(
                                    color = Color.White,
                                    radius = if (isToday) 6f else 4f,
                                    center = pt
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Labels Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        listOf("Week 1", "Week 2", "Week 3", "Week 4", "Today").forEach { day ->
                            Text(
                                text = day,
                                fontSize = 11.sp,
                                fontWeight = if (day == "Today") FontWeight.Bold else FontWeight.Medium,
                                color = if (day == "Today") Color(0xFF006E2F) else Color(0xFF6D7B6C)
                            )
                        }
                    }
                }
            }

            // Stats highlights row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Weight Change Card
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(24.dp),
                    backgroundColor = Color(0xFF22C55E).copy(alpha = 0.08f),
                    border = BorderStroke(1.dp, Color(0xFF22C55E).copy(alpha = 0.15f)),
                    elevation = 0.dp
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Weight Change", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF006E2F))
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("📉", fontSize = 18.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("-2.8 kg", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF006E2F))
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text("Last 30 days", fontSize = 11.sp, color = Color(0xFF006E2F).copy(alpha = 0.7f))
                    }
                }

                // Daily Avg Cal Card
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(24.dp),
                    backgroundColor = Color(0xFF006591).copy(alpha = 0.08f),
                    border = BorderStroke(1.dp, Color(0xFF006591).copy(alpha = 0.15f)),
                    elevation = 0.dp
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Daily Avg Cal", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF006591))
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🍽", fontSize = 18.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("1,940", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF006591))
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text("94% within goal", fontSize = 11.sp, color = Color(0xFF006591).copy(alpha = 0.7f))
                    }
                }
            }

            // Weekly adherence section
            CommonCard {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Weekly Adherence",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = Color(0xFF0B1C30)
                        )
                        Text(
                            text = "This Week ▾",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF6D7B6C)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        val days = listOf("M", "T", "W", "T", "F", "S", "S")
                        val adherenceScale = listOf(0.85f, 0.95f, 0.7f, 1.0f, 0.9f, 0.4f, 0.6f)

                        days.forEachIndexed { idx, day ->
                            val scale = adherenceScale[idx]
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight(),
                                verticalArrangement = Arrangement.Bottom,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth()
                                        .padding(horizontal = 6.dp)
                                        .background(Color(0xFFE5EEFF), RoundedCornerShape(8.dp)),
                                    contentAlignment = Alignment.BottomCenter
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .fillMaxHeight(scale)
                                            .background(Color(0xFF22C55E), RoundedCornerShape(8.dp))
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = day, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6D7B6C))
                            }
                        }
                    }
                }
            }

            // Macro Adherence Section (Circular arcs)
            CommonCard {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Macro Adherence",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = Color(0xFF0B1C30),
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        val macros = listOf(
                            Triple("Protein", 0.8f, Color(0xFF22C55E)),
                            Triple("Carbs", 0.9f, Color(0xFF39B8FD)),
                            Triple("Fats", 0.6f, Color(0xFFFF8E4D))
                        )

                        macros.forEach { (label, progress, color) ->
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.weight(1f)
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.size(72.dp)
                                ) {
                                    Canvas(modifier = Modifier.fillMaxSize()) {
                                        val strokeW = 6.dp.toPx()
                                        val radius = (size.minDimension - strokeW) / 2f
                                        drawCircle(
                                            color = Color(0xFFF1F5F9),
                                            radius = radius,
                                            style = Stroke(width = strokeW)
                                        )
                                        drawArc(
                                            color = color,
                                            startAngle = -90f,
                                            sweepAngle = progress * 360f,
                                            useCenter = false,
                                            style = Stroke(width = strokeW, cap = StrokeCap.Round)
                                        )
                                    }
                                    Text(
                                        text = "${(progress * 100).toInt()}%",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0B1C30)
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = label, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0B1C30))
                            }
                        }
                    }
                }
            }

            // Weight Log Entry inputs
            CommonCard {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("Add Weight Entry", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0B1C30))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = newWeightInput,
                            onValueChange = { newWeightInput = it },
                            placeholder = { Text("e.g. 74.5") },
                            label = { Text("Weight (kg)") },
                            modifier = Modifier.weight(1.5f),
                            singleLine = true
                        )

                        OutlinedTextField(
                            value = selectDayInput,
                            onValueChange = { selectDayInput = it },
                            placeholder = { Text("Today") },
                            label = { Text("Day") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }

                    AppButton(
                        text = "Log Entry",
                        onClick = {
                            newWeightInput.toFloatOrNull()?.let { w ->
                                viewModel.addWeightLog(w, selectDayInput)
                                newWeightInput = ""
                            }
                        }
                    )
                }
            }

            // Achievements section
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Achievements",
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = Color(0xFF0B1C30)
                    )
                    Text(
                        text = "View All",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF006E2F),
                        modifier = Modifier.clickable { }
                    )
                }

                // Grid list of achievements
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(bottom = 24.dp)
                ) {
                    val achievements = listOf(
                        Pair("🔥 7 Day Streak", "Unlocked 2 days ago"),
                        Pair("💧 Hydration Master", "In Progress (4/5)"),
                        Pair("🛡 Goal Achieved", "Weight Milestone 1"),
                        Pair("🏆 Plate Professional", "50 Meals Logged")
                    )

                    achievements.chunked(2).forEach { rowItems ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            rowItems.forEach { (title, subtitle) ->
                                Card(
                                    modifier = Modifier.weight(1f),
                                    shape = RoundedCornerShape(24.dp),
                                    backgroundColor = Color.White,
                                    border = BorderStroke(1.dp, Color(0xFFF1F5F9)),
                                    elevation = 1.dp
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color(0xFF0B1C30))
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(subtitle, fontSize = 11.sp, color = Color(0xFF6D7B6C))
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
