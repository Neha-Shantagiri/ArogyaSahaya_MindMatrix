package com.example.arogyasahaya.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Profile : Screen("profile")
    object Medicine : Screen("medicine")
    object Vitals : Screen("vitals")
    object HealthCamps : Screen("health_camps")
    object SOS : Screen("sos")
}
