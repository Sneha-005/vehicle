package com.devsneha.vehicle

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.devsneha.vehicle.ui.screens.AddVehicleScreen
import com.devsneha.vehicle.ui.screens.home.HomeScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("add_vehicle") { AddVehicleScreen(navController) }
    }
}