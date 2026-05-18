package com.budakattu.sante.domain.repository

import com.budakattu.sante.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    fun getAllProducts(): Flow<List<ProductEntity>>
    fun getProductsByCategory(category: String): Flow<List<ProductEntity>>
    fun getProductById(productId: Int): Flow<ProductEntity>
    suspend fun decreaseStock(productId: Int, quantity: Int)
    suspend fun addProduct(product: ProductEntity)
    suspend fun deleteProduct(productId: Int)
}
