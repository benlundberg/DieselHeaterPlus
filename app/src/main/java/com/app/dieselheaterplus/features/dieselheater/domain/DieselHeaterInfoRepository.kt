package com.app.dieselheaterplus.features.dieselheater.domain

import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoItem

interface DieselHeaterInfoRepository {
    suspend fun saveDieselHeaterInfo(dieselHeaterInfoItem: DieselHeaterInfoItem): Long
    suspend fun getDieselHeaterInfo(): List<DieselHeaterInfoItem>
    suspend fun deleteDieselHeaterInfo(id: Long)
    suspend fun deleteStartedHeaters()
}