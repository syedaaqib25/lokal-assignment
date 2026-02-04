package com.example.otpapp.data

import java.util.concurrent.TimeUnit
import kotlin.random.Random

object OtpManager {

    private const val OTP_EXPIRY_SECONDS = 60L
    private const val MAX_ATTEMPTS = 3

    private val otpStore = mutableMapOf<String, OtpData>()

    // Generate a new OTP (invalidates old one automatically)
    fun generateOtp(email: String): String {
        val otp = Random.nextInt(100000, 999999).toString()
        val expiry = System.currentTimeMillis() +
                TimeUnit.SECONDS.toMillis(OTP_EXPIRY_SECONDS)

        otpStore[email] = OtpData(
            code = otp,
            expiryTime = expiry,
            attempts = 0
        )
        return otp
    }

    // Validate OTP with expiry & attempt checks
    fun validateOtp(email: String, input: String): OtpResult {
        val data = otpStore[email]
            ?: return OtpResult.Invalid("No OTP generated")

        if (System.currentTimeMillis() > data.expiryTime) {
            otpStore.remove(email)
            return OtpResult.Expired
        }

        if (data.attempts >= MAX_ATTEMPTS) {
            otpStore.remove(email)
            return OtpResult.MaxAttemptsExceeded
        }

        return if (data.code == input) {
            otpStore.remove(email)
            OtpResult.Success
        } else {
            val updated = data.copy(attempts = data.attempts + 1)
            otpStore[email] = updated

            if (updated.attempts >= MAX_ATTEMPTS) {
                otpStore.remove(email)
                OtpResult.MaxAttemptsExceeded
            } else {
                OtpResult.Invalid(
                    "Incorrect OTP. Attempts left: ${MAX_ATTEMPTS - updated.attempts}"
                )
            }
        }
    }

    // ⏱ Remaining time for countdown (UI-only helper)
    fun getRemainingSeconds(email: String): Long {
        val data = otpStore[email] ?: return 0L
        val remainingMillis = data.expiryTime - System.currentTimeMillis()
        return (remainingMillis / 1000).coerceAtLeast(0)
    }
}
