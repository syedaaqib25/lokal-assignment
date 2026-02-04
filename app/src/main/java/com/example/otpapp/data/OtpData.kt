package com.example.otpapp.data

data class OtpData(
    val code: String,
    val expiryTime: Long,
    val attempts: Int = 0
)
