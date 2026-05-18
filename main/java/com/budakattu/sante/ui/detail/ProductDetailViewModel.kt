package com.budakattu.sante.ui.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattu.sante.data.local.entity.FamilyEntity
import com.budakattu.sante.data.local.entity.OrderEntity
import com.budakattu.sante.data.local.entity.ProductEntity
import com.budakattu.sante.data.local.entity.SupplyLogEntity
import com.budakattu.sante.domain.repository.FamilyRepository
import com.budakattu.sante.domain.repository.OrderRepository
import com.budakattu.sante.domain.repository.ProductRepository
import com.budakattu.sante.domain.repository.SupplyLogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val familyRepository: FamilyRepository,
    private val orderRepository: OrderRepository,
    private val supplyLogRepository: SupplyLogRepository,
    private val cartRepository: com.budakattu.sante.domain.repository.CartRepository,
    private val notificationService: com.budakattu.sante.util.NotificationService,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val productId: Int = savedStateHandle.get<Int>("productId") ?: -1

    private val _product = MutableStateFlow<ProductEntity?>(null)
    val product = _product.asStateFlow()

    private val _family = MutableStateFlow<FamilyEntity?>(null)
    val family = _family.asStateFlow()

    private val _orderPlaced = MutableStateFlow(false)
    val orderPlaced = _orderPlaced.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            productRepository.getProductById(productId).collect { p ->
                _product.value = p
                if (p != null) {
                    val fam = familyRepository.getFamilyById(p.familyId).firstOrNull()
                    _family.value = fam
                }
            }
        }
    }

    fun addToCart(quantity: Int) {
        viewModelScope.launch {
            cartRepository.addToCart(productId, quantity)
        }
    }

    fun placeOrder(name: String, phone: String, address: String, pincode: String, quantity: Int) {
        viewModelScope.launch {
            val p = _product.value ?: return@launch
            val fam = _family.value
            val now = System.currentTimeMillis()

            // 1. Insert the order
            val order = OrderEntity(
                productId = p.id,
                buyerName = name,
                buyerPhone = phone,
                address = address,
                pincode = pincode,
                quantity = quantity,
                totalAmount = quantity * p.pricePerUnit,
                orderStatus = "Pending Harvest",
                orderDate = now,
                syncedToServer = false
            )
            orderRepository.placeOrder(order)

            // 2. Decrease stock
            productRepository.decreaseStock(p.id, quantity)

            // 3. Automatically create a matching supply log entry so the
            //    tribal family's supply record stays in sync with orders placed
            val supplyLog = SupplyLogEntity(
                productId = p.id,
                familyName = fam?.familyName ?: "Unknown Family",
                village = fam?.village ?: "Unknown Village",
                quantitySupplied = quantity,
                harvestDate = now,
                isPaid = false,
                syncedToServer = false
            )
            supplyLogRepository.insertSupplyLog(supplyLog)

            notificationService.sendOrderConfirmation("BS-${now % 10000}", p.name)

            _orderPlaced.value = true
        }
    }

    fun resetOrderPlaced() {
        _orderPlaced.value = false
    }
}
