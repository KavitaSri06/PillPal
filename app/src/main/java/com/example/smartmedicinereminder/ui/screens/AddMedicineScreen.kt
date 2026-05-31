package com.example.smartmedicinereminder.ui.screens

import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.smartmedicinereminder.notifications.AlarmScheduler
import com.example.smartmedicinereminder.viewmodel.MedicineViewModel
import kotlinx.coroutines.launch
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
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

    val snackbarHostState = remember {
        SnackbarHostState()
    }

    val scope = rememberCoroutineScope()

    val calendar = Calendar.getInstance()

    val timePickerDialog = TimePickerDialog(
        context,
        { _, hour, minute ->

            val amPm =
                if (hour >= 12) "PM"
                else "AM"

            val formattedHour =
                when {
                    hour == 0 -> 12
                    hour > 12 -> hour - 12
                    else -> hour
                }

            time = String.format(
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

    Scaffold(

        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Add Medicine")
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.AddCircle,
                        contentDescription = "Add Medicine"
                    )
                }
            )
        },

        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState
            )
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    bottom = 16.dp
                ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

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
                    text = if (time.isBlank())
                        "Select Time"
                    else
                        time
                )
            }

            Button(
                onClick = {

                    if (
                        medicineName.isBlank() ||
                        dosage.isBlank() ||
                        time.isBlank()
                    ) {

                        scope.launch {

                            snackbarHostState.showSnackbar(
                                "⚠ Please fill all fields"
                            )
                        }

                        return@Button
                    }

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

                    scope.launch {

                        snackbarHostState.showSnackbar(
                            "✓ Medicine saved successfully"
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Medicine")
            }
        }
    }
}