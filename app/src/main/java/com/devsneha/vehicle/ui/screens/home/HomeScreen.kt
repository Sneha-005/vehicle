package com.devsneha.vehicle.ui.screens.home

import FilterDialog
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
import com.devsneha.vehicle.domain.Vehicle
import com.devsneha.vehicle.ui.components.TopHeader
import com.devsneha.vehicle.ui.components.VehicleTable
import com.devsneha.vehicle.ui.screens.AddVehicleScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    var showFilter by remember { mutableStateOf(false) }
    val vehicles = remember {
        listOf(
            Vehicle("Activa 4G", "Honda", "KA 01 AA 0007", "Petrol", "2018\n7 years 6 months"),
            Vehicle("Nexon XM", "Tata", "KA 10 AM 2323", "Petrol", "2021\n4 years 1 month"),
            Vehicle("Activa 125", "Honda", "DL 8 CAF 9876", "Petrol", "2020\n5 years 4 months"),
            Vehicle("Activa 125", "Honda", "DL 8 CAF 9876", "Petrol", "2020\n4 years 9 months"),
            Vehicle("City VX", "Honda", "TN 22 CZ 3344", "Petrol", "2022\n3 years 2 months"),
            Vehicle("Pulsar 150", "Bajaj", "UP 32 KT 1098", "Petrol", "2018\n7 years 6 months"),
            Vehicle("Activa 4G", "Honda", "KA 01 AA 0007", "Petrol", "2018\n7 years 6 months"),
            Vehicle("Activa 4G", "Honda", "KA 01 AA 0007", "Petrol", "2018\n7 years 6 months"),

        )
    }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    navController.navigate("add_vehicle")
                },
                containerColor = Color(0xFF007BFF),
                elevation = FloatingActionButtonDefaults.elevation(6.dp),
                icon = {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Vehicle",
                        tint = Color.White
                    )
                },
                text = {
                    Text("Add Vehicle", color = Color.White)
                }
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
                label = {
                    Text("Filter")
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Filter"
                    )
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


@Composable
@CompletePreviews
@OrientationPreviews
fun HomeScreenPreview() {
    HomeScreen(navController = NavController(LocalContext.current))
}