package com.budakattu.sante.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.budakattu.sante.ui.navigation.BottomNavScreens
import com.budakattu.sante.ui.theme.AccentAmber
import com.budakattu.sante.ui.theme.PrimaryGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BudakattuTopBar(
    title: String,
    isOffline: Boolean,
    unsyncedCount: Int,
    onToggleOffline: () -> Unit,
    onSyncNow: () -> Unit
) {
    TopAppBar(
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "🍃 Budakattu-Sante", fontWeight = FontWeight.Bold, color = Color.White)
            }
        },
        actions = {
            if (isOffline) {
                IconButton(onClick = onToggleOffline) {
                    Icon(Icons.Default.CloudOff, contentDescription = "Offline Mode", tint = AccentAmber)
                }
            } else {
                IconButton(onClick = onToggleOffline) {
                    Icon(Icons.Default.Sync, contentDescription = "Online", tint = Color.White)
                }
            }
            if (unsyncedCount > 0) {
                Badge(
                    containerColor = AccentAmber,
                    contentColor = Color.White
                ) {
                    Text("$unsyncedCount")
                }
                TextButton(onClick = onSyncNow) {
                    Text("Sync", color = Color.White)
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = PrimaryGreen
        )
    )
}

@Composable
fun BudakattuBottomNav(navController: NavHostController) {
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    NavigationBar(
        containerColor = Color.White,
        tonalElevation = 8.dp
    ) {
        BottomNavScreens.forEach { screen ->
            NavigationBarItem(
                selected = currentRoute == screen.route,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.startDestinationId) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                },
                icon = { Icon(screen.icon, contentDescription = screen.title) },
                label = { Text(screen.title) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = PrimaryGreen,
                    selectedTextColor = PrimaryGreen,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray,
                    indicatorColor = com.budakattu.sante.ui.theme.BackgroundCream
                )
            )
        }
    }
}
