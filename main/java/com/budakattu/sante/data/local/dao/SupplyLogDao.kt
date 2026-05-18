package com.budakattu.sante.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.budakattu.sante.data.local.entity.SupplyLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SupplyLogDao {
    @Query("SELECT * FROM supply_logs ORDER BY harvestDate DESC")
    fun getAllSupplyLogs(): Flow<List<SupplyLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSupplyLog(supplyLog: SupplyLogEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSupplyLogs(supplyLogs: List<SupplyLogEntity>)

    @Update
    suspend fun updateSupplyLog(supplyLog: SupplyLogEntity)

    @Query("SELECT * FROM supply_logs WHERE syncedToServer = 0")
    suspend fun getUnsyncedLogs(): List<SupplyLogEntity>
    
    @Query("UPDATE supply_logs SET syncedToServer = 1 WHERE syncedToServer = 0")
    suspend fun markAllAsSynced()

    @Query("DELETE FROM supply_logs WHERE id = :logId")
    suspend fun deleteSupplyLog(logId: Int)
}
