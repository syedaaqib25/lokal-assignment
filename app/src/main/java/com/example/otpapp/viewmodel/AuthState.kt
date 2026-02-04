package com.example.otpapp.viewmodel

sealed class AuthUiState {

    data class Idle(
        val errorMessage: String? = null
    ) : AuthUiState()

    object Loading : AuthUiState()

    data class OtpSent(
        val email: String,
        val errorMessage: String? = null
    ) : AuthUiState()

    data class Authenticated(
        val email: String,
        val sessionStartTime: Long
    ) : AuthUiState()

    data class FatalError(
        val message: String
    ) : AuthUiState()
}
