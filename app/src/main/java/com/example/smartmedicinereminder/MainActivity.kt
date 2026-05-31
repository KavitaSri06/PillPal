package com.example.smartmedicinereminder
import com.example.smartmedicinereminder.notifications.NotificationHelper

import android.Manifest
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider

import com.example.smartmedicinereminder.data.local.DatabaseProvider
import com.example.smartmedicinereminder.data.repository.MedicineRepository
import com.example.smartmedicinereminder.ui.screens.AddMedicineScreen
import com.example.smartmedicinereminder.ui.screens.MedicineListScreen
import com.example.smartmedicinereminder.ui.theme.SmartMedicineReminderTheme
import com.example.smartmedicinereminder.viewmodel.MedicineViewModel
import com.example.smartmedicinereminder.viewmodel.MedicineViewModelFactory

import com.example.smartmedicinereminder.ui.screens.DashboardScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        NotificationHelper.createChannel(this)

        if (
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.POST_NOTIFICATIONS
                ),
                100
            )
        }

        val database = DatabaseProvider.getDatabase(this)

        val repository = MedicineRepository(
            database.medicineDao()
        )

        val factory = MedicineViewModelFactory(repository)

        val viewModel = ViewModelProvider(
            this,
            factory
        )[MedicineViewModel::class.java]

        setContent {

            SmartMedicineReminderTheme {

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {

                        DashboardScreen(
                            viewModel = viewModel
                        )

                        AddMedicineScreen(
                            viewModel = viewModel
                        )

                        MedicineListScreen(
                            viewModel = viewModel
                        )

                    }
                }
            }
        }
    }
}