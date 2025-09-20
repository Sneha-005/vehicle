package com.devsneha.vehicle.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SelectOptionField(
    label: String,
    selectedValue: String,
    options: List<Pair<Int?, String>>,
    onValueChange: (String) -> Unit
) {
    var showSheet by remember { mutableStateOf(false) }

    Column {
        OutlinedTextField(
            value = selectedValue,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            placeholder = { Text("Select $label", fontSize = 12.sp, color = Color.Gray) },
            shape = RoundedCornerShape(20.dp),
            trailingIcon = {
                IconButton(onClick = { showSheet = true }) {
                    Icon(Icons.Default.ArrowDropDown, contentDescription = "Select $label")
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
        )

        if (showSheet) {
            ModalBottomSheet(
                onDismissRequest = { showSheet = false },
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Select $label",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    options.forEach { (iconRes, option) ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onValueChange(option)
                                    showSheet = false
                                }
                                .padding(vertical = 12.dp)
                                .padding(horizontal = 8.dp)
                                .then(
                                    if (selectedValue == option) Modifier
                                        .padding(vertical = 4.dp)
                                        .then(
                                            Modifier
                                                .fillMaxWidth()
                                                .padding(4.dp)
                                        )
                                    else Modifier
                                )
                        ) {
                            if (iconRes != null) {
                                Image(
                                    painter = painterResource(id = iconRes),
                                    contentDescription = "Close",
                                    modifier = Modifier.size(24.dp)
                                )
                            }

                            Text(
                                text = option,
                                modifier = Modifier.weight(1f),
                                fontSize = 16.sp
                            )

                            RadioButton(
                                selected = option == selectedValue,
                                onClick = {
                                    onValueChange(option)
                                    showSheet = false
                                },
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = Color(0xFF1381FF)
                                )
                            )
                        }
                    }
                }
            }
        }
    }
}
