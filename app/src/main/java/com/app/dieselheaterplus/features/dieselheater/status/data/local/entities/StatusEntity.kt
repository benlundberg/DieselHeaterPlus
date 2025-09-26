package com.app.dieselheaterplus.features.dieselheater.status.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "diesel_status")
data class StatusEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val time: String,
    val date: String,
    val message: String
)