package com.devsneha.vehicle.ui.components

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TopHeader() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF033e76), Color(0xFF020617))
                )
            )
            .padding(16.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = R.drawable.ic_media_play),
                    contentDescription = "Profile",
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)

                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text("Hi, Amin 👋", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("Welcome back!", color = Color.White.copy(alpha = 0.7f), fontSize = 20.sp)
                }
            }

            Spacer(modifier = Modifier.height(36.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                StatCard(
                    value = "2300",
                    label = "Total Vehicles",
                    backgroundColor = Color(0xFFFFFDE7),
                    icon = {
                        Text("🚗", fontSize = 20.sp)
                    },
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    value = "2300",
                    label = "Total EV",
                    backgroundColor = Color(0xFFE8F5E9),
                    icon = {
                        Text("⚡", fontSize = 20.sp)
                    },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
