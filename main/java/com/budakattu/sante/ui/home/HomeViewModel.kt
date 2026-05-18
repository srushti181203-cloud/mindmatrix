package com.budakattu.sante.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.budakattu.sante.data.local.entity.ProductEntity
import com.budakattu.sante.domain.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _selectedCategory = MutableStateFlow("All")
    val selectedCategory = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    val categories = listOf("All", "Raw Honey", "Bamboo Crafts", "Forest Herbs", "Essential Oils", "Spices & Grains")

    val allProducts: StateFlow<List<ProductEntity>> = productRepository.getAllProducts()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val products: StateFlow<List<ProductEntity>> = combine(
        allProducts,
        _selectedCategory,
        _searchQuery
    ) { allProductsList, category, query ->
        allProductsList.filter { product ->
            val matchesCategory = category == "All" || product.category == category
            val matchesQuery = query.isEmpty() || 
                product.name.contains(query, ignoreCase = true) || 
                product.nameKannada.contains(query, ignoreCase = true) ||
                product.category.contains(query, ignoreCase = true) ||
                product.season.contains(query, ignoreCase = true)
            matchesCategory && matchesQuery
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    private val _isRefreshing = MutableStateFlow(false)
    val isRefreshing = _isRefreshing.asStateFlow()

    fun selectCategory(category: String) {
        _selectedCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun refreshProducts() {
        viewModelScope.launch {
            _isRefreshing.value = true
            delay(1500)
            _isRefreshing.value = false
        }
    }

    fun addNewProduct(name: String, price: Double, category: String, imageUrl: String) {
        viewModelScope.launch {
            val newProduct = ProductEntity(
                id = 0,
                name = name,
                nameKannada = "ಕಾಡು ಉತ್ಪನ್ನ", // Simulated translation
                description = "A fresh harvest from the forest.",
                category = category,
                imageUrl = imageUrl,
                pricePerUnit = price,
                unit = "kg",
                stockAvailable = 10,
                season = "All Year",
                familyId = 1
            )
            productRepository.addProduct(newProduct)
        }
    }

    fun deleteProduct(productId: Int) {
        viewModelScope.launch {
            productRepository.deleteProduct(productId)
        }
    }
}
