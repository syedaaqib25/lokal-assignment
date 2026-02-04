package com.example.otpapp.analytics

import timber.log.Timber

object AnalyticsLogger {

    fun logOtpGenerated(email: String) {
        Timber.d("OTP generated for email: $email")
    }

    fun logOtpValidationSuccess(email: String) {
        Timber.d("OTP validation success for email: $email")
    }

    fun logOtpValidationFailure(email: String, reason: String) {
        Timber.d("OTP validation failed for email: $email, reason: $reason")
    }

    fun logLogout(email: String) {
        Timber.d("User logged out: $email")
    }
}
