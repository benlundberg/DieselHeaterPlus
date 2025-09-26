package com.app.dieselheaterplus.features.dieselheater.status.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.app.dieselheaterplus.features.dieselheater.status.data.local.entities.StatusEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface StatusDao {
    @Insert
    suspend fun insert(statusEntity: StatusEntity)

    @Update
    suspend fun update(statusEntity: StatusEntity)

    @Delete
    suspend fun delete(statusEntity: StatusEntity)

    @Delete
    suspend fun deleteAll(statusEntities: List<StatusEntity>)

    @Query("SELECT * FROM diesel_status")
    fun getAllStatusFlow(): Flow<List<StatusEntity>>

    @Query("SELECT * FROM diesel_status")
    suspend fun getAllStatus(): List<StatusEntity>

    @Query("SELECT * FROM diesel_status WHERE id = :id")
    suspend fun getStatusById(id: Int): StatusEntity?
}