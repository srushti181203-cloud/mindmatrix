package com.budakattu.sante.data.repository

import com.budakattu.sante.data.local.dao.OrderDao
import com.budakattu.sante.data.local.entity.OrderEntity
import com.budakattu.sante.domain.repository.OrderRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class OrderRepositoryImpl @Inject constructor(
    private val orderDao: OrderDao
) : OrderRepository {
    override fun getAllOrders(): Flow<List<OrderEntity>> = orderDao.getAllOrders()

    override suspend fun placeOrder(order: OrderEntity): Long = orderDao.insertOrder(order)

    override suspend fun deleteOrder(orderId: Int) = orderDao.deleteOrder(orderId)

    override suspend fun getUnsyncedOrders(): List<OrderEntity> = orderDao.getUnsyncedOrders()

    override suspend fun markAllAsSynced() {
        orderDao.markAllAsSynced()
    }
}
