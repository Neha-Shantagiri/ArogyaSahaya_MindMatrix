package com.example.arogyasahaya.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.arogyasahaya.ui.screens.home.HomeScreen
import com.example.arogyasahaya.ui.screens.profile.ProfileScreen
import com.example.arogyasahaya.ui.screens.medicine.MedicineScreen
import com.example.arogyasahaya.ui.screens.vitals.VitalsScreen
import com.example.arogyasahaya.ui.screens.camps.HealthCampsScreen
import com.example.arogyasahaya.ui.screens.sos.SosScreen

@Composable
fun ArogyaSahayaNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                onNavigateToMedicine = { navController.navigate(Screen.Medicine.route) },
                onNavigateToVitals = { navController.navigate(Screen.Vitals.route) },
                onNavigateToCamps = { navController.navigate(Screen.HealthCamps.route) },
                onNavigateToSos = { navController.navigate(Screen.SOS.route) }
            )
        }
        composable(Screen.Profile.route) {
            ProfileScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Medicine.route) {
            MedicineScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Vitals.route) {
            VitalsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.HealthCamps.route) {
            HealthCampsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.SOS.route) {
            SosScreen(onBack = { navController.popBackStack() })
        }
    }
}
