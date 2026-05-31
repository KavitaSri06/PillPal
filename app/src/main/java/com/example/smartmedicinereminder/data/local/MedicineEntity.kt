package com.example.smartmedicinereminder.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medicines")
data class MedicineEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val medicineName: String,

    val dosage: String,

    val time: String,

    val state: String = "SCHEDULED",

    val missedCount: Int = 0
)