package com.app.dieselheaterplus.features.dieselheater.domain.model

data class DieselHeaterInfoItem(
    val id: Long,
    val type: DieselHeaterInfoType,
    val time: String,
    val date: String,
    val timestamp: Long
)