package com.budakattu.sante.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "families")
data class FamilyEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val familyName: String,
    val village: String,
    val totalEarnings: Double = 0.0,
    val productsSupplied: Int = 0
)
