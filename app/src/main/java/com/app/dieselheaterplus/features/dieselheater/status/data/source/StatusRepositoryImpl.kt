package com.app.dieselheaterplus.features.dieselheater.status.data.source

import com.app.dieselheaterplus.features.dieselheater.status.data.local.dao.StatusDao
import com.app.dieselheaterplus.features.dieselheater.status.data.local.mapper.asDomainModel
import com.app.dieselheaterplus.features.dieselheater.status.data.local.mapper.asEntity
import com.app.dieselheaterplus.features.dieselheater.status.domain.StatusRepository
import com.app.dieselheaterplus.features.dieselheater.status.domain.model.StatusItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class StatusRepositoryImpl @Inject constructor(
    private val statusDao: StatusDao
): StatusRepository {
    override suspend fun saveStatus(statusItem: StatusItem) {
        statusDao.insert(statusItem.asEntity())
    }

    override suspend fun getStatus(): List<StatusItem> {
        return statusDao.getAllStatus().map { it.asDomainModel() }
    }

    override suspend fun deleteStatus(id: Int) {
        statusDao.delete(statusDao.getStatusById(id) ?: return)
    }

    override suspend fun deleteStatus() {
        statusDao.deleteAll(statusDao.getAllStatus())
    }

    override fun getStatusFlow(): Flow<List<StatusItem>> {
        return statusDao.getAllStatusFlow().map { list ->
            list.map { it.asDomainModel() }
        }
    }
}