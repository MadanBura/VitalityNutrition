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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Send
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
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

// ==========================================
// VIEWMODEL
// ==========================================

@HiltViewModel
class CoachViewModel @Inject constructor(
    private val coachRepository: CoachRepository
) : ViewModel() {

    val uiState: StateFlow<CoachPortalState> = coachRepository.getCoachPortalState()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = CoachPortalState()
        )

    fun toggleConnection(isConnected: Boolean) {
        viewModelScope.launch {
            coachRepository.updateConnectionStatus(isConnected)
        }
    }

    fun togglePermissions(hasPermission: Boolean) {
        viewModelScope.launch {
            coachRepository.updateWritePermission(hasPermission)
        }
    }

    fun sendMessage(messageText: String) {
        viewModelScope.launch {
            val note = CoachNote(
                id = System.currentTimeMillis().toString(),
                author = "Client",
                message = messageText,
                timestamp = "Just Now"
            )
            coachRepository.addCoachNote(note)
        }
    }
}

// ==========================================
// COMPOSABLE SCREEN
// ==========================================

@Composable
fun CoachPortalScreen(
    onNavigateBack: () -> Unit,
    viewModel: CoachViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    var messageInput by remember { mutableStateOf("") }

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
                verticalArrangement = Arrangement.spacedBy(20.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {
                // Coach Profile Header card
                item {
                    CommonCard {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                // Coach Avatar circle
                                Box(
                                    modifier = Modifier
                                        .size(64.dp)
                                        .clip(CircleShape)
                                        .background(Color(0xFFEFF4FF)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text("👩‍⚕️", fontSize = 32.sp)
                                }

                                Column(modifier = Modifier.weight(1f)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = state.dietitianName.ifEmpty { "Dr. Sarah Jenkins" },
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 18.sp,
                                            color = Color(0xFF0B1C30)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("✓", color = Color(0xFF006E2F), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    }
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "Precision Nutrition Specialist",
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium,
                                        color = Color(0xFF006591)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Helping high-achievers optimize metabolic health through AI-driven nutrition and behavioral coaching. Linked to your profile for 14 weeks.",
                                fontSize = 13.sp,
                                color = Color(0xFF3D4A3D)
                            )
                            Spacer(modifier = Modifier.height(16.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("⏱ Next Check-in: Tomorrow, 9:00 AM", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6D7B6C))
                                Text("⭐ 4.9/5 Rating", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6D7B6C))
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Button(
                                    onClick = {},
                                    modifier = Modifier.weight(1f).height(40.dp),
                                    shape = RoundedCornerShape(20.dp),
                                    colors = ButtonDefaults.buttonColors(backgroundColor = Color(0xFF006E2F), contentColor = Color.White)
                                ) {
                                    Text("Book Session", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                                Button(
                                    onClick = { viewModel.toggleConnection(!state.isConnected) },
                                    modifier = Modifier.weight(1f).height(40.dp),
                                    shape = RoundedCornerShape(20.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        backgroundColor = if (state.isConnected) Color(0xFFEFF4FF) else Color(0xFF006591),
                                        contentColor = if (state.isConnected) Color(0xFF6D7B6C) else Color.White
                                    )
                                ) {
                                    Text(if (state.isConnected) "Disconnect" else "Connect", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }

                // Shared Metrics Bento Row
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val metrics = listOf(
                            Triple("Meal Plans", "Live", Color(0xFF006E2F)),
                            Triple("Reports", "Updated", Color(0xFF006591)),
                            Triple("Progress", "Active", Color(0xFF9D4300))
                        )

                        metrics.forEach { (title, subtitle, color) ->
                            Card(
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(24.dp),
                                backgroundColor = Color.White,
                                border = BorderStroke(1.dp, Color(0xFFF1F5F9)),
                                elevation = 1.dp
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = if (title == "Meal Plans") "🥗" else if (title == "Reports") "📊" else "📈",
                                            fontSize = 18.sp
                                        )
                                        Text(
                                            text = subtitle,
                                            fontSize = 9.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = color
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(text = title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color(0xFF0B1C30))
                                }
                            }
                        }
                    }
                }

                // Direct Messaging Chat Console
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(320.dp)
                            .background(Color.White, RoundedCornerShape(24.dp))
                            .border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(24.dp))
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Direct Messaging",
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = Color(0xFF0B1C30),
                            modifier = Modifier.padding(bottom = 12.dp)
                        )

                        // Message bubble logs list
                        Box(modifier = Modifier.weight(1f)) {
                            val notesList = state.dietitianNotes.ifEmpty {
                                listOf(
                                    CoachNote("1", "Coach", "Hi Alex! I reviewed your glucose spikes from yesterday's lunch. Let's try adding more fiber to your pre-workout meal.", "10:45 AM"),
                                    CoachNote("2", "Client", "The salad was great, much more stable energy levels throughout the afternoon.", "11:02 AM")
                                )
                            }

                            LazyColumn(
                                verticalArrangement = Arrangement.spacedBy(12.dp),
                                modifier = Modifier.fillMaxSize()
                            ) {
                                items(notesList) { note ->
                                    val isMe = note.author.lowercase() == "client"
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = if (isMe) Arrangement.End else Arrangement.Start
                                    ) {
                                        Card(
                                            shape = RoundedCornerShape(
                                                topStart = 16.dp, topEnd = 16.dp,
                                                bottomStart = if (isMe) 16.dp else 0.dp,
                                                bottomEnd = if (isMe) 0.dp else 16.dp
                                            ),
                                            backgroundColor = if (isMe) Color(0xFF006E2F) else Color(0xFFF1F5F9),
                                            elevation = 0.dp
                                        ) {
                                            Column(modifier = Modifier.padding(12.dp)) {
                                                Text(
                                                    text = note.message,
                                                    fontSize = 13.sp,
                                                    color = if (isMe) Color.White else Color(0xFF0B1C30)
                                                )
                                                Spacer(modifier = Modifier.height(2.dp))
                                                Text(
                                                    text = note.timestamp,
                                                    fontSize = 9.sp,
                                                    color = if (isMe) Color.White.copy(alpha = 0.7f) else Color.Gray,
                                                    modifier = Modifier.align(Alignment.End)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        // Send input bar
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFF8F9FF), RoundedCornerShape(24.dp))
                                .padding(horizontal = 12.dp, vertical = 6.dp)
                        ) {
                            TextField(
                                value = messageInput,
                                onValueChange = { messageInput = it },
                                placeholder = { Text("Message Dr. Sarah...", fontSize = 13.sp) },
                                modifier = Modifier.weight(1f),
                                colors = TextFieldDefaults.textFieldColors(
                                    backgroundColor = Color.Transparent,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent
                                ),
                                singleLine = true
                            )

                            IconButton(
                                onClick = {
                                    if (messageInput.trim().isNotEmpty()) {
                                        viewModel.sendMessage(messageInput)
                                        messageInput = ""
                                    }
                                }
                            ) {
                                Icon(Icons.Default.Send, contentDescription = "Send", tint = Color(0xFF006E2F))
                            }
                        }
                    }
                }

                // Coach's Focus Guidelines
                item {
                    CommonCard {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.padding(bottom = 16.dp)
                            ) {
                                Text("💡", fontSize = 18.sp)
                                Text(
                                    text = "Coach's Focus",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = Color(0xFF0B1C30)
                                )
                            }

                            val focuses = listOf(
                                Pair("Protein Loading", "Increase protein by 20g on gym days to support recovery."),
                                Pair("Hydration Target", "Aim for 3.5L daily this week. Add electrolytes post-workout."),
                                Pair("Sleep Protocol", "Maintain a 10 PM wind-down with zero blue light.")
                            )

                            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                focuses.forEach { (title, desc) ->
                                    Row(
                                        verticalAlignment = Alignment.Top,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(32.dp)
                                                .background(Color(0xFFE2F3E9), RoundedCornerShape(8.dp)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = if (title.contains("Protein")) "🏋️" else if (title.contains("Hydration")) "💧" else "🛌",
                                                fontSize = 14.sp
                                            )
                                        }

                                        Column {
                                            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp, color = Color(0xFF0B1C30))
                                            Text(desc, fontSize = 12.sp, color = Color(0xFF6D7B6C))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // AI Sync Insight (Oura ring sync card)
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 24.dp),
                        shape = RoundedCornerShape(24.dp),
                        backgroundColor = Color.White,
                        border = BorderStroke(2.dp, Color(0xFF39B8FD).copy(alpha = 0.3f)),
                        elevation = 2.dp
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text("✨", fontSize = 16.sp)
                                    Text(
                                        text = "AI Sync",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp,
                                        color = Color(0xFF006591)
                                    )
                                }

                                Text(
                                    text = "ACTIVE ANALYSIS",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF6D7B6C),
                                    letterSpacing = 1.sp
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = "\"I've cross-referenced Dr. Sarah's feedback with your Oura Ring data. Your heart rate variability suggests you're ready for high intensity today despite the dietary adjustment.\"",
                                fontSize = 12.sp,
                                color = Color(0xFF0B1C30)
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Button(
                                onClick = {},
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    backgroundColor = Color(0xFFEFF4FF),
                                    contentColor = Color(0xFF006591)
                                )
                            ) {
                                Text("Apply Macros", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}
