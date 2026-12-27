package com.example.kron_2k.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Room entity representing an appointment linked to a [Professional] via foreign key.
 * Deleting the associated professional automatically deletes its appointments (CASCADE).
 */
@Entity(
    tableName = "appointments",
    foreignKeys = [
        ForeignKey(
            entity = Professional::class,
            parentColumns = ["id"],
            childColumns = ["idPro"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("idPro")]
)
data class Appointment(
    @PrimaryKey(autoGenerate = true)
    val idAppointment: Int = 0,
    val title: String,
    val time: String,
    val date: String,
    val idPro: Int
)


