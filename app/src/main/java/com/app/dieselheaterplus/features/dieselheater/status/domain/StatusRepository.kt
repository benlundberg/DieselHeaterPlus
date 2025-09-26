package com.app.dieselheaterplus.features.dieselheater.status.domain

import com.app.dieselheaterplus.features.dieselheater.status.domain.model.StatusItem
import kotlinx.coroutines.flow.Flow

interface StatusRepository {
    suspend fun saveStatus(statusItem: StatusItem)
    suspend fun getStatus(): List<StatusItem>
    suspend fun deleteStatus(id: Int)
    suspend fun deleteStatus()
    fun getStatusFlow(): Flow<List<StatusItem>>
}