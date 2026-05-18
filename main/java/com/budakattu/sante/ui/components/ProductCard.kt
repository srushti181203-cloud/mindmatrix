package com.budakattu.sante.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.budakattu.sante.data.local.entity.ProductEntity

@Composable
fun ProductCard(
    product: ProductEntity,
    onClick: (Int) -> Unit,
    onAddToCart: () -> Unit,
    onDelete: (Int) -> Unit = {}
) {
    Card(
        modifier = Modifier
            .width(200.dp)
            .clickable { onClick(product.id) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.3f))
    ) {
        Column {
            Box {
                AsyncImage(
                    model = product.imageUrl,
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxWidth().height(150.dp)
                )
                Surface(
                    color = Color.Black.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.padding(8.dp)
                ) {
                    Row(modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Info, contentDescription = null, tint = Color.White, modifier = Modifier.size(12.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Direct from Forest", color = Color.White, style = MaterialTheme.typography.labelSmall, fontSize = 8.sp)
                    }
                }
                
                if (product.id > 30) {
                    IconButton(
                        onClick = { onDelete(product.id) },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(4.dp)
                            .size(28.dp)
                    ) {
                        Surface(
                            color = Color.White,
                            shape = CircleShape,
                            shadowElevation = 4.dp
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete",
                                tint = Color.Red,
                                modifier = Modifier.padding(6.dp)
                            )
                        }
                    }
                }
            }
            Column(modifier = Modifier.padding(12.dp)) {
                Text(product.nameKannada, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleMedium, color = Color.Black)
                Text(product.name, style = MaterialTheme.typography.labelSmall, color = Color.Gray, maxLines = 1)
                Spacer(modifier = Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text("MINIMUM SUPPORT PRICE", style = MaterialTheme.typography.labelSmall, fontSize = 8.sp, color = Color.Gray)
                        Text("₹${product.pricePerUnit} / ${product.unit}", fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.bodyMedium, color = Color.Black)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color(0xFFFFB74D), CircleShape)
                            .clickable { onAddToCart() },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.ShoppingCart, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}
