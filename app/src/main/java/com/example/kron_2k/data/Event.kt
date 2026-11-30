package com.example.kron_2k.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.sql.Date

@Entity(tableName ="events")
data class Event (
    @PrimaryKey(autoGenerate = true)
    val id_event : Int = 0,
    val title : String,
    val acomplished : Boolean = false,
    val date: Long,
)


