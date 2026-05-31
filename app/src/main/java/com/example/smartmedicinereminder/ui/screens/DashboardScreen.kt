package com.example.smartmedicinereminder.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartmedicinereminder.viewmodel.MedicineViewModel

@Composable
fun DashboardScreen(
    viewModel: MedicineViewModel
) {

    val total by viewModel.totalMedicines.collectAsState()
    val taken by viewModel.takenCount.collectAsState()
    val missed by viewModel.missedCount.collectAsState()
    val highRisk by viewModel.highRiskCount.collectAsState()

    val adherence =
        if (total > 0)
            ((taken.toFloat() / total.toFloat()) * 100).toInt()
        else
            0

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Dashboard",
                style = MaterialTheme.typography.headlineSmall
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text("Total Medicines: $total")

            Text("Taken: $taken")

            Text("Missed: $missed")

            Text("High Risk: $highRisk")

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Adherence Rate: $adherence%"
            )
        }
    }
}