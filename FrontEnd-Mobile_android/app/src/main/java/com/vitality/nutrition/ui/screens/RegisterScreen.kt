package com.vitality.nutrition.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.vitality.nutrition.data.remote.dto.RegisterRequest
import com.vitality.nutrition.network.NetworkResult
import com.vitality.nutrition.ui.components.AppButton
import com.vitality.nutrition.ui.components.CommonCard

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit,
    onNavigateToLogin: () -> Unit,
    viewModel: RegisterViewModel = hiltViewModel()
) {
    val registerState by viewModel.registerState.collectAsState()
    val scrollState = rememberScrollState()

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var nameTouched by remember { mutableStateOf(false) }
    var emailTouched by remember { mutableStateOf(false) }
    var passwordTouched by remember { mutableStateOf(false) }

    val isNameValid = remember(name) {
        name.length in 3..20 && name.all { it.isLetterOrDigit() }
    }
    val isEmailValid = remember(email) {
        email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\$".toRegex())
    }
    val isPasswordValid = remember(password) {
        password.length >= 8 &&
                password.any { it.isUpperCase() } &&
                password.any { it.isLowerCase() } &&
                password.any { it.isDigit() } &&
                password.any { !it.isLetterOrDigit() }
    }

    var height by remember { mutableStateOf("170") }
    var weight by remember { mutableStateOf("70") }
    var age by remember { mutableStateOf("30") }
    var biologicalSex by remember { mutableStateOf("Male") }
    var activityLevel by remember { mutableStateOf("Moderate") }
    var targetGoal by remember { mutableStateOf("Maintain") }

    var hasDiabetes by remember { mutableStateOf(false) }
    var hasHypertension by remember { mutableStateOf(false) }
    var hasPeanutAllergy by remember { mutableStateOf(false) }
    var hasGlutenAllergy by remember { mutableStateOf(false) }

    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(registerState) {
        when (val state = registerState) {
            is NetworkResult.Success -> {
                errorMessage = null
                viewModel.clearState()
                onRegisterSuccess()
            }
            is NetworkResult.Error -> {
                errorMessage = state.message ?: "Registration failed. Try checking your parameters or network connection."
            }
            else -> {}
        }
    }

    Scaffold(
        backgroundColor = Color(0xFFF8F9FF)
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Create Profile",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF006E2F)
                    )
                    Text(
                        text = "Set up your wellness profile for dynamic AI calculations",
                        fontSize = 13.sp,
                        color = Color(0xFF6D7B6C)
                    )
                }

                CommonCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text("Personal Info", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0B1C30))

                        errorMessage?.let { msg ->
                            Text(msg, color = MaterialTheme.colors.error, fontSize = 13.sp)
                        }

                        OutlinedTextField(
                            value = name,
                            onValueChange = {
                                name = it
                                nameTouched = true
                            },
                            label = { Text("Full Name") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            colors = TextFieldDefaults.outlinedTextFieldColors(
                                focusedBorderColor = Color(0xFF006E2F), unfocusedBorderColor = Color(0xFFE2E8F0)
                            )
                        )

                        if (nameTouched && !isNameValid && name.isNotEmpty()) {
                            Text(
                                text = "Username must be 3–20 characters long and contain only letters and numbers.",
                                color = MaterialTheme.colors.error,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                            )
                        }

                        OutlinedTextField(
                            value = email,
                            onValueChange = {
                                email = it
                                emailTouched = true
                            },
                            label = { Text("Email Address") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            colors = TextFieldDefaults.outlinedTextFieldColors(
                                focusedBorderColor = Color(0xFF006E2F), unfocusedBorderColor = Color(0xFFE2E8F0)
                            )
                        )

                        if (emailTouched && !isEmailValid && email.isNotEmpty()) {
                            Text(
                                text = "Please enter a valid email address.",
                                color = MaterialTheme.colors.error,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                            )
                        }

                        OutlinedTextField(
                            value = password,
                            onValueChange = {
                                password = it
                                passwordTouched = true
                            },
                            label = { Text("Password") },
                            visualTransformation = PasswordVisualTransformation(),
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            colors = TextFieldDefaults.outlinedTextFieldColors(
                                focusedBorderColor = Color(0xFF006E2F), unfocusedBorderColor = Color(0xFFE2E8F0)
                            )
                        )

                        if (passwordTouched && !isPasswordValid && password.isNotEmpty()) {
                            Text(
                                text = "Password must contain at least 8 characters, including uppercase, lowercase, number, and special character.",
                                color = MaterialTheme.colors.error,
                                fontSize = 12.sp,
                                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
                            )
                        }

                        Divider(color = Color(0xFFEFF2F5))
                        Text("Physical Metrics", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0B1C30))

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            OutlinedTextField(
                                value = height,
                                onValueChange = { height = it },
                                label = { Text("Height (cm)") },
                                modifier = Modifier.weight(1f),
                                singleLine = true,
                                shape = RoundedCornerShape(16.dp),
                                colors = TextFieldDefaults.outlinedTextFieldColors(
                                    focusedBorderColor = Color(0xFF006E2F), unfocusedBorderColor = Color(0xFFE2E8F0)
                                )
                            )

                            OutlinedTextField(
                                value = weight,
                                onValueChange = { weight = it },
                                label = { Text("Weight (kg)") },
                                modifier = Modifier.weight(1f),
                                singleLine = true,
                                shape = RoundedCornerShape(16.dp),
                                colors = TextFieldDefaults.outlinedTextFieldColors(
                                    focusedBorderColor = Color(0xFF006E2F), unfocusedBorderColor = Color(0xFFE2E8F0)
                                )
                            )
                        }

                        OutlinedTextField(
                            value = age,
                            onValueChange = { age = it },
                            label = { Text("Age (years)") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            colors = TextFieldDefaults.outlinedTextFieldColors(
                                focusedBorderColor = Color(0xFF006E2F), unfocusedBorderColor = Color(0xFFE2E8F0)
                            )
                        )

                        // Biological Sex Selector
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(
                                selected = biologicalSex == "Male",
                                onClick = { biologicalSex = "Male" },
                                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF006E2F))
                            )
                            Text("Male", modifier = Modifier.padding(end = 16.dp))
                            RadioButton(
                                selected = biologicalSex == "Female",
                                onClick = { biologicalSex = "Female" },
                                colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF006E2F))
                            )
                            Text("Female")
                        }

                        // Clinical Profile
                        Divider(color = Color(0xFFEFF2F5))
                        Text("Conditions & Allergies", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0B1C30))

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = hasDiabetes,
                                onCheckedChange = { hasDiabetes = it },
                                colors = CheckboxDefaults.colors(checkedColor = Color(0xFF006E2F))
                            )
                            Text("Type-2 Diabetes", modifier = Modifier.padding(end = 16.dp))
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = hasHypertension,
                                onCheckedChange = { hasHypertension = it },
                                colors = CheckboxDefaults.colors(checkedColor = Color(0xFF006E2F))
                            )
                            Text("Hypertension")
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = hasPeanutAllergy,
                                onCheckedChange = { hasPeanutAllergy = it },
                                colors = CheckboxDefaults.colors(checkedColor = Color(0xFF006E2F))
                            )
                            Text("Peanuts Allergen", modifier = Modifier.padding(end = 16.dp))
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = hasGlutenAllergy,
                                onCheckedChange = { hasGlutenAllergy = it },
                                colors = CheckboxDefaults.colors(checkedColor = Color(0xFF006E2F))
                            )
                            Text("Gluten Allergen")
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        if (registerState is NetworkResult.Loading) {
                            CircularProgressIndicator(
                                color = Color(0xFF006E2F),
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )
                        } else {
                            AppButton(
                                text = "Create Account",
                                enabled = isNameValid && isEmailValid && isPasswordValid,
                                onClick = {
                                    if (name.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                                        val medical = mutableListOf<String>()
                                        if (hasDiabetes) medical.add("Type-2 Diabetes")
                                        if (hasHypertension) medical.add("Hypertension")

                                        val allergens = mutableListOf<String>()
                                        if (hasPeanutAllergy) allergens.add("Peanuts")
                                        if (hasGlutenAllergy) allergens.add("Gluten")

                                        viewModel.register(
                                            RegisterRequest(
                                                email = email.trim(),
                                                password = password,
                                                name = name,
                                                heightCm = height.toFloatOrNull(),
                                                weightKg = weight.toFloatOrNull(),
                                                ageYears = age.toIntOrNull(),
                                                biologicalSex = biologicalSex,
                                                activityLevel = activityLevel,
                                                targetGoal = targetGoal,
                                                medicalConditions = medical,
                                                allergens = allergens
                                            )
                                        )
                                    } else {
                                        errorMessage = "All Personal Info fields are required"
                                    }
                                }
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.padding(top = 16.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(text = "Already have an account? ", color = Color(0xFF6D7B6C), fontSize = 14.sp)
                    Text(
                        text = "Sign In",
                        color = Color(0xFF006E2F),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        modifier = Modifier.clickable { onNavigateToLogin() }
                    )
                }
            }
        }
    }
}
