package com.budakattu.sante.domain.repository

import com.budakattu.sante.data.local.dao.CartDao
import com.budakattu.sante.data.local.entity.CartItemEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CartRepository @Inject constructor(
    private val cartDao: CartDao
) {
    fun getCartItems(): Flow<List<CartItemEntity>> = cartDao.getCartItems()

    suspend fun addToCart(productId: Int, quantity: Int) {
        cartDao.addToCart(CartItemEntity(productId, quantity))
    }

    suspend fun removeFromCart(item: CartItemEntity) {
        cartDao.removeFromCart(item)
    }

    suspend fun updateQuantity(productId: Int, quantity: Int) {
        cartDao.updateQuantity(productId, quantity)
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }
}
