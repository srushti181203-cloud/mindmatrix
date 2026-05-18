package com.budakattu.sante.ui.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattu.sante.data.local.dao.CartDao
import com.budakattu.sante.data.local.entity.CartItemEntity
import com.budakattu.sante.data.local.entity.ProductEntity
import com.budakattu.sante.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CartWithProduct(
    val cartItem: CartItemEntity,
    val product: ProductEntity?
)

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartDao: CartDao,
    private val productRepository: ProductRepository
) : ViewModel() {

    val cartItems: StateFlow<List<CartWithProduct>> = combine(
        cartDao.getCartItems(),
        productRepository.getAllProducts()
    ) { cartItems, products ->
        cartItems.map { cartItem ->
            val product = products.find { it.id == cartItem.productId }
            CartWithProduct(cartItem, product)
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun updateQuantity(productId: Int, quantity: Int) {
        viewModelScope.launch {
            if (quantity > 0) {
                cartDao.updateQuantity(productId, quantity)
            } else {
                // If quantity is 0, remove the item from the cart
                cartDao.removeFromCart(CartItemEntity(productId, 0))
            }
        }
    }

    fun removeFromCart(cartItem: CartItemEntity) {
        viewModelScope.launch {
            cartDao.removeFromCart(cartItem)
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartDao.clearCart()
        }
    }

    fun addToCart(cartItem: CartItemEntity) {
        viewModelScope.launch {
            cartDao.addToCart(cartItem)
        }
    }
}