package com.example.smartmedicinereminder.fsm

enum class MedicineState {
    SCHEDULED,
    REMINDER_SENT,
    TAKEN,
    MISSED,
    HIGH_RISK
}
