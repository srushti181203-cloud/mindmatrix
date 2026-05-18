package com.budakattu.sante.data.repository

import com.budakattu.sante.data.local.dao.ProductDao
import com.budakattu.sante.data.local.entity.ProductEntity
import com.budakattu.sante.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val productDao: ProductDao
) : ProductRepository {
    override fun getAllProducts(): Flow<List<ProductEntity>> = productDao.getAllProducts()

    override fun getProductsByCategory(category: String): Flow<List<ProductEntity>> = 
        productDao.getProductsByCategory(category)

    override fun getProductById(productId: Int): Flow<ProductEntity> = 
        productDao.getProductById(productId)

    override suspend fun decreaseStock(productId: Int, quantity: Int) {
        productDao.decreaseStock(productId, quantity)
    }

    override suspend fun addProduct(product: ProductEntity) {
        productDao.insertProduct(product)
    }

    override suspend fun deleteProduct(productId: Int) {
        productDao.deleteProductById(productId)
    }
}
