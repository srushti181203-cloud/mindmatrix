package com.budakattu.sante

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.budakattu.sante.data.local.entity.CartItemEntity
import com.budakattu.sante.ui.components.BudakattuBottomNav
import com.budakattu.sante.ui.components.BudakattuTopBar
import com.budakattu.sante.ui.home.HomeScreen
import com.budakattu.sante.ui.home.CategoryProductsScreen
import com.budakattu.sante.ui.detail.AllProductsScreen
import com.budakattu.sante.ui.profile.ProfileScreen
import com.budakattu.sante.ui.detail.ProductDetailScreen
import com.budakattu.sante.ui.supply.SupplyLogScreen
import com.budakattu.sante.ui.info.MspInfoScreen
import com.budakattu.sante.ui.orders.MyOrdersScreen
import com.budakattu.sante.ui.navigation.Screen
import com.budakattu.sante.ui.sync.SyncViewModel
import com.budakattu.sante.ui.orders.TrackingScreen

@Composable
fun BudakattuSanteApp() {
    val navController = rememberNavController()
    val appViewModel: AppViewModel = hiltViewModel()
    val onboardingCompleted by appViewModel.onboardingCompleted.collectAsState()
    
    val syncViewModel: SyncViewModel = hiltViewModel()
    val unsyncedCount by syncViewModel.unsyncedCount.collectAsState()
    val syncMessage by syncViewModel.syncMessage.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    if (!onboardingCompleted) {
        com.budakattu.sante.ui.onboarding.OnboardingScreen(
            onFinish = { appViewModel.completeOnboarding() }
        )
        return
    }

    val isLoggedIn by appViewModel.isLoggedIn.collectAsState()
    if (!isLoggedIn) {
        com.budakattu.sante.ui.auth.AuthScreen(
            onLoginSuccess = { appViewModel.login() }
        )
        return
    }

    LaunchedEffect(syncMessage) {
        syncMessage?.let {
            snackbarHostState.showSnackbar(it)
            syncViewModel.clearMessage()
        }
    }


    Scaffold(
        bottomBar = {
            BudakattuBottomNav(navController = navController)
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(paddingValues)
        ) {
            composable(Screen.Home.route) {
                HomeScreen(
                    onProductClick = { productId ->
                        navController.navigate(Screen.ProductDetail.createRoute(productId))
                    },
                    onCartClick = {
                        navController.navigate(Screen.Cart.route)
                    },
                    onProfileClick = {
                        navController.navigate("profile")
                    },
                    onOrdersClick = {
                        navController.navigate(Screen.MyOrders.route)
                    },
                    onInfoClick = {
                        navController.navigate(Screen.MspInfo.route)
                    },
                    onViewAllProducts = { _ -> navController.navigate("all_products") },
                    onCategoryClick = { category ->
                        navController.navigate("category/$category")
                    }
                )
            }
            composable(Screen.SupplyLog.route) {
                SupplyLogScreen(
                    onNavigateToProfile = { navController.navigateUp() }
                )
            }
            composable("profile") {
                ProfileScreen(
                    onNavigateBack = { navController.navigateUp() },
                    onNavigateToOrders = {
                        navController.navigate(Screen.MyOrders.route)
                    },
                    onSignOut = { appViewModel.logout() }
                )
            }
            composable("all_products") {
                val cartViewModel: com.budakattu.sante.ui.cart.CartViewModel = hiltViewModel()
                AllProductsScreen(
                    onNavigateBack = { navController.navigateUp() },
                    onProductClick = { productId ->
                        navController.navigate(Screen.ProductDetail.createRoute(productId))
                    },
                    onNavigateToCart = { navController.navigate(Screen.Cart.route) },
                    onAddToCart = { product ->
                        cartViewModel.addToCart(CartItemEntity(product.id, 1))
                    }
                )
            }
            composable(
                route = "category/{categoryName}",
                arguments = listOf(navArgument("categoryName") { type = NavType.StringType })
            ) { backStackEntry ->
                val categoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
                val cartViewModel: com.budakattu.sante.ui.cart.CartViewModel = hiltViewModel()
                CategoryProductsScreen(
                    categoryName = categoryName,
                    onNavigateBack = { navController.navigateUp() },
                    onProductClick = { productId ->
                        navController.navigate(Screen.ProductDetail.createRoute(productId))
                    },
                    onNavigateToCart = { navController.navigate(Screen.Cart.route) },
                    onAddToCart = { product ->
                        cartViewModel.addToCart(CartItemEntity(product.id, 1))
                    }
                )
            }
            composable(Screen.MspInfo.route) {
                MspInfoScreen()
            }
            composable(Screen.MyOrders.route) {
                MyOrdersScreen(
                    onNavigateBack = { navController.navigateUp() },
                    onTrackOrder = { orderId ->
                        navController.navigate(Screen.Tracking.createRoute(orderId))
                    }
                )
            }
            composable(Screen.Cart.route) {
                com.budakattu.sante.ui.cart.CartScreen(
                    onNavigateBack = { navController.navigateUp() },
                    onCheckout = {
                        navController.navigate(Screen.Payment.route)
                    }
                )
            }
            composable(Screen.Payment.route) {
                com.budakattu.sante.ui.payment.PaymentScreen(
                    onNavigateBack = { navController.navigateUp() },
                    onPaymentSuccess = {
                        navController.navigate(Screen.MyOrders.route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
            composable(
                route = Screen.ProductDetail.route,
                arguments = listOf(navArgument("productId") { type = NavType.IntType })
            ) {
                ProductDetailScreen(
                    onNavigateBack = { navController.navigateUp() },
                    onNavigateToCart = { navController.navigate(Screen.Cart.route) },
                    onNavigateToOrders = {
                        navController.navigate(Screen.Payment.route)
                    },
                    onNavigateToProfile = { navController.navigate("profile") }
                )
            }
            composable(
                route = Screen.Tracking.route,
                arguments = listOf(navArgument("orderId") { type = NavType.StringType })
            ) { backStackEntry ->
                val orderId = backStackEntry.arguments?.getString("orderId") ?: ""
                TrackingScreen(
                    orderId = orderId,
                    onNavigateBack = { navController.navigateUp() }
                )
            }
        }
    }
}
