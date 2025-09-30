package com.app.dieselheaterplus.features.dieselheater.data.source

import com.app.dieselheaterplus.features.dieselheater.data.local.dao.DieselHeaterDao
import com.app.dieselheaterplus.features.dieselheater.data.local.mapper.asDomainModel
import com.app.dieselheaterplus.features.dieselheater.data.local.mapper.asEntity
import com.app.dieselheaterplus.features.dieselheater.domain.DieselHeaterRepository
import com.app.dieselheaterplus.features.dieselheater.domain.model.DieselHeaterItem
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DieselHeaterRepositoryImpl @Inject constructor(
    private val dieselHeaterDao: DieselHeaterDao
) : DieselHeaterRepository {

    override suspend fun saveDieselHeater(dieselHeaterItem: DieselHeaterItem) {
        // We delete all diesel heaters in the database because we should only have one
        dieselHeaterDao.deleteAll(dieselHeaterDao.getAllDieselHeaters())

        // Insert the new diesel heater
        dieselHeaterDao.insert(dieselHeaterItem.asEntity())
    }

    override suspend fun getDieselHeater(): DieselHeaterItem? {
        // We only work with one diesel heater, return first
        return dieselHeaterDao.getAllDieselHeaters().firstOrNull()?.asDomainModel()
    }

    override suspend fun deleteDieselHeater() {
        dieselHeaterDao.deleteAll(dieselHeaterDao.getAllDieselHeaters())
    }

    override fun getDieselHeaterFlow(): Flow<DieselHeaterItem?> {
        return dieselHeaterDao.getDieselHeaterEntityFlow().map { it?.asDomainModel() }
    }
}