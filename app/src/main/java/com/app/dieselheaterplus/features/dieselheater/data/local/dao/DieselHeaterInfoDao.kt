package com.app.dieselheaterplus.features.dieselheater.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.app.dieselheaterplus.features.dieselheater.data.local.entities.DieselHeaterInfoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DieselHeaterInfoDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(dieselHeaterInfoEntity: DieselHeaterInfoEntity): Long

    @Update
    suspend fun update(dieselHeaterInfoEntity: DieselHeaterInfoEntity)

    @Query("DELETE FROM diesel_heater_info WHERE id = :id")
    suspend fun delete(id: Long)

    @Delete
    suspend fun deleteAll(dieselHeaterInfoEntities: List<DieselHeaterInfoEntity>)

    @Query("SELECT * FROM diesel_heater_info")
    suspend fun getAllDieselHeaterInfo(): List<DieselHeaterInfoEntity>

    @Query("SELECT * FROM diesel_heater_info")
    fun getAllDieselHeaterInfoFlow(): Flow<List<DieselHeaterInfoEntity>>

    @Query("SELECT * FROM diesel_heater_info WHERE id = :id")
    suspend fun getDieselHeaterInfoById(id: Int): DieselHeaterInfoEntity?
}