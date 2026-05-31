package com.example.smartmedicinereminder
import com.example.smartmedicinereminder.notifications.NotificationHelper

import android.Manifest
import android.content.pm.PackageManager
import androidx.core.app.ActivityCompat

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.lifecycle.ViewModelProvider

import com.example.smartmedicinereminder.data.local.DatabaseProvider
import com.example.smartmedicinereminder.data.repository.MedicineRepository

import com.example.smartmedicinereminder.ui.theme.SmartMedicineReminderTheme
import com.example.smartmedicinereminder.viewmodel.MedicineViewModel
import com.example.smartmedicinereminder.viewmodel.MedicineViewModelFactory



import com.example.smartmedicinereminder.ui.navigation.AppNavigation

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

                AppNavigation(
                    viewModel = viewModel
                )
            }
        }
    }
}