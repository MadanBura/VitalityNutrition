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
import com.vitality.nutrition.network.NetworkResult
import com.vitality.nutrition.ui.components.AppButton
import com.vitality.nutrition.ui.components.CommonCard

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onNavigateToRegister: () -> Unit,
    viewModel: LoginViewModel = hiltViewModel()
) {
    val loginState by viewModel.loginState.collectAsState()
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var emailTouched by remember { mutableStateOf(false) }
    var passwordTouched by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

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

    LaunchedEffect(loginState) {
        when (val state = loginState) {
            is NetworkResult.Success -> {
                errorMessage = null
                viewModel.clearState()
                onLoginSuccess()
            }
            is NetworkResult.Error -> {
                errorMessage = state.message ?: "Authentication failed. Please check your credentials."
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
                .verticalScroll(rememberScrollState()),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                // Branding Header
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "NutriMind AI",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF006E2F)
                    )
                    Text(
                        text = "Your personalized smart nutrition companion",
                        fontSize = 14.sp,
                        color = Color(0xFF6D7B6C)
                    )
                }

                CommonCard {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Login to your Account",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0B1C30)
                        )

                        errorMessage?.let { msg ->
                            Text(
                                text = msg,
                                color = MaterialTheme.colors.error,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        // Email Field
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
                                focusedBorderColor = Color(0xFF006E2F),
                                unfocusedBorderColor = Color(0xFFE2E8F0),
                                focusedLabelColor = Color(0xFF006E2F),
                                unfocusedLabelColor = Color(0xFF6D7B6C)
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

                        // Password Field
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
                                focusedBorderColor = Color(0xFF006E2F),
                                unfocusedBorderColor = Color(0xFFE2E8F0),
                                focusedLabelColor = Color(0xFF006E2F),
                                unfocusedLabelColor = Color(0xFF6D7B6C)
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

                        Spacer(modifier = Modifier.height(8.dp))

                        if (loginState is NetworkResult.Loading) {
                            CircularProgressIndicator(
                                color = Color(0xFF006E2F),
                                modifier = Modifier.align(Alignment.CenterHorizontally)
                            )
                        } else {
                            AppButton(
                                text = "Sign In",
                                enabled = isEmailValid && isPasswordValid,
                                onClick = {
                                    if (email.isNotEmpty() && password.isNotEmpty()) {
                                        viewModel.login(email.trim(), password)
                                    } else {
                                        errorMessage = "Email and Password cannot be empty"
                                    }
                                }
                            )
                        }
                    }
                }

                // Register Navigation trigger
                Row(
                    modifier = Modifier.padding(top = 16.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(text = "Don't have an account? ", color = Color(0xFF6D7B6C), fontSize = 14.sp)
                    Text(
                        text = "Sign Up",
                        color = Color(0xFF006E2F),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        modifier = Modifier.clickable { onNavigateToRegister() }
                    )
                }
            }
        }
    }
}
