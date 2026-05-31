package com.example.smartmedicinereminder.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.smartmedicinereminder.viewmodel.MedicineViewModel

@OptIn(ExperimentalMaterial3Api::class)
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

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        CenterAlignedTopAppBar(
            title = {
                Text("Dashboard")
            },
            navigationIcon = {
                Icon(
                    Icons.Default.Analytics,
                    contentDescription = null
                )
            }
        )

        ElevatedCard(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Medicine Analytics",
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                Text(
                    text = "💊 Total Medicines: $total"
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = "🟢 Taken: $taken"
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = "🟠 Missed: $missed"
                )

                Spacer(
                    modifier = Modifier.height(8.dp)
                )

                Text(
                    text = "🔴 High Risk: $highRisk"
                )

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                HorizontalDivider()

                Spacer(
                    modifier = Modifier.height(16.dp)
                )

                Text(
                    text = "📈 Adherence Rate: $adherence%",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}