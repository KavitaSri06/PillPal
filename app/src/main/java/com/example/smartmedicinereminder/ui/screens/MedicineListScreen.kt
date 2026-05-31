package com.example.smartmedicinereminder.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartmedicinereminder.viewmodel.MedicineViewModel
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement

import androidx.compose.material3.OutlinedButton

@Composable
fun MedicineListScreen(
    viewModel: MedicineViewModel
) {

    val medicines by viewModel.medicines.collectAsState()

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

                    Text(text = medicine.medicineName)

                    Text(text = medicine.dosage)

                    Text(text = medicine.time)

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Status: ${medicine.state}"
                    )

                    Text(
                        text = "Missed Count: ${medicine.missedCount}"
                    )

                    Spacer(modifier = Modifier.height(8.dp))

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