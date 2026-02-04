# OTPApp — Passwordless Email Authentication (Android)

A passwordless authentication Android application built using **Kotlin** and **Jetpack Compose**, implementing an **Email + OTP login flow** followed by a **live session tracking screen**.  
All logic is implemented locally with no backend, as required.

---

## Tech Stack

- **Language:** Kotlin  
- **UI:** Jetpack Compose (Material 3)  
- **Architecture:** MVVM (ViewModel + UI State)  
- **Concurrency:** Kotlin Coroutines  
- **Logging SDK:** Timber  
- **IDE:** Android Studio  

---

## Problem Overview

The app implements a secure, passwordless login flow using **Email + OTP**, followed by a session screen that tracks login duration in real time.

No backend or network calls are used.

---

## Authentication Flow

### 1. Email Login
- User enters an email address
- Basic validation is applied
- User taps **Send OTP**

### 2. OTP Generation
- A **6-digit numeric OTP** is generated locally
- OTP rules:
  - Expiry time: **60 seconds**
  - Maximum attempts: **3**
  - Resending OTP:
    - Invalidates previous OTP
    - Resets attempt count
- OTPs are stored **per email**

### 3. OTP Verification
- User enters OTP
- Possible outcomes:
  - Success → authenticated
  - Invalid OTP
  - OTP expired
  - Max attempts exceeded

All cases are handled explicitly via UI state.

---

## Session Screen

After successful login:
- Displays:
  - Logged-in email
  - **Session start time**
  - **Live session duration (mm:ss)**
- Session timer:
  - Updates every second
  - Survives recompositions
  - Stops correctly on logout

---

## Architecture & State Management

- Uses **ViewModel** to manage all business logic
- UI is driven by a **sealed UI state**
- One-way data flow from ViewModel → UI
- No UI logic inside ViewModel

### UI State (Sealed Class)
- `Idle`
- `Loading`
- `OtpSent`
- `Authenticated`
- `FatalError`

---

## Data Structures Used

### OTP Storage
```kotlin
MutableMap<String, OtpData>
```

- **Key:** Email address  
- **Value:** OTP data (code, expiry timestamp, attempt count)

### Why Map?
- Required to store OTP **per email**
- Enables quick lookup and invalidation
- Simple and efficient for local-only logic

---

## Time-Based Logic

- OTP expiry handled using `System.currentTimeMillis()`
- OTP resend countdown implemented using `LaunchedEffect` + `delay`
- Session duration calculated from stored session start time

All timing logic is:
- Non-blocking
- Coroutine-based
- Recomposition-safe

---

## External SDK Integration

### Chosen SDK: **Timber**

**Why Timber?**
- Lightweight and local
- No backend or configuration required
- Ideal for debugging and event logging
- Fits assignment scope perfectly

### Events Logged
- OTP generated
- OTP validation success
- OTP validation failure
- Logout

---

## Jetpack Compose Concepts Used

- `@Composable`
- `remember`
- `rememberSaveable`
- `LaunchedEffect`
- State hoisting
- Recomposition handling
- Material 3 theming

---

## Edge Cases Handled

- Invalid email input
- Expired OTP
- Incorrect OTP
- Maximum OTP attempts exceeded
- Resend OTP with countdown
- OTP invalidation on resend
- Screen rotation does not break state
- Timer stops correctly on logout

---

## Project Structure

```
com.example.otpapp
│
├── analytics/
│   └── AnalyticsLogger.kt
│
├── data/
│   ├── OtpManager.kt
│   ├── OtpData.kt
│   └── OtpResult.kt
│
├── ui/
│   ├── LoginScreen.kt
│   ├── OtpScreen.kt
│   ├── SessionScreen.kt
│   └── MainApp.kt
│
├── viewmodel/
│   ├── AuthViewModel.kt
│   └── AuthState.kt
│
└── MainActivity.kt
```

---

## GPT Usage Disclosure

GPT was used for:
- UI refinement suggestions
- Code review and refactoring guidance
- Validating architecture decisions

All logic, state handling, and edge cases were fully understood and implemented manually.

---

## Setup Instructions

1. Clone the repository
2. Open in **Android Studio**
3. Sync Gradle
4. Run on emulator or device (API 26+)

No additional setup required.

---

## Notes

- No global mutable state
- No blocking calls on main thread
- No backend or network dependency
- App builds and runs without extra steps
