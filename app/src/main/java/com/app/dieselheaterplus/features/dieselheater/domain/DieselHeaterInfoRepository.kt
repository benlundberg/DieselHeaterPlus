package com.app.dieselheaterplus.features.dieselheater.domain

import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoItem
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType
import kotlinx.coroutines.flow.Flow

interface DieselHeaterInfoRepository {
    suspend fun clearDieselHeaterInfo()
    suspend fun saveDieselHeaterInfo(dieselHeaterInfoItem: DieselHeaterInfoItem): Long
    fun getDieselHeaterInfoFlow(): Flow<List<DieselHeaterInfoItem>>
    suspend fun getDieselHeaterInfo(): List<DieselHeaterInfoItem>
    suspend fun deleteDieselHeaterInfo(id: Long)
    suspend fun deleteDieselHeaterInfo(typesToDelete: List<DieselHeaterInfoType>)
}