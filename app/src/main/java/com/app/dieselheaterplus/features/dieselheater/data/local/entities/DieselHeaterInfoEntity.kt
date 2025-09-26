package com.app.dieselheaterplus.features.dieselheater.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "diesel_heater_info")
data class DieselHeaterInfoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val type: String,
    val time: String,
    val date: String,
    val timestamp: Long
)