# Passwordless OTP Auth App

This is a local passwordless authentication flow using Email + OTP, built with Jetpack Compose.

## 1. OTP Logic and Expiry Handling
- **Generation:** A 6-digit random code is generated using `(100000..999999).random()`.
- **Expiry:** Each OTP is valid for **60 seconds**. The expiry timestamp is stored when generated.
- **Validation:** 
    - Checks if the OTP exists for the email.
    - Checks if the current time has exceeded the expiry timestamp.
    - Checks if the user has exceeded **3 attempts**.
- **Resend/New OTP:** Generating a new OTP for an email replaces the old one and resets the attempt count.
- **Visuals:** A visual countdown timer (60s) is shown on the OTP screen.

## 2. Data Structures Used
- **`MutableMap<String, OtpData>`**: Used in `OtpManager` to store OTP data keyed by email. This allows efficient per-email lookup and storage as required by the problem statement.
- **`Sealed Classes`**: Used for `AuthUiState` and `ValidationResult` to handle different states and outcomes in a type-safe, exhaustive manner.

## 3. External SDK
- **Timber**: Chosen for logging events. Timber provides a clean API for logging and is easily extensible.
- **Events Logged:**
    - OTP generated
    - OTP validation success
    - OTP validation failure (with reason)
    - Logout

## 4. GPT vs. Self Implementation
- **GPT:** Used for boilerplate setup (Project structure ideas, initial Gradle dependency lookups).
- **Self Implementation:**
    - Core OTP management logic (`OtpManager`).
    - State management using `ViewModel` and `StateFlow`.
    - Session timer logic in `SessionScreen` using `LaunchedEffect`.
    - UI Implementation using Jetpack Compose (Layouts, text fields, buttons).

## Setup Instructions
1. Open the project in Android Studio.
2. Sync Gradle.
3. Run on an emulator or physical device.
4. View logs in Logcat (filter by `D/`) to see the OTP generated (since it's not sent to actual email) and other events.
