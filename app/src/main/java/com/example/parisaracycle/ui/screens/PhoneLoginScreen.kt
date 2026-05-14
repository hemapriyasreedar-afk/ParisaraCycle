package com.example.parisaracycle.ui.screens

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.parisaracycle.ui.components.EcoButton
import com.example.parisaracycle.ui.components.EcoTextField
import com.example.parisaracycle.ui.theme.BackgroundLight
import com.example.parisaracycle.ui.theme.PrimaryGreen
import com.example.parisaracycle.viewmodel.AuthViewModel

@Composable
fun PhoneLoginScreen(navController: NavController, viewModel: AuthViewModel = hiltViewModel()) {
    var phoneNumber by remember { mutableStateOf("") }
    val isLoading by viewModel.isLoading.collectAsState()
    val isOtpSent by viewModel.isOtpSent.collectAsState()
    val error by viewModel.error.collectAsState()
    
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(isOtpSent) {
        if (isOtpSent) {
            navController.navigate("otp_verify/\$phoneNumber")
            viewModel.resetPhoneAuthState()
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
                text = "Phone Login",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = PrimaryGreen
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Demo Mode: Use any number", color = MaterialTheme.colorScheme.outline)
            Text(text = "OTP for testing: 123456", color = PrimaryGreen, fontWeight = FontWeight.SemiBold)

            Spacer(modifier = Modifier.height(48.dp))

            EcoTextField(
                value = phoneNumber,
                onValueChange = { phoneNumber = it },
                label = "Phone Number (+91)",
                leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                    keyboardType = androidx.compose.ui.text.input.KeyboardType.Phone
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            EcoButton(
                text = "Send OTP",
                isLoading = isLoading,
                onClick = {
                    if (phoneNumber.length >= 10) {
                        val fullNumber = if (phoneNumber.startsWith("+")) phoneNumber else "+91\$phoneNumber"
                        viewModel.sendOtp(fullNumber, context as Activity)
                    }
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            TextButton(onClick = { navController.popBackStack() }) {
                Text("Back to Email Login", color = PrimaryGreen)
            }
        }
    }
}
