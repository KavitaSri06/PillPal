package com.example.smartmedicinereminder.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smartmedicinereminder.data.local.MedicineEntity
import com.example.smartmedicinereminder.data.repository.MedicineRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch



class MedicineViewModel(
    private val repository: MedicineRepository
) : ViewModel() {

    val medicines = repository.getAllMedicines()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun saveMedicine(
        medicineName: String,
        dosage: String,
        time: String
    ) {

        viewModelScope.launch {

            repository.insertMedicine(
                MedicineEntity(
                    medicineName = medicineName,
                    dosage = dosage,
                    time = time
                )
            )
        }
    }

    fun updateMedicineState(
        medicineId: Int,
        newState: String
    ) {

        viewModelScope.launch {

            repository.updateMedicineState(
                medicineId,
                newState
            )
        }
    }

    fun markMissed(
        medicineId: Int,
        currentMissedCount: Int
    ) {

        viewModelScope.launch {

            repository.incrementMissedCount(
                medicineId
            )

            repository.updateMedicineState(
                medicineId,
                "MISSED"
            )

            if (currentMissedCount + 1 >= 3) {

                repository.markHighRisk(
                    medicineId
                )
            }
        }
    }

    fun markTaken(
        medicineId: Int
    ) {

        viewModelScope.launch {

            repository.updateMedicineState(
                medicineId,
                "TAKEN"
            )
        }
    }



    fun deleteMedicine(
        medicine: MedicineEntity
    ) {

        viewModelScope.launch {

            repository.deleteMedicine(
                medicine
            )
        }
    }


    val totalMedicines =
        repository.getTotalMedicines()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                0
            )

    val takenCount =
        repository.getTakenCount()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                0
            )

    val missedCount =
        repository.getMissedCount()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                0
            )

    val highRiskCount =
        repository.getHighRiskCount()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                0
            )
}