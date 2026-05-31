package com.example.smartmedicinereminder.notifications

import android.Manifest
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import android.content.pm.PackageManager

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

import com.example.smartmedicinereminder.data.local.DatabaseProvider

class MedicineNotificationReceiver : BroadcastReceiver() {

    override fun onReceive(
        context: Context,
        intent: Intent
    ) {

        val medicineName =
            intent.getStringExtra("medicineName")
                ?: "Medicine"



        val notification =
            NotificationCompat.Builder(
                context,
                NotificationHelper.CHANNEL_ID
            )
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Medicine Reminder")
                .setContentText("Time to take $medicineName")
                .setPriority(
                    NotificationCompat.PRIORITY_HIGH
                )
                .build()

        val database =
            DatabaseProvider.getDatabase(
                context
            )

        CoroutineScope(Dispatchers.IO).launch {

            database.medicineDao()
                .markReminderSentByName(
                    medicineName
                )
        }

        if (
            ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        NotificationManagerCompat.from(context)
            .notify(
                System.currentTimeMillis().toInt(),
                notification
            )
    }
}