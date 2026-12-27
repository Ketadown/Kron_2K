package com.example.kron_2k.data

import androidx.room.Embedded
import androidx.room.Relation

/**
 * Model holding the relation between an [Appointment] and its associated [Professional].
 */
data class AppointmentWithProfessional(
    @Embedded val appointment: Appointment,
    @Relation(
        parentColumn = "idPro",
        entityColumn = "id"
    )
    val professional: Professional
)