package com.app.dieselheaterplus.features.dieselheater.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "diesel_heaters")
data class DieselHeaterEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val prefix: String,
    val phoneNumber: String,
    val startIndex: Int
)