package com.devsneha.vehicle

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.devsneha.vehicle.presentation.VehicleViewModel
import com.devsneha.vehicle.ui.screens.AddVehicleScreen
import com.devsneha.vehicle.ui.screens.home.HomeScreen

@Composable
fun AppNavHost(navController: NavHostController, viewModel: VehicleViewModel) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController, viewModel) }
        composable("add_vehicle") { AddVehicleScreen(navController, viewModel) }
    }
}