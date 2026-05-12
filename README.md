# Arogya Sahaya 🏥

Arogya Sahaya is a comprehensive health-assistance Android dashboard application designed to help users manage their medical profiles, set active pill reminders, log vital signs, discover local health camps, and quickly access emergency services.

## Features 🌟

- **Medical Profile:** Keep track of personal basic information, including age and chronic conditions, securely stored locally.
- **Pill Reminder:** A simple, reliable interface to add medicine names, dosages, and schedules (Morning / Afternoon / Night). Uses `AlarmManager` for precise, on-time notifications even when the device is closed or in Doze mode.
- **ASHA Connect Calendar:** Stay informed with a built-in calendar showing dates, times, locations, and details of local health camps.
- **Vital Log:** Record daily Blood Pressure (BP) and Heart Rate, and visualize the history on an interactive chart.
- **Emergency Mode (SOS):** Quick-access SOS buttons for immediate simulated dialing of emergency services (108 / 102).

## Tech Stack 🛠️

- **Language:** [Kotlin](https://kotlinlang.org/)
- **UI Toolkit:** Jetpack Compose (Material Design 3)
- **Architecture:** MVVM (Model-View-ViewModel)
- **Database:** Room Database (Local SQLite mapping)
- **Background Processes:** `AlarmManager` and `BroadcastReceiver` for robust local notifications.
- **Charts:** MPAndroidChart (for Vital Logs visualization)

## Setup and Installation 🚀

1. Open the project in **Android Studio**.
2. Allow the IDE to sync the project with Gradle files.
3. Select an Android Emulator or connect a physical device (USB debugging enabled).
4. Click the **Run** button (green play icon).

*Note: On Android 13+ (API 33+), the app will prompt for Notification permissions on the first launch. Please grant it to ensure Pill Reminders work perfectly.*

## Note
This project is built for educational and demonstration purposes.
