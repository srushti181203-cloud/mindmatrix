package com.budakattu.sante.ui.supply

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.PostAdd
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.PlaylistAddCheck
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Park
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.budakattu.sante.data.local.entity.SupplyLogEntity
import com.budakattu.sante.ui.theme.AccentAmber
import com.budakattu.sante.ui.theme.PrimaryGreen
import com.budakattu.sante.ui.theme.SecondaryBrown
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupplyLogScreen(
    onNavigateToProfile: () -> Unit,
    viewModel: SupplyLogViewModel = hiltViewModel()
) {
    val logs by viewModel.supplyLogs.collectAsState()
    val products = listOf("Raw Honey", "Wild Turmeric", "Bamboo Crafts", "Forest Herbs")
    val families = listOf("Kariya's Family", "Soliga Clan", "Mada's Homestead", "Jenukuruba Family")

    val scope = rememberCoroutineScope()
    var selectedFamily by remember { mutableStateOf("") }
    var selectedProduct by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var familyExpanded by remember { mutableStateOf(false) }
    var productExpanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("BUDAKATTU-SANTE", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, color = Color.Black) },
                navigationIcon = { IconButton(onClick = onNavigateToProfile) { Icon(Icons.Filled.ArrowBack, contentDescription = "Back") } },
                actions = { IconButton(onClick = onNavigateToProfile) { Icon(Icons.Outlined.AccountCircle, contentDescription = "Profile") } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .background(
                    androidx.compose.ui.graphics.Brush.verticalGradient(
                        colors = listOf(Color(0xFFE8F5E9), Color.White)
                    )
                )
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text("Weekly Harvest Log", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, color = Color(0xFF062116))
                Text("Managing tribal cooperative yields for this lunar cycle.", style = MaterialTheme.typography.bodyMedium, color = Color.Black)
                
                Spacer(modifier = Modifier.height(24.dp))

                // Sync Status Pill
                Surface(
                    onClick = { /* Trigger manual sync */ },
                    color = Color.White,
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = Color(0xFF8D6E63), modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Offline Ready", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium, color = Color.Black)
                        Spacer(modifier = Modifier.width(16.dp))
                        Divider(modifier = Modifier.height(16.dp).width(1.dp), color = Color.LightGray)
                        Spacer(modifier = Modifier.width(16.dp))
                        Icon(Icons.Filled.Sync, contentDescription = null, tint = Color.Black, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Sync Now", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium, color = Color.Black)
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Log New Entry Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Log New Entry", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = Color.Black)
                            Icon(Icons.Filled.PostAdd, contentDescription = null, tint = Color.Black)
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))

                        // Source Family Dropdown
                        Text("Source Family", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = Color.Black)
                        Spacer(modifier = Modifier.height(8.dp))
                        ExposedDropdownMenuBox(
                            expanded = familyExpanded,
                            onExpandedChange = { familyExpanded = it }
                        ) {
                            OutlinedTextField(
                                value = selectedFamily,
                                onValueChange = {},
                                readOnly = true,
                                placeholder = { Text("Select Family...") },
                                modifier = Modifier.fillMaxWidth().menuAnchor(),
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = familyExpanded) },
                                shape = RoundedCornerShape(12.dp)
                            )
                            ExposedDropdownMenu(
                                expanded = familyExpanded,
                                onDismissRequest = { familyExpanded = false }
                            ) {
                                families.forEach { family ->
                                    DropdownMenuItem(
                                        text = { Text(family, color = Color.Black) },
                                        onClick = {
                                            selectedFamily = family
                                            familyExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Product Type", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = Color.Black)
                                Spacer(modifier = Modifier.height(8.dp))
                                ExposedDropdownMenuBox(
                                    expanded = productExpanded,
                                    onExpandedChange = { productExpanded = it }
                                ) {
                                    OutlinedTextField(
                                        value = selectedProduct,
                                        onValueChange = {},
                                        readOnly = true,
                                        placeholder = { Text("Select Product") },
                                        modifier = Modifier.fillMaxWidth().menuAnchor(),
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = productExpanded) },
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    ExposedDropdownMenu(
                                        expanded = productExpanded,
                                        onDismissRequest = { productExpanded = false }
                                    ) {
                                        products.forEach { product ->
                                            DropdownMenuItem(
                                                text = { Text(product, color = Color.Black) },
                                                onClick = {
                                                    selectedProduct = product
                                                    productExpanded = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }
                            Column(modifier = Modifier.weight(0.8f)) {
                                Text("Quantity (KG)", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = Color.Black)
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedTextField(
                                    value = quantity,
                                    onValueChange = { quantity = it },
                                    placeholder = { Text("0.0") },
                                    shape = RoundedCornerShape(12.dp),
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = {
                                viewModel.addSupplyLog(1, selectedFamily, selectedProduct, quantity.toIntOrNull() ?: 0)
                                selectedFamily = ""; selectedProduct = ""; quantity = ""
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            enabled = selectedFamily.isNotEmpty() && selectedProduct.isNotEmpty() && quantity.isNotEmpty(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF1B5E20),
                                contentColor = Color.White,
                                disabledContainerColor = Color.LightGray
                            ),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                        ) {
                            Icon(Icons.Filled.PlaylistAddCheck, contentDescription = null, tint = Color.White)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Add to Weekly Log", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color.White)
                        }

                        Spacer(modifier = Modifier.height(16.dp))
                        Surface(color = Color(0xFFFFF3E0), shape = RoundedCornerShape(12.dp)) {
                            Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.Top) {
                                Icon(Icons.Filled.Info, contentDescription = null, tint = Color(0xFFFFB74D), modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    "Quantities are verified against the cooperative's sustainable harvest limits for this month.",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.Gray,
                                    lineHeight = 16.sp
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Recent Submissions Header
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Recent Submissions", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold, color = Color.Black)
                    Icon(Icons.Filled.FilterList, contentDescription = "Filter", tint = Color.Black)
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Submission List
                logs.forEach { log ->
                    SubmissionCard(log)
                    Spacer(modifier = Modifier.height(12.dp))
                }

                Spacer(modifier = Modifier.height(100.dp))
            }
        }
    }
}

@Composable
fun SubmissionCard(log: SupplyLogEntity) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            // Icon
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE8F5E9)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.Park, contentDescription = null, tint = Color(0xFF1B5E20))
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(log.familyName, fontWeight = FontWeight.ExtraBold, style = MaterialTheme.typography.titleMedium, color = Color.Black)
                Text("Forest Harvest • ${log.quantitySupplied} KG", style = MaterialTheme.typography.bodySmall, color = Color.Black.copy(alpha = 0.7f))
            }

            Column(horizontalAlignment = Alignment.End) {
                Surface(
                    color = if (log.isPaid) Color(0xFF1B5E20) else Color(0xFFFFF3E0),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = if (log.isPaid) "✓ PAID" else "DIRECT PAYMENT\nPENDING",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (log.isPaid) Color.White else Color(0xFF8D6E63),
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text("Submitted Today", style = MaterialTheme.typography.labelSmall, color = Color.Gray, fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
            }
        }
    }
}
