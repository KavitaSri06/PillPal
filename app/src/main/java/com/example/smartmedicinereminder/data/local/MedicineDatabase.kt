package com.example.smartmedicinereminder.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [MedicineEntity::class],
    version = 2
)
abstract class MedicineDatabase : RoomDatabase() {

    abstract fun medicineDao(): MedicineDao
}