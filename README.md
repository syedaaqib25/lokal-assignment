# OTPApp — Passwordless Email Authentication (Android)

This project is an Android application that implements a **passwordless authentication flow using Email + OTP**, followed by a **session tracking screen**.  
The app is built entirely using **Kotlin** and **Jetpack Compose**, and all logic is implemented **locally without any backend**, as required by the assignment.

---

## Tech Stack

- **Language:** Kotlin  
- **UI:** Jetpack Compose (Material 3)  
- **Architecture:** MVVM (ViewModel + UI State)  
- **Concurrency:** Kotlin Coroutines  
- **External SDK:** Timber (logging)  
- **IDE:** Android Studio  

---

## Problem Overview

The goal of this assignment was to build a secure, passwordless authentication flow where:

- A user logs in using **email + OTP**
- OTPs follow strict rules (expiry, attempts, resend behavior)
- After login, a **session screen** tracks how long the user has been logged in
- The app demonstrates good state management, Compose usage, and clean architecture

No backend services or network calls are used.

---

## Authentication Flow Explanation

### 1. Email Login

- The user enters an email address
- Basic validation is performed before proceeding
- If the email is valid, the user taps **Send OTP**

Invalid email input is handled immediately in the UI and does not trigger OTP generation.

---

### 2. OTP Generation & Rules

A **6-digit numeric OTP** is generated locally.

**OTP rules implemented:**
- OTP length is always **6 digits**
- OTP expires after **60 seconds**
- Maximum allowed attempts: **3**
- Resending OTP:
  - Invalidates the previous OTP
  - Resets the attempt count
  - Starts a fresh 60-second timer

#### OTP Storage (Per Email)

OTP data is stored **per email**, using a map:

```kotlin
MutableMap<String, OtpData>
```

Each email maps to:
- OTP code
- Expiry timestamp
- Attempt count

This ensures:
- Multiple emails are handled independently
- OTPs do not interfere with each other
- Old OTPs are safely overwritten on resend

---

### 3. OTP Verification

When the user submits an OTP, validation happens in a **defensive order**:

1. Check if OTP exists  
2. Check if OTP is expired  
3. Check if max attempts are exceeded  
4. Check if OTP matches  

Possible outcomes:
- Successful authentication
- Incorrect OTP
- OTP expired
- Maximum attempts exceeded

All outcomes are explicitly handled and reflected in UI state.

---

## Session Screen

After successful authentication, the session screen displays:

- Logged-in email  
- **Session start time**  
- **Live session duration (mm:ss)**  
- Logout button  

### Session Timer Behavior

- Updates every second using coroutines
- Survives recompositions
- Stops correctly on logout
- Does not reset on UI redraws

The session start time is stored in the ViewModel, not the UI.

---

## Architecture & State Management

The app follows **MVVM architecture** with strict separation of concerns.

### ViewModel Responsibilities
- OTP generation
- OTP validation
- Session start & logout
- Exposing UI state

### UI Responsibilities
- Rendering UI based on state
- Sending user actions to ViewModel
- No business logic

### One-Way Data Flow

UI → ViewModel → UI State → UI

### UI State (Sealed Class)

The UI is driven by a sealed state class:
- `Idle`
- `Loading`
- `OtpSent`
- `Authenticated`
- `FatalError`

This ensures predictable behavior and easier reasoning about app flow.

---

## Kotlin & Data Structure Choices

### Why `Map<String, OtpData>`?

- The assignment explicitly requires OTP storage **per email**
- A map allows constant-time lookup and replacement
- Simple, efficient, and ideal for local-only logic
- Avoids global mutable state outside controlled scope

### Time-Based Logic

- OTP expiry uses `System.currentTimeMillis()`
- Countdown timers use coroutines with `delay`
- No blocking calls on the main thread
- All time logic is lifecycle-aware and recomposition-safe

---

## Jetpack Compose Concepts Used

The project demonstrates understanding of core Compose concepts:

- `@Composable` functions for UI
- `remember` and `rememberSaveable` for state retention
- `LaunchedEffect` for side effects and timers
- State hoisting via ViewModel
- Proper recomposition handling
- Material 3 theming

Screen rotation does **not** break OTP or session state.

---

## External SDK Integration

### Chosen SDK: **Timber**

**Why Timber was chosen:**
- Lightweight and easy to integrate
- No backend or configuration required
- Ideal for local logging and debugging
- Fits the assignment scope better than Firebase or Sentry

### Logged Events
- OTP generated
- OTP validation success
- OTP validation failure
- Logout

These logs help trace authentication flow and debugging.

---

## Edge Cases Handled

- Invalid email input
- OTP expired
- Incorrect OTP
- Maximum OTP attempts exceeded
- Resend OTP resets state correctly
- OTP invalidation on resend
- Screen rotation does not break state
- Session timer stops correctly on logout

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
- Code review and debugging assistance
- Verifying architectural decisions

However, all core logic, OTP rules, state handling, architecture decisions, and edge case handling were fully understood and implemented manually.

No full project or template was copied.

---

## Setup Instructions

1. Clone the repository
2. Open in **Android Studio**
3. Sync Gradle
4. Run on emulator or physical device (API 26+)

No additional setup or configuration is required.

---

## Compliance With Assignment Restrictions

- No global mutable state
- No UI logic inside ViewModel
- No blocking calls on main thread
- No copied full projects or templates
- Fully local implementation

---
