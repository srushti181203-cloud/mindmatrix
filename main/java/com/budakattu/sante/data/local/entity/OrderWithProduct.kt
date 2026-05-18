package com.budakattu.sante.data.local.entity

import androidx.room.Embedded
import androidx.room.Relation

data class OrderWithProduct(
    @Embedded val order: OrderEntity,
    @Relation(
        parentColumn = "productId",
        entityColumn = "id"
    )
    val product: ProductEntity?
)
