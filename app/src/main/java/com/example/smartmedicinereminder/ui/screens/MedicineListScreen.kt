package com.example.smartmedicinereminder.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.smartmedicinereminder.viewmodel.MedicineViewModel

fun getStatusColor(
    state: String
): Color {

    return when (state) {
        "TAKEN" -> Color(0xFF4CAF50)
        "MISSED" -> Color(0xFFFF9800)
        "HIGH_RISK" -> Color(0xFFF44336)
        "REMINDER_SENT" -> Color(0xFF2196F3)
        else -> Color.Gray
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MedicineListScreen(
    viewModel: MedicineViewModel
) {

    val medicines by viewModel.medicines.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        CenterAlignedTopAppBar(
            title = {
                Text("My Medicines")
            },
            navigationIcon = {
                Icon(
                    imageVector = Icons.Default.Medication,
                    contentDescription = "Medicine"
                )
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {

            items(medicines) { medicine ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(
                            text = "💊 ${medicine.medicineName}",
                            style = MaterialTheme.typography.titleLarge
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            text = "Dosage: ${medicine.dosage}"
                        )

                        Text(
                            text = "Time: ${medicine.time}"
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        AssistChip(
                            onClick = { },
                            label = {
                                Text(
                                    when (medicine.state) {
                                        "TAKEN" -> "🟢 TAKEN"
                                        "MISSED" -> "🟠 MISSED"
                                        "HIGH_RISK" -> "🔴 HIGH RISK"
                                        "REMINDER_SENT" -> "🔵 REMINDER SENT"
                                        else -> "⚪ SCHEDULED"
                                    }
                                )
                            },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = getStatusColor(
                                    medicine.state
                                ),
                                labelColor = Color.White
                            )
                        )

                        Spacer(
                            modifier = Modifier.height(8.dp)
                        )

                        Text(
                            text = "Missed Count: ${medicine.missedCount}"
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {

                            Button(
                                onClick = {
                                    viewModel.markTaken(
                                        medicine.id
                                    )
                                }
                            ) {
                                Text("Taken")
                            }

                            Button(
                                onClick = {
                                    viewModel.markMissed(
                                        medicine.id,
                                        medicine.missedCount
                                    )
                                }
                            ) {
                                Text("Missed")
                            }

                            OutlinedButton(
                                onClick = {
                                    viewModel.deleteMedicine(
                                        medicine
                                    )
                                }
                            ) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}