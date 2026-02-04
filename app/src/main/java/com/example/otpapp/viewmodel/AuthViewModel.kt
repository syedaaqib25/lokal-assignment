package com.example.otpapp.viewmodel

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.otpapp.analytics.AnalyticsLogger
import com.example.otpapp.data.OtpManager
import com.example.otpapp.data.OtpResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.Idle())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun sendOtp(email: String) {
        viewModelScope.launch {

            val trimmedEmail = email.trim()

            // ✅ STRONG email validation
            if (!Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches()) {
                _uiState.value = AuthUiState.Idle(
                    errorMessage = "Please enter a valid email address"
                )
                return@launch
            }

            _uiState.value = AuthUiState.Loading

            val otp = OtpManager.generateOtp(trimmedEmail)
            AnalyticsLogger.logOtpGenerated(trimmedEmail)

            // OTP shown in Logcat for assignment testing
            println("DEBUG OTP for $trimmedEmail = $otp")

            _uiState.value = AuthUiState.OtpSent(trimmedEmail)
        }
    }

    fun verifyOtp(email: String, otp: String) {
        viewModelScope.launch {

            if (otp.length != 6 || !otp.all { it.isDigit() }) {
                _uiState.value = AuthUiState.OtpSent(
                    email,
                    "OTP must be a 6-digit number"
                )
                return@launch
            }

            when (val result = OtpManager.validateOtp(email, otp)) {

                is OtpResult.Success -> {
                    AnalyticsLogger.logOtpValidationSuccess(email)
                    _uiState.value = AuthUiState.Authenticated(
                        email = email,
                        sessionStartTime = System.currentTimeMillis()
                    )
                }

                is OtpResult.Expired -> {
                    AnalyticsLogger.logOtpValidationFailure(email, "Expired")
                    _uiState.value = AuthUiState.OtpSent(
                        email,
                        "OTP expired. Please resend."
                    )
                }

                is OtpResult.MaxAttemptsExceeded -> {
                    AnalyticsLogger.logOtpValidationFailure(email, "Max attempts exceeded")
                    _uiState.value = AuthUiState.OtpSent(
                        email,
                        "Maximum attempts exceeded. Generate a new OTP."
                    )
                }

                is OtpResult.Invalid -> {
                    AnalyticsLogger.logOtpValidationFailure(email, result.message)
                    _uiState.value = AuthUiState.OtpSent(email, result.message)
                }
            }
        }
    }

    fun logout() {
        val state = _uiState.value
        if (state is AuthUiState.Authenticated) {
            AnalyticsLogger.logLogout(state.email)
        }
        _uiState.value = AuthUiState.Idle()
    }
    fun goBackToLogin() {
        _uiState.value = AuthUiState.Idle()
    }

}
