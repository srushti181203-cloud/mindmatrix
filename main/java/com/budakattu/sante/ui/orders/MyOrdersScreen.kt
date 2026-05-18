package com.budakattu.sante.ui.orders

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Architecture
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.budakattu.sante.data.local.entity.OrderWithProduct
import com.budakattu.sante.ui.theme.AccentAmber
import com.budakattu.sante.ui.theme.PrimaryGreen
import com.budakattu.sante.ui.theme.SecondaryBrown
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun MyOrdersScreen(
    onNavigateBack: () -> Unit,
    viewModel: OrderViewModel = hiltViewModel(),
    onTrackOrder: (String) -> Unit = {},
    onNavigateToProfile: () -> Unit = {}
) {
    val orders by viewModel.myOrders.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .background(
                androidx.compose.ui.graphics.Brush.verticalGradient(
                    colors = listOf(Color(0xFFE8F5E9), Color.White, Color(0xFFFBFBFB))
                )
            )
    ) {
        // User Profile Header
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(modifier = Modifier.size(100.dp).clickable { onNavigateToProfile() }) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?q=80&w=1974&auto=format&fit=crop",
                    contentDescription = "Profile",
                    modifier = Modifier.fillMaxSize().clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .size(24.dp)
                        .background(Color(0xFFFFB74D), CircleShape)
                        .border(2.dp, Color.White, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Eco, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Namaste, Aditi Sharma", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold, color = Color.Black)
            Text("\"Your support nourishes both forest and home.\"", style = MaterialTheme.typography.bodySmall, color = Color.Gray, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Surface(modifier = Modifier.weight(1f), color = Color(0xFFE8F5E9).copy(alpha = 0.5f), shape = RoundedCornerShape(16.dp)) {
                    Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("5", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = Color.Black)
                        Text("FAMILIES SUPPORTED", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = Color.Gray)
                    }
                }
                Surface(modifier = Modifier.weight(1f), color = Color(0xFFE8F5E9).copy(alpha = 0.5f), shape = RoundedCornerShape(16.dp)) {
                    Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("12kg", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = Color.Black)
                        Text("FOREST CARBON OFFSET", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = Color.Gray)
                    }
                }
            }
        }

        // Pillar of the Forest Banner
        Card(
            modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF5D4037)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.EmojiEvents, contentDescription = null, tint = Color(0xFFFFB74D), modifier = Modifier.size(40.dp))
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text("Pillar of the Forest", color = Color(0xFFFFB74D), fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleMedium)
                    Text("You're in the top 5% of patrons helping preserve the Western Ghats biodiversity.", color = Color.White.copy(alpha = 0.8f), style = MaterialTheme.typography.labelSmall)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // My Pre-orders Header
        Row(modifier = Modifier.padding(horizontal = 24.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.ShoppingBag, contentDescription = null, tint = Color.Gray)
                Spacer(modifier = Modifier.width(8.dp))
                Text("My Pre-orders", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = Color.Black)
            }
            Text("View History", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = Color(0xFF8D6E63))
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Orders with Tracking
        Column(modifier = Modifier.padding(horizontal = 24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            if (orders.isEmpty()) {
                Box(modifier = Modifier.fillMaxWidth().height(100.dp), contentAlignment = Alignment.Center) {
                    Text("No active orders", color = Color.Gray)
                }
            } else {
                orders.forEach { orderWithProduct ->
                    OrderTrackingCard(
                        orderWithProduct = orderWithProduct,
                        onTrackOrder = onTrackOrder,
                        onDelete = { viewModel.deleteOrder(orderWithProduct.order.id) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Ghats to Home Journey
        Text("Ghats to Home Journey", modifier = Modifier.padding(horizontal = 24.dp), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = Color.Black)
        Spacer(modifier = Modifier.height(16.dp))
        Card(
            modifier = Modifier.padding(horizontal = 24.dp).fillMaxWidth().height(300.dp),
            shape = RoundedCornerShape(24.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1542601906990-b4d3fb773b09?q=80&w=2026&auto=format&fit=crop",
                    contentDescription = "Map",
                    modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(24.dp)),
                    contentScale = ContentScale.Crop,
                    alpha = 0.7f
                )

                // Path Visual line drawing a dashed journey path
                androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize().padding(40.dp)) {
                    val path = androidx.compose.ui.graphics.Path().apply {
                        moveTo(0f, 0f)
                        quadraticBezierTo(size.width / 2, size.height / 2, size.width, size.height)
                    }
                    drawPath(
                        path = path,
                        color = Color.White.copy(alpha = 0.8f),
                        style = androidx.compose.ui.graphics.drawscope.Stroke(
                            width = 6f,
                            pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(15f, 15f), 0f)
                        )
                    )
                }

                // Gradient overlay for better text contrast
                Box(
                    modifier = Modifier.fillMaxSize().background(
                        androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = listOf(Color.Black.copy(alpha = 0.5f), Color.Transparent, Color.Black.copy(alpha = 0.7f))
                        )
                    )
                )

                Column(modifier = Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.SpaceBetween) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Color(0xFF062116), shape = RoundedCornerShape(8.dp)) {
                            Text("ORIGIN: Soliga Co-op, BR Hills", modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp), color = Color.White, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        Icon(Icons.Filled.Eco, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                    }
                    
                    // Live Status Badge
                    Surface(
                        color = Color.White,
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    ) {
                        Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = Color(0xFF1B5E20), modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("LIVE: Moving through Mandya", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1B5E20))
                        }
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.LocationOn, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.weight(1f))
                        Surface(color = Color(0xFF8D6E63), shape = RoundedCornerShape(8.dp)) {
                            Text("DESTINATION: Your Home, Bangalore", modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp), color = Color.White, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Impact Stats
        Column(modifier = Modifier.padding(horizontal = 24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ImpactCard(
                icon = Icons.Filled.Group,
                title = "Community Connection",
                desc = "Your order supports 12 individual tribal artisans directly, bypassing middlemen."
            )
            ImpactCard(
                icon = Icons.Filled.Payments,
                title = "Fair Price Equity",
                desc = "85% of your purchase value flows directly into the cooperative's welfare fund."
            )
            ImpactCard(
                icon = Icons.Filled.Architecture,
                title = "Cultural Heritage",
                desc = "Sustaining traditional weaving and foraging techniques that are centuries old."
            )
        }

        Spacer(modifier = Modifier.height(100.dp))
    }
}

@Composable
fun OrderTrackingCard(
    orderWithProduct: OrderWithProduct,
    onTrackOrder: (String) -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                AsyncImage(
                    model = orderWithProduct.product?.imageUrl,
                    contentDescription = orderWithProduct.product?.name ?: "Product Image",
                    modifier = Modifier.size(60.dp).clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(orderWithProduct.product?.nameKannada ?: "ಕಾಡು ಜೇನು", style = MaterialTheme.typography.labelSmall, color = Color.Black)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(orderWithProduct.product?.name ?: "Product Name", fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleMedium, color = Color.Black)
                        IconButton(
                            onClick = onDelete,
                            modifier = Modifier.size(24.dp)
                        ) {
                            Icon(Icons.Filled.Delete, contentDescription = "Delete Order", tint = Color.LightGray, modifier = Modifier.size(16.dp))
                        }
                    }
                    Text("Order ID: #BS-9821 • Pre-ordered on Oct 12", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Tracking Progress Bar
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                TrackingStep("HARVESTING", isCompleted = true, isCurrent = false)
                TrackingStep("PROCESSING", isCompleted = true, isCurrent = true)
                TrackingStep("DELIVERY", isCompleted = false, isCurrent = false)
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            Box(modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp)).background(Color(0xFFEEEEEE))) {
                Box(modifier = Modifier.fillMaxWidth(0.66f).fillMaxHeight().background(Color(0xFF8D6E63)))
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = { onTrackOrder("BS-9821") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5D4037))
            ) {
                Icon(Icons.Filled.LocationOn, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Track Live")
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            Text("Est. Delivery: Nov 05", modifier = Modifier.align(Alignment.End), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = Color(0xFF8D6E63))
        }
    }
}

@Composable
fun TrackingStep(label: String, isCompleted: Boolean, isCurrent: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            imageVector = if (isCompleted) Icons.Filled.CheckCircle else Icons.Outlined.Circle,
            contentDescription = null,
            tint = if (isCompleted) Color(0xFF8D6E63) else Color.LightGray,
            modifier = Modifier.size(16.dp)
        )
        Text(label, style = MaterialTheme.typography.labelSmall, fontSize = 8.sp, color = if (isCompleted) Color.Black else Color.LightGray, fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal)
    }
}

@Composable
fun ImpactCard(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, desc: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.7f)),
        border = BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.2f))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(40.dp).background(Color(0xFFE0E0E0), CircleShape), contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.bodyMedium, color = Color.Black)
                Text(desc, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            }
        }
    }
}
