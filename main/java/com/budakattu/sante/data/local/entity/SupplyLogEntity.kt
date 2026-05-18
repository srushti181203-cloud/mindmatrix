package com.budakattu.sante.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "supply_logs")
data class SupplyLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val productId: Int,
    val familyName: String,
    val village: String,
    val quantitySupplied: Int,
    val harvestDate: Long,
    val isPaid: Boolean,
    val syncedToServer: Boolean = false
)
