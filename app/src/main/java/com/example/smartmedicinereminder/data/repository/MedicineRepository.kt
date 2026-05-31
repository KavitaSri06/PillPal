package com.example.smartmedicinereminder.data.repository

import com.example.smartmedicinereminder.data.local.MedicineDao
import com.example.smartmedicinereminder.data.local.MedicineEntity

class MedicineRepository(
    private val dao: MedicineDao
) {

    suspend fun insertMedicine(
        medicine: MedicineEntity
    ) {
        dao.insertMedicine(medicine)
    }

    fun getAllMedicines() =
        dao.getAllMedicines()

    suspend fun updateMedicineState(
        medicineId: Int,
        newState: String
    ) {
        dao.updateMedicineState(
            medicineId,
            newState
        )
    }

    suspend fun incrementMissedCount(
        medicineId: Int
    ) {
        dao.incrementMissedCount(medicineId)
    }

    suspend fun markHighRisk(
        medicineId: Int
    ) {
        dao.markHighRisk(medicineId)
    }

    suspend fun markReminderSentByName(
        medicineName: String
    ) {
        dao.markReminderSentByName(
            medicineName
        )
    }


    suspend fun deleteMedicine(
        medicine: MedicineEntity
    ) {
        dao.deleteMedicine(medicine)
    }

    fun getTotalMedicines() =
        dao.getTotalMedicines()

    fun getTakenCount() =
        dao.getTakenCount()

    fun getMissedCount() =
        dao.getMissedCount()

    fun getHighRiskCount() =
        dao.getHighRiskCount()
}

