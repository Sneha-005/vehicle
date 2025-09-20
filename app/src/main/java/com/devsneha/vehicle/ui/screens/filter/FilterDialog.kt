import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.devsneha.snappy.CompletePreviews

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FilterDialog(
    onDismiss: () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    ModalBottomSheet(
        onDismissRequest = { onDismiss() },
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.6f)
        ) {
            FilterDialogContent(onDismiss = onDismiss)
        }
    }
}
@Composable
private fun FilterDialogContent(
    onDismiss: () -> Unit
) {
    val tabs = listOf("Brand", "Fuel Type")
    var selectedTab by remember { mutableStateOf(tabs.first()) }

    val brandOptions = listOf("Tata", "Honda", "Hero", "Bajaj", "Yamaha", "Other")
    val fuelOptions = listOf("Petrol", "Electric", "Diesel", "CNG")

    val selectedBrands = remember { mutableStateListOf<String>() }
    val selectedFuelTypes = remember { mutableStateListOf<String>() }

    val blue = Color(0xFF007BFF)
    val dividerColor = Color(0xFFE0E0E0)
    val rightBg = Color(0xFFF9FAFB)

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Filter", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            IconButton(onClick = onDismiss) {
                Icon(Icons.Default.Close, contentDescription = "Close")
            }
        }

        Divider(color = dividerColor, thickness = 1.dp)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f, fill = true)
        ) {
            Column(
                modifier = Modifier
                    .width(110.dp)
                    .background(Color.White)
            ) {
                tabs.forEach { tab ->
                    val selected = selectedTab == tab
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .clickable { selectedTab = tab }
                    ) {
                        if (selected) {
                            Box(
                                modifier = Modifier
                                    .width(3.dp)
                                    .fillMaxHeight()
                                    .background(blue)
                            )
                        } else {
                            Spacer(modifier = Modifier.width(3.dp))
                        }

                        Text(
                            text = tab,
                            fontSize = 14.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                            color = if (selected) blue else Color.Black,
                            modifier = Modifier.padding(start = 12.dp)
                        )
                    }
                }
            }

            val options = if (selectedTab == "Brand") brandOptions else fuelOptions
            val selectedList = if (selectedTab == "Brand") selectedBrands else selectedFuelTypes

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .background(rightBg)
            ) {
                items(options) { option ->
                    Column {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .padding(horizontal = 16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = option,
                                fontSize = 14.sp,
                                modifier = Modifier.weight(1f)
                            )
                            Checkbox(
                                checked = selectedList.contains(option),
                                onCheckedChange = {
                                    if (it) selectedList.add(option) else selectedList.remove(option)
                                },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = blue
                                )
                            )
                        }
                        Divider(color = dividerColor, thickness = 1.dp)
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(
                onClick = {
                    selectedBrands.clear()
                    selectedFuelTypes.clear()
                },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, Color.Gray),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray)
            ) {
                Text("Clear all")
            }

            Spacer(modifier = Modifier.width(12.dp))

            Button(
                onClick = { onDismiss() },
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp),
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = blue)
            ) {
                Text("Apply", color = Color.White)
            }
        }
    }
}

@Composable
@CompletePreviews
fun FilterDialogPreview() {
    FilterDialog(onDismiss = {})
}