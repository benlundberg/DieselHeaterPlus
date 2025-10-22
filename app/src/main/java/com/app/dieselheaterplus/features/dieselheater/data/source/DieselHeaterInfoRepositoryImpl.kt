package com.app.dieselheaterplus.features.dieselheater.data.source

import com.app.dieselheaterplus.features.dieselheater.data.local.dao.DieselHeaterInfoDao
import com.app.dieselheaterplus.features.dieselheater.data.local.mapper.asDomainModel
import com.app.dieselheaterplus.features.dieselheater.data.local.mapper.asEntity
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterInfoRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoItem
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterInfoType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DieselHeaterInfoRepositoryImpl @Inject constructor(
    private val dieselHeaterInfoDao: DieselHeaterInfoDao
): DieselHeaterInfoRepository {

    override suspend fun saveDieselHeaterInfo(dieselHeaterInfoItem: DieselHeaterInfoItem): Long {
        // Each time we save a new item we clear old items
        clearDieselHeaterInfo()

        return dieselHeaterInfoDao.insert(dieselHeaterInfoItem.asEntity())
    }

    override fun getDieselHeaterInfoFlow(): Flow<List<DieselHeaterInfoItem>> {
        return dieselHeaterInfoDao.getAllDieselHeaterInfoFlow().map { list -> list.map { it.asDomainModel() } }
    }

    override suspend fun getDieselHeaterInfo(): List<DieselHeaterInfoItem> {
        clearDieselHeaterInfo()
        return dieselHeaterInfoDao.getAllDieselHeaterInfo().map { it.asDomainModel() }
    }

    override suspend fun deleteDieselHeaterInfo(id: Long) {
        dieselHeaterInfoDao.delete(id)
    }

    override suspend fun deleteDieselHeaterInfo(typesToDelete: List<DieselHeaterInfoType>) {
        val items = dieselHeaterInfoDao.getAllDieselHeaterInfo().map { it.asDomainModel() }
        val toDelete = items.filter { typesToDelete.contains(it.type) }
        dieselHeaterInfoDao.deleteAll(toDelete.map { it.asEntity() })
    }

    override suspend fun clearDieselHeaterInfo() {
        val now = System.currentTimeMillis()
        val thirtyMinutes = 30 * 60 * 1000 // ms

        val items = dieselHeaterInfoDao.getAllDieselHeaterInfo().map { it.asDomainModel() }

        val toDelete = items.filterNot { item ->
            when (item.type) {
                DieselHeaterInfoType.STARTED -> item.timestamp >= now - thirtyMinutes
                DieselHeaterInfoType.TIMER -> item.timestamp >= now
                DieselHeaterInfoType.START_REQUEST -> item.timestamp >= now - 1
            }
        }

        if (toDelete.isEmpty()) return

        dieselHeaterInfoDao.deleteAll(toDelete.map { it.asEntity() })
    }
}