package com.example.parisaracycle.viewmodel

import android.app.Activity
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.parisaracycle.repository.MainRepository
import com.google.firebase.FirebaseException
import com.google.firebase.auth.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: MainRepository
) : ViewModel() {
    private val _user = MutableStateFlow<FirebaseUser?>(repository.getCurrentUser())
    val user: StateFlow<FirebaseUser?> = _user

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    // Phone Auth States
    private val _verificationId = MutableStateFlow<String?>(null)
    val verificationId: StateFlow<String?> = _verificationId

    private val _isOtpSent = MutableStateFlow(false)
    val isOtpSent: StateFlow<Boolean> = _isOtpSent

    fun signIn(email: String, pass: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                repository.signIn(email, pass)
                _user.value = repository.getCurrentUser()
                onSuccess()
            } catch (e: Exception) {
                _error.value = e.message ?: "Login failed"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun signUp(email: String, pass: String, name: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                repository.signUp(email, pass, name)
                _user.value = repository.getCurrentUser()
                onSuccess()
            } catch (e: Exception) {
                _error.value = e.message ?: "Registration failed"
            } finally {
                _isLoading.value = false
            }
        }
    }

    // --- Phone Auth Logic (MODIFIED FOR FIXED OTP DEMO) ---
    fun sendOtp(phoneNumber: String, activity: Activity) {
        _isLoading.value = true
        _error.value = null
        
        // Simulating network delay
        viewModelScope.launch {
            kotlinx.coroutines.delay(1000)
            _isOtpSent.value = true
            _isLoading.value = false
            // In a real app, this would be the actual verificationId from Firebase
            _verificationId.value = "demo_verification_id" 
        }
    }

    fun verifyOtp(otp: String, onSuccess: () -> Unit) {
        _isLoading.value = true
        _error.value = null
        
        viewModelScope.launch {
            kotlinx.coroutines.delay(1000)
            if (otp == "123456") {
                // For demo, we simulate a successful login
                // In a real app, you'd use repository.signInWithPhoneCredential
                _isLoading.value = false
                onSuccess()
            } else {
                _error.value = "Invalid OTP. Use 123456 for demo."
                _isLoading.value = false
            }
        }
    }

    fun signOut() {
        repository.signOut()
        _user.value = null
    }

    fun clearError() {
        _error.value = null
    }

    fun resetPhoneAuthState() {
        _isOtpSent.value = false
        _verificationId.value = null
    }
}
