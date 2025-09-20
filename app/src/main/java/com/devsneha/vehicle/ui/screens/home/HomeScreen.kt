package com.devsneha.vehicle.ui.screens.home

import FilterDialog
import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.devsneha.snappy.CompletePreviews
import com.devsneha.snappy.OrientationPreviews
import com.devsneha.vehicle.presentation.VehicleViewModel
import com.devsneha.vehicle.ui.components.TopHeader
import com.devsneha.vehicle.ui.components.VehicleTable
import com.devsneha.vehicle.domain.Vehicle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController, viewModel: VehicleViewModel) {
    var showFilter by remember { mutableStateOf(false) }

    val vmVehicles by viewModel.vehicles.collectAsState()
    val vehicles = remember(vmVehicles) {
        vmVehicles.map {
            Vehicle(
                brand = it.brand,
                model = it.model,
                number = it.number,
                fuelType = it.fuelType,
                yearOfPurchase = "${it.yearOfPurchase}\n${durationSince(it.yearOfPurchase)}"
            )
        }
    }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { navController.navigate("add_vehicle") },
                containerColor = Color(0xFF007BFF),
                elevation = FloatingActionButtonDefaults.elevation(6.dp),
                icon = {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Vehicle",
                        tint = Color.White
                    )
                },
                text = { Text("Add Vehicle", color = Color.White) }
            )
        },
        floatingActionButtonPosition = FabPosition.End
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF0F2F5))
        ) {
            TopHeader()

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Vehicle Inventory List",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(start = 16.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            FilterChip(
                selected = showFilter,
                onClick = { showFilter = true },
                label = { Text("Filter") },
                leadingIcon = {
                    Icon(imageVector = Icons.Default.Menu, contentDescription = "Filter")
                },
                shape = RoundedCornerShape(24.dp),
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = Color.Transparent,
                    labelColor = Color.Black,
                    iconColor = Color.Black,
                    selectedContainerColor = Color.White.copy(alpha = 0.1f),
                    selectedLabelColor = Color(0xFF007BFF),
                    selectedLeadingIconColor = Color(0xFF007BFF)
                ),
                border = FilterChipDefaults.filterChipBorder(
                    enabled = true,
                    selected = showFilter,
                    borderColor = Color(0xFF94A3B8),
                ),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )

            if (showFilter) {
                FilterDialog(onDismiss = { showFilter = false })
            }

            Spacer(modifier = Modifier.height(8.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                VehicleTable(vehicles)
            }
        }
    }
}

private fun durationSince(year: Int): String {
    val nowYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)
    val years = (nowYear - year).coerceAtLeast(0)
    return if (years <= 0) "0 years" else "$years years"
}

@SuppressLint("ViewModelConstructorInComposable")
@Composable
@CompletePreviews
@OrientationPreviews
fun HomeScreenPreview() {
    // Dummy VM is not available in preview; keep original call for preview safety
    HomeScreen(navController = NavController(LocalContext.current), viewModel = DummyPreviewVM())
}

// Simple dummy VM for preview only
private class DummyPreviewVM : VehicleViewModel(
    getVehicles = object : com.devsneha.vehicle.domain.usecase.GetVehiclesUseCase(
        object : com.devsneha.vehicle.domain.repository.VehicleRepository {
            override fun getVehicles() = kotlinx.coroutines.flow.flowOf(emptyList<com.devsneha.vehicle.domain.model.Vehicle>())
            override suspend fun addVehicle(vehicle: com.devsneha.vehicle.domain.model.Vehicle) {}
        }
    ) {},
    addVehicle = com.devsneha.vehicle.domain.usecase.AddVehicleUseCase(
        object : com.devsneha.vehicle.domain.repository.VehicleRepository {
            override fun getVehicles() = kotlinx.coroutines.flow.flowOf(emptyList<com.devsneha.vehicle.domain.model.Vehicle>())
            override suspend fun addVehicle(vehicle: com.devsneha.vehicle.domain.model.Vehicle) {}
        }
    )
) {}