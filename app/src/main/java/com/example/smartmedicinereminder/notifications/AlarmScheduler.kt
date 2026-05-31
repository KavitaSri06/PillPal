package com.example.smartmedicinereminder.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import java.text.SimpleDateFormat
import java.util.*

object AlarmScheduler {

    fun scheduleReminder(
        context: Context,
        medicineName: String,
        time: String
    ){

        val formatter =
            SimpleDateFormat(
                "hh:mm a",
                Locale.getDefault()
            )

        val calendar = Calendar.getInstance()

        try {

            val parsedTime =
                formatter.parse(time)

            if (parsedTime != null) {

                val tempCalendar =
                    Calendar.getInstance()

                tempCalendar.time = parsedTime

                calendar.set(
                    Calendar.HOUR_OF_DAY,
                    tempCalendar.get(Calendar.HOUR_OF_DAY)
                )

                calendar.set(
                    Calendar.MINUTE,
                    tempCalendar.get(Calendar.MINUTE)
                )

                calendar.set(
                    Calendar.SECOND,
                    0
                )

                if (
                    calendar.timeInMillis <
                    System.currentTimeMillis()
                ) {

                    calendar.add(
                        Calendar.DAY_OF_YEAR,
                        1
                    )
                }
            }

        } catch (e: Exception) {

            e.printStackTrace()
            return
        }

        val intent = Intent(
            context,
            MedicineNotificationReceiver::class.java
        ).apply {

            putExtra(
                "medicineName",
                medicineName
            )


        }

        val pendingIntent =
            PendingIntent.getBroadcast(
                context,
                medicineName.hashCode(),
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or
                        PendingIntent.FLAG_IMMUTABLE
            )

        val alarmManager =
            context.getSystemService(
                Context.ALARM_SERVICE
            ) as AlarmManager

        alarmManager.set(
            AlarmManager.RTC_WAKEUP,
            calendar.timeInMillis,
            pendingIntent
        )


    }
}