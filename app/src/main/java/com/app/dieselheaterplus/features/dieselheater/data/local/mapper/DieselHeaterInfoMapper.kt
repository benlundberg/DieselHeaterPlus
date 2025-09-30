package com.app.dieselheaterplus.features.dieselheater.data.local.mapper

import com.app.dieselheaterplus.features.dieselheater.data.local.entities.DieselHeaterInfoEntity
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoItem
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType

fun DieselHeaterInfoItem.asEntity() = DieselHeaterInfoEntity(
    id = id,
    type = type.asEntity(),
    time = time,
    date = date,
    timestamp = timestamp
)

private fun DieselHeaterInfoType.asEntity() = when (this) {
    DieselHeaterInfoType.TIMER -> "TIMER"
    DieselHeaterInfoType.STARTED -> "STARTED"
    DieselHeaterInfoType.START_REQUEST -> "START_REQUEST"
}

fun DieselHeaterInfoEntity.asDomainModel() = DieselHeaterInfoItem(
    id = id,
    type = type.asDomainModel(),
    time = time,
    date = date,
    timestamp = timestamp
)

private fun String.asDomainModel() = when (this) {
    "TIMER" -> DieselHeaterInfoType.TIMER
    "STARTED" -> DieselHeaterInfoType.STARTED
    "START_REQUEST" -> DieselHeaterInfoType.START_REQUEST
    else -> throw IllegalArgumentException("Invalid DieselHeaterInfoType: $this")
}