package com.app.dieselheaterplus.features.dieselheater.data.source

import com.app.dieselheaterplus.features.dieselheater.data.local.dao.DieselHeaterInfoDao
import com.app.dieselheaterplus.features.dieselheater.data.local.mapper.asDomainModel
import com.app.dieselheaterplus.features.dieselheater.data.local.mapper.asEntity
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterInfoRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoItem
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType
import javax.inject.Inject

class DieselHeaterInfoRepositoryImpl @Inject constructor(
    private val dieselHeaterInfoDao: DieselHeaterInfoDao
): DieselHeaterInfoRepository {

    override suspend fun saveDieselHeaterInfo(dieselHeaterInfoItem: DieselHeaterInfoItem): Long {
        // Each time we save a new item we delete old items
        clearDieselHeaterInfo()

        return dieselHeaterInfoDao.insert(dieselHeaterInfoItem.asEntity())
    }

    override suspend fun getDieselHeaterInfo(): List<DieselHeaterInfoItem> {
        // First we can delete old items
        clearDieselHeaterInfo()

        val infoItems = dieselHeaterInfoDao.getAllDieselHeaterInfo().map { it.asDomainModel() }
        return infoItems
    }

    override suspend fun deleteDieselHeaterInfo(id: Long) {
        dieselHeaterInfoDao.delete(id)
    }

    override suspend fun deleteStartedHeaters() {
        val items = dieselHeaterInfoDao.getAllDieselHeaterInfo().map { it.asDomainModel() }
        val toDelete = items.filter { it.type == DieselHeaterInfoType.STARTED }
        dieselHeaterInfoDao.deleteAll(toDelete.map { it.asEntity() })
    }

    private suspend fun clearDieselHeaterInfo() {
        val now = System.currentTimeMillis()
        val thirtyMinutes = 30 * 60 * 1000 // ms

        val items = dieselHeaterInfoDao.getAllDieselHeaterInfo().map { it.asDomainModel() }

        val toDelete = items.filterNot { item ->
            when (item.type) {
                DieselHeaterInfoType.STARTED -> item.timestamp >= now - thirtyMinutes
                DieselHeaterInfoType.TIMER -> item.timestamp >= now
            }
        }

        if (toDelete.isEmpty()) return

        dieselHeaterInfoDao.deleteAll(toDelete.map { it.asEntity() })
    }
}