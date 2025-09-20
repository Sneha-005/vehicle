package com.devsneha.vehicle.ui.screens

import android.R.attr.navigationIcon
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.devsneha.snappy.CompletePreviews
import com.devsneha.vehicle.ui.components.BottomSheetSelector
import com.devsneha.vehicle.ui.components.SelectOptionField
import com.devsneha.vehicle.R
import com.devsneha.vehicle.presentation.VehicleViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddVehicleScreen(
    navController: NavController,
    viewModel: VehicleViewModel
) {
    val blue = Color(0xFF007BFF)

    var brand by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("") }
    var fuelType by remember { mutableStateOf("") }
    var vehicleNumber by remember { mutableStateOf("") }
    var yearOfPurchase by remember { mutableStateOf("") }
    var ownerName by remember { mutableStateOf("") }
    var showModelSheet by remember { mutableStateOf(false) }
    var showFuelSheet by remember { mutableStateOf(false) }
    val brands = listOf(
        R.drawable.tata to "Tata",
        R.drawable.honda to "Honda",
        R.drawable.hero to "Hero",
        R.drawable.bajaj to "Bajaj",
        R.drawable.yamaha to "Yamaha",
        null to "Other"
    )

    Scaffold(
        topBar = {
           TopAppBar(
                title = { Text("Add Vehicle", fontWeight = FontWeight.SemiBold) },
               navigationIcon = {
                   IconButton(onClick = { navController.popBackStack() }) {
                       Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                   }
               }
            )
        },
        bottomBar = {
            Button(
                onClick = {
                    viewModel.add(
                        brand = brand,
                        model = model,
                        number = vehicleNumber,
                        fuelType = fuelType,
                        yearOfPurchase = yearOfPurchase.toIntOrNull() ?: 0,
                        ownerName = ownerName
                    )
                    navController.popBackStack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .height(52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = blue)
            ) {
                Text("Add Vehicle", color = Color.White, fontSize = 16.sp)
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            SectionTitle("VEHICLE  DETAILS")

            SelectOptionField(
                label = "Brand",
                selectedValue = brand,
                options = brands,
                onValueChange = { brand = it }
            )

            OutlinedTextField(
                value = model,
                onValueChange = {},
                readOnly = true,
                shape = RoundedCornerShape(20.dp),
                label = { Text("Model") },
                placeholder = { Text("Select a Model", fontSize = 12.sp, color = Color.Gray) },
                trailingIcon = {
                    IconButton(onClick = { showModelSheet = true }) {
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Select model"
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .clickable { showModelSheet = true }
            )

            if (showModelSheet) {
                BottomSheetSelector(
                    title = "Model",
                    options = listOf("Activa 4G", "Activa 5G", "Activa 6G", "Activa 125", "Activa 125 BS6", "Activa H-Smart"),
                    selected = model,
                    onSelect = { model = it },
                    onDismiss = { showModelSheet = false }
                )
            }

            OutlinedTextField(
                value = fuelType,
                onValueChange = {},
                readOnly = true,
                label = { Text("Fuel Type") },
                shape = RoundedCornerShape(20.dp),
                placeholder = { Text("Select fuel type", fontSize = 12.sp, color = Color.Gray) },
                trailingIcon = {
                    IconButton(onClick = { showFuelSheet = true }) {
                        Icon(
                            imageVector = Icons.Default.ArrowDropDown,
                            contentDescription = "Select fuel type"
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
                    .clickable { showFuelSheet = true }
            )

            if (showFuelSheet) {
                BottomSheetSelector(
                    title = "Fuel Type",
                    options = listOf("Petrol", "Electric", "Diesel", "CNG"),
                    selected = fuelType,
                    onSelect = { fuelType = it },
                    onDismiss = { showFuelSheet = false }
                )
            }

            OutlinedTextField(
                value = vehicleNumber,
                onValueChange = { vehicleNumber = it },
                label = { Text("Vehicle Number") },
                placeholder = { Text("Enter vehicle number(e.g., MH 12 AB 1234)", fontSize = 12.sp, color = Color.Gray) },
                singleLine = true,
                shape = RoundedCornerShape(20.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))
            SectionTitle("OTHER  DETAILS")

            OutlinedTextField(
                value = yearOfPurchase,
                onValueChange = { yearOfPurchase = it },
                label = { Text("Year of Purchase") },
                placeholder = { Text("Enter year of purchase", fontSize = 12.sp, color = Color.Gray) },
                singleLine = true,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            )

            OutlinedTextField(
                value = ownerName,
                onValueChange = { ownerName = it },
                label = { Text("Owner Name") },
                placeholder = { Text("Enter owner's full name", fontSize = 12.sp, color = Color.Gray) },
                singleLine = true,
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 12.dp)
            )

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun SectionTitle(text: String) {
    Text(
        text = text,
        fontSize = 17.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color.Gray,
        letterSpacing = 1.sp,
        modifier = Modifier.padding(top = 24.dp)
    )
}

