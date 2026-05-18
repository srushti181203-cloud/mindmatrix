package com.budakattu.sante.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val productId: Int,
    val buyerName: String,
    val buyerPhone: String,
    val address: String,
    val pincode: String,
    val quantity: Int,
    val totalAmount: Double,
    val orderStatus: String, // Pending Harvest, Ready to Ship, Delivered
    val orderDate: Long,
    val syncedToServer: Boolean = false
)
