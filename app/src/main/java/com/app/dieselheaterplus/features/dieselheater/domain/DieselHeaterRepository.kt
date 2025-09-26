package com.app.dieselheaterplus.features.dieselheater.domain

import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterItem

interface DieselHeaterRepository {
    suspend fun saveDieselHeater(dieselHeaterItem: DieselHeaterItem)
    suspend fun getDieselHeater(): DieselHeaterItem?
    suspend fun deleteDieselHeater()
}