package com.app.dieselheaterplus.features.dieselheater.status.data.local.mapper

import com.app.dieselheaterplus.features.dieselheater.status.data.local.entities.StatusEntity
import com.app.dieselheaterplus.features.dieselheater.status.domain.model.StatusItem

fun StatusItem.asEntity() = StatusEntity(
    id = id,
    time = time,
    date = date,
    message = message
)

fun StatusEntity.asDomainModel() = StatusItem(
    id = id,
    time = time,
    date = date,
    message = message
)