package com.budakattu.sante.data.repository

import com.budakattu.sante.data.local.dao.SupplyLogDao
import com.budakattu.sante.data.local.entity.SupplyLogEntity
import com.budakattu.sante.domain.repository.SupplyLogRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SupplyLogRepositoryImpl @Inject constructor(
    private val supplyLogDao: SupplyLogDao
) : SupplyLogRepository {
    override fun getAllSupplyLogs(): Flow<List<SupplyLogEntity>> = supplyLogDao.getAllSupplyLogs()

    override suspend fun insertSupplyLog(log: SupplyLogEntity) {
        supplyLogDao.insertSupplyLog(log)
    }

    override suspend fun updateSupplyLog(log: SupplyLogEntity) {
        supplyLogDao.updateSupplyLog(log)
    }

    override suspend fun deleteSupplyLog(logId: Int) {
        supplyLogDao.deleteSupplyLog(logId)
    }

    override suspend fun getUnsyncedLogs(): List<SupplyLogEntity> = supplyLogDao.getUnsyncedLogs()

    override suspend fun markAllAsSynced() {
        supplyLogDao.markAllAsSynced()
    }
}
