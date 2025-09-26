package com.app.dieselheaterplus.features.dieselheater.data.local.mapper

import com.app.dieselheaterplus.features.dieselheater.data.local.entities.DieselHeaterEntity
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterItem

fun DieselHeaterItem.asEntity() = DieselHeaterEntity(
    name = name,
    prefix = prefix,
    phoneNumber = phoneNumber,
    startIndex = startIndex
)

fun DieselHeaterEntity.asDomainModel() = DieselHeaterItem(
    name = name,
    prefix = prefix,
    phoneNumber = phoneNumber,
    startIndex = startIndex
)