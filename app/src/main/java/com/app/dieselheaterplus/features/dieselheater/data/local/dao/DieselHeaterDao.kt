package com.app.dieselheaterplus.features.dieselheater.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.app.dieselheaterplus.features.dieselheater.data.local.entities.DieselHeaterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DieselHeaterDao {
    @Insert
    suspend fun insert(dieselHeaterEntity: DieselHeaterEntity)

    @Update
    suspend fun update(dieselHeaterEntity: DieselHeaterEntity)

    @Delete
    suspend fun delete(dieselHeaterEntity: DieselHeaterEntity)

    @Delete
    suspend fun deleteAll(dieselHeaterEntities: List<DieselHeaterEntity>)

    @Query("SELECT * FROM diesel_heaters")
    suspend fun getAllDieselHeaters(): List<DieselHeaterEntity>

    @Query("SELECT * FROM diesel_heaters LIMIT 1")
    fun getDieselHeaterEntityFlow(): Flow<DieselHeaterEntity?>

    @Query("SELECT * FROM diesel_heaters WHERE id = :id")
    suspend fun getDieselHeaterById(id: Int): DieselHeaterEntity?
}