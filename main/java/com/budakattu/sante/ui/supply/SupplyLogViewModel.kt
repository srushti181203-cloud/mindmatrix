package com.budakattu.sante.ui.supply

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattu.sante.data.local.entity.SupplyLogEntity
import com.budakattu.sante.domain.repository.SupplyLogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SupplyLogViewModel @Inject constructor(
    private val supplyLogRepository: SupplyLogRepository
) : ViewModel() {

    val supplyLogs: StateFlow<List<SupplyLogEntity>> = supplyLogRepository.getAllSupplyLogs()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun togglePaymentStatus(log: SupplyLogEntity) {
        viewModelScope.launch {
            supplyLogRepository.updateSupplyLog(log.copy(isPaid = !log.isPaid, syncedToServer = false))
        }
    }

    fun deleteSupplyLog(logId: Int) {
        viewModelScope.launch {
            supplyLogRepository.deleteSupplyLog(logId)
        }
    }

    fun addSupplyLog(productId: Int, familyName: String, village: String, quantity: Int) {
        viewModelScope.launch {
            val log = SupplyLogEntity(
                productId = productId,
                familyName = familyName,
                village = village,
                quantitySupplied = quantity,
                harvestDate = System.currentTimeMillis(),
                isPaid = false,
                syncedToServer = false
            )
            supplyLogRepository.insertSupplyLog(log)
        }
    }
}
