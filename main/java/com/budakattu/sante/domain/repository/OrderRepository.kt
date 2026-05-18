package com.budakattu.sante.domain.repository

import com.budakattu.sante.data.local.entity.OrderEntity
import kotlinx.coroutines.flow.Flow

interface OrderRepository {
    fun getAllOrders(): Flow<List<OrderEntity>>
    suspend fun placeOrder(order: OrderEntity): Long
    suspend fun deleteOrder(orderId: Int)
    suspend fun getUnsyncedOrders(): List<OrderEntity>
    suspend fun markAllAsSynced()
}
