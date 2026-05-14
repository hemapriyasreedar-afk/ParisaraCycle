package com.example.parisaracycle.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.parisaracycle.ui.components.EcoButton
import com.example.parisaracycle.ui.components.EcoTextField
import com.example.parisaracycle.ui.theme.BackgroundLight
import com.example.parisaracycle.ui.theme.PrimaryGreen
import com.example.parisaracycle.viewmodel.AuthViewModel
import kotlinx.coroutines.delay

@Composable
fun OTPVerificationScreen(navController: NavController, phoneNumber: String, viewModel: AuthViewModel = hiltViewModel()) {
    var otpCode by remember { mutableStateOf("") }
    var timer by remember { mutableStateOf(60) }
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        while (timer > 0) {
            delay(1000)
            timer--
        }
    }

    LaunchedEffect(error) {
        error?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearError()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundLight)
                .padding(padding)
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Verify OTP",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Demo Mode: Enter 123456",
                color = PrimaryGreen,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Code sent to \$phoneNumber",
                color = MaterialTheme.colorScheme.outline,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(48.dp))

            EcoTextField(
                value = otpCode,
                onValueChange = { if (it.length <= 6) otpCode = it },
                label = "6-Digit OTP",
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            EcoButton(
                text = "Verify & Login",
                isLoading = isLoading,
                onClick = {
                    if (otpCode.length == 6) {
                        viewModel.verifyOtp(otpCode) {
                            navController.navigate("home") {
                                popUpTo("login") { inclusive = true }
                            }
                        }
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            if (timer > 0) {
                Text(text = "Resend OTP in \${timer}s", color = MaterialTheme.colorScheme.outline)
            } else {
                TextButton(onClick = { /* Implement resend logic in VM */ }) {
                    Text("Resend OTP", color = PrimaryGreen, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
