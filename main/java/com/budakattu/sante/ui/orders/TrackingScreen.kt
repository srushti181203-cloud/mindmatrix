package com.budakattu.sante.ui.orders

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrackingScreen(
    orderId: String,
    onNavigateBack: () -> Unit
) {
    var deliveryProgress by remember { mutableFloatStateOf(0.4f) }
    var currentStatus by remember { mutableStateOf("Out for delivery") }
    var estimatedTime by remember { mutableStateOf("15 mins") }

    LaunchedEffect(Unit) {
        while (deliveryProgress < 1.0f) {
            delay(5000)
            deliveryProgress += 0.05f
            if (deliveryProgress >= 0.95f) {
                currentStatus = "Arrived at your location"
                estimatedTime = "Now"
            } else if (deliveryProgress >= 0.7f) {
                currentStatus = "Nearby"
                estimatedTime = "5 mins"
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Track Order #$orderId") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        val lifecycleOwner = LocalLifecycleOwner.current
        var mapView: org.osmdroid.views.MapView? by remember { mutableStateOf(null) }

        // Handle Map Lifecycle to prevent System UI hangs
        DisposableEffect(lifecycleOwner) {
            val observer = LifecycleEventObserver { _, event ->
                when (event) {
                    Lifecycle.Event.ON_RESUME -> mapView?.onResume()
                    Lifecycle.Event.ON_PAUSE -> mapView?.onPause()
                    Lifecycle.Event.ON_DESTROY -> mapView?.onDetach()
                    else -> {}
                }
            }
            lifecycleOwner.lifecycle.addObserver(observer)
            onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Real OpenStreetMap View
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                androidx.compose.ui.viewinterop.AndroidView(
                    factory = { context ->
                        val osmConfig = org.osmdroid.config.Configuration.getInstance()
                        osmConfig.setUserAgentValue(context.packageName)
                        // Prevents crashes on some devices by setting internal cache path
                        osmConfig.osmdroidTileCache = context.cacheDir 
                        
                        val map = org.osmdroid.views.MapView(context).apply {
                            setTileSource(org.osmdroid.tileprovider.tilesource.TileSourceFactory.MAPNIK)
                            setMultiTouchControls(true)
                            controller.setZoom(15.0)
                            // Default location (e.g., Bangalore)
                            val startPoint = org.osmdroid.util.GeoPoint(12.9716, 77.5946)
                            controller.setCenter(startPoint)
                            
                            // Add a marker for the delivery person
                            val marker = org.osmdroid.views.overlay.Marker(this)
                            marker.position = startPoint
                            marker.setAnchor(org.osmdroid.views.overlay.Marker.ANCHOR_CENTER, org.osmdroid.views.overlay.Marker.ANCHOR_BOTTOM)
                            marker.title = "Delivery Partner"
                            overlays.add(marker)
                        }
                        mapView = map
                        map
                    },
                    modifier = Modifier.fillMaxSize(),
                    update = { view ->
                        // Simulate marker movement
                        val overlays = view.overlays
                        if (overlays.isNotEmpty() && overlays[0] is org.osmdroid.views.overlay.Marker) {
                            val marker = overlays[0] as org.osmdroid.views.overlay.Marker
                            // Slightly offset the marker based on deliveryProgress
                            val newLat = 12.9716 + (deliveryProgress * 0.01)
                            val newLng = 77.5946 + (deliveryProgress * 0.01)
                            marker.position = org.osmdroid.util.GeoPoint(newLat, newLng)
                            view.invalidate()
                        }
                    }
                )
            }

            // Status Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = currentStatus,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Estimated delivery: $estimatedTime",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            Icons.Default.LocalShipping,
                            contentDescription = null,
                            modifier = Modifier.size(40.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    LinearProgressIndicator(
                        progress = deliveryProgress,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    HorizontalDivider()

                    if (deliveryProgress >= 0.95f) {
                        Spacer(modifier = Modifier.height(16.dp))
                        HorizontalDivider()
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFFFFF9C4), RoundedCornerShape(8.dp))
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Lock, contentDescription = null, tint = Color(0xFFFBC02D))
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text("Delivery OTP", style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                                Text("Share 8821 with the agent to receive order", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Delivery Partner", style = MaterialTheme.typography.labelSmall)
                            Text("Rajesh Kumar", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Medium)
                        }
                        Spacer(modifier = Modifier.weight(1f))
                        IconButton(onClick = { /* Call action */ }) {
                            Icon(Icons.Default.Call, contentDescription = "Call", tint = Color(0xFF4CAF50))
                        }
                    }
                }
            }
        }
    }
}
