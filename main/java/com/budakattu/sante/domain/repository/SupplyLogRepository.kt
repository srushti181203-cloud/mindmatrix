package com.budakattu.sante.domain.repository

import com.budakattu.sante.data.local.entity.SupplyLogEntity
import kotlinx.coroutines.flow.Flow

interface SupplyLogRepository {
    fun getAllSupplyLogs(): Flow<List<SupplyLogEntity>>
    suspend fun insertSupplyLog(log: SupplyLogEntity)
    suspend fun updateSupplyLog(log: SupplyLogEntity)
    suspend fun deleteSupplyLog(logId: Int)
    suspend fun getUnsyncedLogs(): List<SupplyLogEntity>
    suspend fun markAllAsSynced()
}
