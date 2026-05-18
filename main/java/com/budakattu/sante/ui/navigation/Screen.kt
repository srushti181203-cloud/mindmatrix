package com.budakattu.sante.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.outlined.Storefront
import androidx.compose.material.icons.outlined.Handshake
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.AutoGraph
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    object Home : Screen("home", "Market", Icons.Outlined.Storefront)
    object SupplyLog : Screen("supply_log", "Co-op", Icons.Outlined.Handshake)
    object MyOrders : Screen("my_orders", "Dashboard", Icons.Outlined.GridView)
    object MspInfo : Screen("msp_info", "Impact", Icons.Outlined.AutoGraph)
    object ProductDetail : Screen("product_detail/{productId}", "Details", Icons.Filled.Info) {
        fun createRoute(productId: Int) = "product_detail/$productId"
    }
    object Cart : Screen("cart", "Cart", Icons.Filled.ShoppingCart)
    object Payment : Screen("payment", "Payment", Icons.Filled.Info)
    object Auth : Screen("auth", "Login", Icons.Filled.Info)
    object Tracking : Screen("tracking/{orderId}", "Track Order", Icons.Filled.Info) {
        fun createRoute(orderId: String) = "tracking/$orderId"
    }
}

val BottomNavScreens = listOf(
    Screen.Home,
    Screen.SupplyLog,
    Screen.MyOrders,
    Screen.MspInfo
)

