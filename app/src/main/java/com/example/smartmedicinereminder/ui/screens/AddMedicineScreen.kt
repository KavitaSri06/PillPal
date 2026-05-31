package com.example.smartmedicinereminder.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import android.app.TimePickerDialog
import java.util.Calendar

import androidx.compose.ui.platform.LocalContext
import com.example.smartmedicinereminder.notifications.AlarmScheduler

import com.example.smartmedicinereminder.viewmodel.MedicineViewModel

@Composable
fun AddMedicineScreen(
viewModel: MedicineViewModel
) {

    var medicineName by remember {
        mutableStateOf("")
    }

    var dosage by remember {
        mutableStateOf("")
    }

    var time by remember {
        mutableStateOf("")
    }

    val context = LocalContext.current

    val calendar = Calendar.getInstance()

    val timePickerDialog = TimePickerDialog(
        context,
        { _, hour, minute ->

            val amPm =
                if (hour >= 12) "PM" else "AM"

            val formattedHour =
                when {
                    hour == 0 -> 12
                    hour > 12 -> hour - 12
                    else -> hour
                }

            time =
                String.format(
                    "%02d:%02d %s",
                    formattedHour,
                    minute,
                    amPm
                )
        },
        calendar.get(Calendar.HOUR_OF_DAY),
        calendar.get(Calendar.MINUTE),
        false
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
            top = 48.dp,
            start = 16.dp,
            end = 16.dp,
            bottom = 16.dp
        ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Smart Medicine Reminder",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = medicineName,
            onValueChange = {
                medicineName = it
            },
            label = {
                Text("Medicine Name")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = dosage,
            onValueChange = {
                dosage = it
            },
            label = {
                Text("Dosage")
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedButton(
            onClick = {
                timePickerDialog.show()
            },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                if (time.isBlank())
                    "Select Time"
                else
                    time
            )
        }

        Button(
            onClick = {

                viewModel.saveMedicine(
                    medicineName,
                    dosage,
                    time
                )

                AlarmScheduler.scheduleReminder(
                    context,
                    medicineName,
                    time
                )

                medicineName = ""
                dosage = ""
                time = ""
            }
        ,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Medicine")
        }
    }
}