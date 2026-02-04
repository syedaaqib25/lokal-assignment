package com.example.otpapp.ui

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.otpapp.viewmodel.AuthUiState
import com.example.otpapp.viewmodel.AuthViewModel

@Composable
fun MainApp(
    viewModel: AuthViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()

    when (state) {
        is AuthUiState.Idle -> {
            val s = state as AuthUiState.Idle
            LoginScreen(
                errorMessage = s.errorMessage,
                onSendOtp = viewModel::sendOtp
            )
        }

        AuthUiState.Loading -> LoadingScreen()

        is AuthUiState.OtpSent -> {
            val s = state as AuthUiState.OtpSent
            OtpScreen(
                email = s.email,
                errorMessage = s.errorMessage,
                onVerifyOtp = { viewModel.verifyOtp(s.email, it) },
                onResendOtp = { viewModel.sendOtp(s.email) },
                onBack = { viewModel.goBackToLogin() }
            )
        }

        is AuthUiState.Authenticated -> {
            val s = state as AuthUiState.Authenticated
            SessionScreen(
                email = s.email,
                startTime = s.sessionStartTime,
                onLogout = {
                    viewModel.logout()
                }
            )
        }


        is AuthUiState.FatalError -> {
            ErrorScreen((state as AuthUiState.FatalError).message) {}
        }
    }
}
