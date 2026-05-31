package com.example.smartmedicinereminder.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow

@Dao
interface MedicineDao {

    @Insert
    suspend fun insertMedicine(
        medicine: MedicineEntity
    )

    @Delete
    suspend fun deleteMedicine(
        medicine: MedicineEntity
    )

    @Query("SELECT * FROM medicines ORDER BY id DESC")
    fun getAllMedicines(): Flow<List<MedicineEntity>>

    @Query("DELETE FROM medicines")
    suspend fun deleteAllMedicines()

    @Query("""
UPDATE medicines
SET state = :newState
WHERE id = :medicineId
""")
    suspend fun updateMedicineState(
        medicineId: Int,
        newState: String
    )

    @Query("""
UPDATE medicines
SET missedCount = missedCount + 1
WHERE id = :medicineId
""")
    suspend fun incrementMissedCount(
        medicineId: Int
    )

    @Query("""
UPDATE medicines
SET state = 'HIGH_RISK'
WHERE id = :medicineId
""")
    suspend fun markHighRisk(
        medicineId: Int
    )

    @Query("""
UPDATE medicines
SET state = 'REMINDER_SENT'
WHERE medicineName = :medicineName
""")
    suspend fun markReminderSentByName(
        medicineName: String
    )



    @Query("SELECT COUNT(*) FROM medicines")
    fun getTotalMedicines(): Flow<Int>

    @Query("SELECT COUNT(*) FROM medicines WHERE state = 'TAKEN'")
    fun getTakenCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM medicines WHERE state = 'MISSED'")
    fun getMissedCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM medicines WHERE state = 'HIGH_RISK'")
    fun getHighRiskCount(): Flow<Int>


}