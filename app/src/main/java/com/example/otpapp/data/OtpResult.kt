package com.example.otpapp.data

sealed class OtpResult {
    object Success : OtpResult()
    object Expired : OtpResult()
    object MaxAttemptsExceeded : OtpResult()
    data class Invalid(val message: String) : OtpResult()
}
