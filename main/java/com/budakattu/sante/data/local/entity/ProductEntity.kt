package com.budakattu.sante.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val nameKannada: String,
    val description: String,
    val category: String, // Honey, Crafts, Herbs, Fruits, etc.
    val pricePerUnit: Double,
    val unit: String, // kg, lit, piece
    val stockAvailable: Int,
    val season: String, // e.g. "Summer", "Monsoon", "All Year"
    val familyId: Int, // The tribal family supplying this
    val imageUrl: String,
    val isAvailable: Boolean = true
)
