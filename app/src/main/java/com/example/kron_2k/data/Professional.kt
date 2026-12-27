package com.example.kron_2k.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity representing a health professional stored in the "professionals" table.
 */
@Entity(tableName = "professionals")
data class Professional(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val lastName: String,
    val firstName: String,
    val type: ProfessionalType,
    val address: String,
    val postalCode: String,
    val city: String,
    val email: String,
    val phone: String
)

