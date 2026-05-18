package com.budakattu.sante.ui.orders

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattu.sante.data.local.entity.OrderEntity
import com.budakattu.sante.data.local.entity.OrderWithProduct
import com.budakattu.sante.data.local.entity.ProductEntity
import com.budakattu.sante.domain.repository.OrderRepository
import com.budakattu.sante.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OrderViewModel @Inject constructor(
    private val orderRepository: OrderRepository,
    private val productRepository: ProductRepository
) : ViewModel() {

    val myOrders: StateFlow<List<OrderWithProduct>> = combine(
        orderRepository.getAllOrders(),
        productRepository.getAllProducts()
    ) { orders, products ->
        orders.map { order ->
            OrderWithProduct(
                order = order,
                product = products.find { it.id == order.productId }
            )
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun deleteOrder(orderId: Int) {
        viewModelScope.launch {
            orderRepository.deleteOrder(orderId)
        }
    }
}
