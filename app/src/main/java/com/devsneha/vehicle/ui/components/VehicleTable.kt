package com.devsneha.vehicle.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.devsneha.vehicle.domain.Vehicle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.clickable
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import com.devsneha.snappy.CompletePreviews
import com.devsneha.snappy.OrientationPreviews

@Composable
fun VehicleTable(vehicles: List<Vehicle>) {
    val wModel = 0.25f
    val wNumber = 0.25f
    val wFuel = 0.20f
    val wYear = 0.20f

    val headerColor = Color(0xFFF1F5F9)
    val borderColor = Color(0xFFE6E9EE)

    Column(
        modifier = Modifier
            .fillMaxSize() // Ensure the table takes up the full available space
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Min)
                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                .background(headerColor)
                .padding(vertical = 4.dp, horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TableCell(weight = wModel) {
                Text("Model & Brand", fontSize = 11.sp)
            }

            Box(modifier = Modifier
                .width(1.dp)
                .fillMaxHeight()
                .background(borderColor)
            )

            TableCell(weight = wNumber) {
                Text("Vehicle Number", fontSize = 11.sp)
            }

            Box(modifier = Modifier
                .width(1.dp)
                .fillMaxHeight()
                .background(borderColor)
            )

            TableCell(weight = wFuel) {
                Text("Fuel Type", fontSize = 11.sp)
            }

            Box(modifier = Modifier
                .width(1.dp)
                .fillMaxHeight()
                .background(borderColor)
            )

            TableCell(weight = wYear) {
                Text("Year of Purchase", fontSize = 11.sp)
            }
        }

        Divider(color = borderColor, thickness = 1.dp)

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f) // Allow LazyColumn to take up remaining space
        ) {
            itemsIndexed(vehicles) { index, vehicle ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    TableCell(weight = wModel) {
                        Text(
                            text = vehicle.model,
                            fontWeight = FontWeight.Medium,
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = vehicle.brand,
                            fontSize = 11.sp,
                            color = Color(0xFF8A8F98)
                        )
                    }

                    Box(modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight()
                        .background(borderColor)
                    )

                    TableCell(weight = wNumber) {
                        Text(
                            text = vehicle.number,
                            fontWeight = FontWeight.Medium,
                            fontSize = 11.sp,
                            color = Color(0xFF0E7CFF),
                            modifier = Modifier.clickable { },
                            textDecoration = TextDecoration.None
                        )
                    }

                    Box(modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight()
                        .background(borderColor)
                    )

                    TableCell(weight = wFuel) {
                        Text(
                            text = vehicle.fuelType,
                            fontSize = 11.sp
                        )
                    }

                    Box(modifier = Modifier
                        .width(1.dp)
                        .fillMaxHeight()
                        .background(borderColor)
                    )

                    TableCell(weight = wYear) {
                        val parts = vehicle.yearOfPurchase.split("\n")
                        val yearOnly = parts.getOrNull(0) ?: vehicle.yearOfPurchase
                        val duration = parts.getOrNull(1) ?: ""
                        Text(text = yearOnly, fontWeight = FontWeight.Medium, fontSize = 14.sp)
                        if (duration.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = duration, fontSize = 12.sp, color = Color(0xFF8A8F98))
                        }
                    }
                }

                Divider(color = borderColor, thickness = 1.dp)
            }
        }
    }
}

@Composable
@CompletePreviews
@OrientationPreviews
fun VehicleTablePreview(){
    val sampleVehicles = listOf(
        Vehicle("Tesla Model 3", "Tesla", "ABC-1234", "Electric", "2020\n4 yrs"),
        Vehicle("Ford Mustang", "Ford", "XYZ-5678", "Gasoline", "2018\n6 yrs"),
        Vehicle("Nissan Leaf", "Nissan", "EV-2021", "Electric", "2021\n3 yrs"),
        Vehicle("Chevrolet Bolt", "Chevrolet", "CHEVY-01", "Electric", "2019\n5 yrs"),
        Vehicle("BMW i3", "BMW", "BMW-EV3", "Electric", "2017\n7 yrs"),
        Vehicle("Audi e-tron", "Audi", "AUDI-ETR", "Electric", "2022\n2 yrs"),
    )
    VehicleTable(vehicles = sampleVehicles)
}
