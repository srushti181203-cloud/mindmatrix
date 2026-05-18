package com.budakattu.sante.ui.detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.budakattu.sante.data.local.entity.ProductEntity
import com.budakattu.sante.ui.home.HomeViewModel
import com.budakattu.sante.ui.components.ProductCard
import com.budakattu.sante.ui.theme.BackgroundCream

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllProductsScreen(
    onNavigateBack: () -> Unit,
    onProductClick: (Int) -> Unit,
    onNavigateToCart: () -> Unit,
    onAddToCart: (ProductEntity) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val allProducts by viewModel.allProducts.collectAsState()
    
    val cartViewModel: com.budakattu.sante.ui.cart.CartViewModel = hiltViewModel()
    val cartItems by cartViewModel.cartItems.collectAsState()
    val cartCount = cartItems.sumOf { it.cartItem.quantity }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("All Products", fontWeight = FontWeight.Bold, color = Color.Black) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.Black)
                    }
                },
                actions = {
                    IconButton(onClick = onNavigateToCart) {
                        BadgedBox(
                            badge = { if (cartCount > 0) Badge { Text("$cartCount") } }
                        ) {
                            Icon(Icons.Default.ShoppingCart, contentDescription = "Cart", tint = Color.Black)
                        }
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(BackgroundCream)
        ) {
            if (allProducts.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No products available.", color = Color.Black)
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(items = allProducts, key = { it.id }) { product ->
                        ProductCard(
                            product = product,
                            onClick = onProductClick,
                            onAddToCart = { onAddToCart(product) },
                            onDelete = { viewModel.deleteProduct(it) }
                        )
                    }
                }
            }
        }
    }
}