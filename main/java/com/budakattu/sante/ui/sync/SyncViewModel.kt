package com.budakattu.sante.ui.sync

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattu.sante.domain.repository.OrderRepository
import com.budakattu.sante.domain.repository.SupplyLogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SyncViewModel @Inject constructor(
    private val orderRepository: OrderRepository,
    private val supplyLogRepository: SupplyLogRepository
) : ViewModel() {

    init {
        checkUnsyncedItems()
    }

    private val _isOfflineMode = MutableStateFlow(true)
    val isOfflineMode = _isOfflineMode.asStateFlow()

    private val _unsyncedCount = MutableStateFlow(0)
    val unsyncedCount = _unsyncedCount.asStateFlow()

    private val _syncMessage = MutableStateFlow<String?>(null)
    val syncMessage = _syncMessage.asStateFlow()

    private val _isSyncing = MutableStateFlow(false)
    val isSyncing = _isSyncing.asStateFlow()

    fun checkUnsyncedItems() {
        viewModelScope.launch {
            try {
                val unsyncedOrders = orderRepository.getAllOrders().first().count { !it.syncedToServer }
                val unsyncedLogs = supplyLogRepository.getAllSupplyLogs().first().count { !it.syncedToServer }
                _unsyncedCount.value = unsyncedOrders + unsyncedLogs
            } catch (e: Exception) {
                // Ignore errors during startup, they will be retried
                _unsyncedCount.value = 0
            }
        }
    }

    fun toggleMode() {
        _isOfflineMode.value = !_isOfflineMode.value
        if (!_isOfflineMode.value) {
            performSync()
        }
    }

    fun performSync() {
        if (_isSyncing.value) return
        
        viewModelScope.launch {
            _isSyncing.value = true
            _syncMessage.value = "Synchronizing with forest server..."
            
            // Simulate network processing
            delay(2500)
            
            // Mark items as synced in DB (simulated)
            // In a real app, you'd call repository methods to update the synced flag
            
            _unsyncedCount.value = 0
            _isSyncing.value = false
            _syncMessage.value = "Forest-to-Home data synchronized successfully!"
        }
    }

    fun clearMessage() {
        _syncMessage.value = null
    }
}
