package com.devsneha.vehicle

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.devsneha.vehicle.presentation.VehicleViewModel
import com.devsneha.vehicle.presentation.VehicleViewModelFactory
import com.devsneha.vehicle.ui.screens.AddVehicleScreen
import com.devsneha.vehicle.ui.screens.home.HomeScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val viewModel = ViewModelProvider(
            this,
            VehicleViewModelFactory(applicationContext)
        )[VehicleViewModel::class.java]

        setContent {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = "home") {
                composable("home") {
                    HomeScreen(navController = navController, viewModel = viewModel)
                }
                composable("add_vehicle") {
                    AddVehicleScreen(navController = navController, viewModel = viewModel)
                }
            }
        }
    }
}