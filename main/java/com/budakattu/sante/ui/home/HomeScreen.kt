package com.budakattu.sante.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.window.Dialog
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.geometry.Offset
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.lazy.LazyRow
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.budakattu.sante.data.local.entity.CartItemEntity
import com.budakattu.sante.data.local.entity.ProductEntity
import com.budakattu.sante.ui.theme.AccentAmber
import com.budakattu.sante.ui.theme.PrimaryGreen
import com.budakattu.sante.ui.theme.SecondaryBrown
import com.budakattu.sante.ui.components.ProductCard
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onProductClick: (Int) -> Unit = {},
    onCartClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onOrdersClick: () -> Unit = {},
    onInfoClick: () -> Unit = {},
    onCategoryClick: (String) -> Unit = {},
    onViewAllProducts: (List<ProductEntity>) -> Unit = {},
    viewModel: HomeViewModel = hiltViewModel()
) {
    val displayedProducts by viewModel.products.collectAsState()
    val allProducts by viewModel.allProducts.collectAsState()
    val selectedCategory by viewModel.selectedCategory.collectAsState()
    val categories = listOf("All", "Raw Honey", "Bamboo Crafts", "Forest Herbs", "Essential Oils", "Spices & Grains")
    
    val searchQuery by viewModel.searchQuery.collectAsState()
    var isSearchActive by remember { mutableStateOf(false) }
    
    val syncViewModel: com.budakattu.sante.ui.sync.SyncViewModel = hiltViewModel()
    val isSyncing by syncViewModel.isSyncing.collectAsState()
    val unsyncedCount by syncViewModel.unsyncedCount.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()

    val cartViewModel: com.budakattu.sante.ui.cart.CartViewModel = hiltViewModel()
    val cartItems by cartViewModel.cartItems.collectAsState()
    val cartCount = cartItems.sumOf { it.cartItem.quantity }

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    var showAddProductDialog by remember { mutableStateOf(false) }

    if (showAddProductDialog) {
        AddProductDialog(
            onDismiss = { showAddProductDialog = false },
            onAdd = { name, price, category, imageUrl ->
                viewModel.addNewProduct(name, price, category, imageUrl)
                showAddProductDialog = false
            }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                modifier = Modifier.width(300.dp),
                drawerContainerColor = Color.White
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFF062116))
                        .padding(24.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.AccountCircle, contentDescription = null, tint = Color.White, modifier = Modifier.size(48.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Hello,", color = Color.White, style = MaterialTheme.typography.labelMedium)
                            Text("Aditi Sharma", color = Color.White, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                NavigationDrawerItem(
                    label = { Text("Home", fontWeight = FontWeight.Bold) },
                    selected = true,
                    onClick = { scope.launch { drawerState.close() } },
                    icon = { Icon(Icons.Default.Eco, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                
                NavigationDrawerItem(
                    label = { Text("Shop by Category") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() } },
                    icon = { Icon(Icons.Default.Menu, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                
                NavigationDrawerItem(
                    label = { Text("Your Orders") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close(); onOrdersClick() } },
                    icon = { Icon(Icons.Default.ShoppingCart, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp))
                
                Text("Help & Settings", modifier = Modifier.padding(horizontal = 28.dp, vertical = 8.dp), style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                
                NavigationDrawerItem(
                    label = { Text("Your Account") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close(); onProfileClick() } },
                    icon = { Icon(Icons.Outlined.AccountCircle, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                
                NavigationDrawerItem(
                    label = { Text("Customer Service") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close(); onInfoClick() } },
                    icon = { Icon(Icons.Default.Info, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
                
                NavigationDrawerItem(
                    label = { Text("Sign Out") },
                    selected = false,
                    onClick = { scope.launch { drawerState.close() } },
                    icon = { Icon(Icons.Default.SearchOff, contentDescription = null) },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                CenterAlignedTopAppBar(
                    title = { 
                        if (isSearchActive) {
                            TextField(
                                value = searchQuery,
                                onValueChange = { viewModel.updateSearchQuery(it) },
                                placeholder = { Text("Search forest products...") },
                                modifier = Modifier.fillMaxWidth(),
                                singleLine = true,
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedTextColor = Color.Black,
                                    unfocusedTextColor = Color.Black
                                )
                            )
                        } else {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("BUDAKATTU", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = Color.Gray)
                                Text("SANTE", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp, color = Color.Black)
                            }
                        }
                    },
                    navigationIcon = {
                        IconButton(onClick = { 
                            if (isSearchActive) isSearchActive = false
                            else scope.launch { drawerState.open() }
                        }) {
                            Icon(
                                imageVector = if (isSearchActive) Icons.Filled.Close else Icons.Filled.Menu,
                                contentDescription = "Menu"
                            )
                        }
                    },
                    actions = {
                        if (!isSearchActive) {
                            IconButton(onClick = { isSearchActive = true }) {
                                Icon(Icons.Filled.Search, contentDescription = "Search")
                            }
                        }
                        IconButton(onClick = { onCartClick() }) {
                            BadgedBox(
                                badge = {
                                    if (cartCount > 0) {
                                        Badge { Text("$cartCount") }
                                    }
                                }
                            ) {
                                Icon(Icons.Filled.ShoppingCart, contentDescription = "Cart")
                            }
                        }
                        
                        Box(modifier = Modifier.padding(end = 8.dp)) {
                            IconButton(onClick = { syncViewModel.performSync() }) {
                                Icon(
                                    imageVector = Icons.Filled.Sync,
                                    contentDescription = "Sync",
                                    tint = if (isSyncing) Color(0xFFFFB74D) else if (unsyncedCount > 0) Color.Red else Color(0xFF1B5E20)
                                )
                            }
                            if (unsyncedCount > 0 && !isSyncing) {
                                Surface(
                                    color = Color.Red,
                                    shape = CircleShape,
                                    modifier = Modifier.size(8.dp).align(Alignment.TopEnd)
                                ) {}
                            }
                        }
                    },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = Color.White,
                        titleContentColor = Color.Black,
                        navigationIconContentColor = Color.Black,
                        actionIconContentColor = Color.Black
                    )
                )
            },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddProductDialog = true },
                containerColor = Color(0xFF062116),
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Add")
            }
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .background(Color(0xFFFBFBFB))
            ) {
                // Pull to refresh simulation
                if (isRefreshing) {
                    LinearProgressIndicator(
                        modifier = Modifier.fillMaxWidth().height(2.dp),
                        color = Color(0xFFFFB74D),
                        trackColor = Color.Transparent
                    )
                }

                // Feature Card
                Card(
                    modifier = Modifier
                        .padding(16.dp)
                        .fillMaxWidth()
                        .height(280.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF1B5E20))
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        // Abstract pattern background (simulated)
                        androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                            drawCircle(color = Color.White.copy(alpha = 0.05f), radius = 400f, center = Offset(size.width, 0f))
                        }
                        
                        Column(modifier = Modifier.padding(24.dp)) {
                            Surface(color = Color(0xFFFFB74D), shape = RoundedCornerShape(12.dp)) {
                                Text("New Arrivals", modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = Color.White)
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = "Authentic\nforest\ntreasures,\ndelivered to\nyour doorstep.",
                                style = MaterialTheme.typography.headlineLarge,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                lineHeight = 36.sp
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                "Support indigenous communities while enjoying the purest wild harvests from the heart of the forest.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.8f),
                                modifier = Modifier.fillMaxWidth(0.7f)
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            Button(
                                onClick = { /* Explore */ },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFB74D)),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth(0.8f)
                            ) {
                                Text("Explore Collection", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Search Results / Seasonal Harvest Header
                if (displayedProducts.isEmpty() && !isRefreshing) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(top = 64.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Filled.SearchOff, contentDescription = null, modifier = Modifier.size(80.dp), tint = Color.LightGray)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("No forest treasures found", fontWeight = FontWeight.Bold, color = Color.Gray)
                        Text("Try a different search or category", style = MaterialTheme.typography.labelSmall, color = Color.LightGray)
                    }
                } else {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(if (isSearchActive) "Search Results" else "Seasonal Harvest", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = Color.Black)
                        if (!isSearchActive) {
                            Spacer(modifier = Modifier.weight(1f))
                            TextButton(onClick = { onViewAllProducts(allProducts) }) {
                                Text("View All →", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = Color(0xFF8D6E63))
                            }
                        }
                    }

                    // Seasonal Harvest Horizontal List
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) { // Display only a subset on the home screen
                        items(items = displayedProducts) { product ->
                            ProductCard(
                                product = product,
                                onClick = onProductClick,
                                onAddToCart = {
                                    cartViewModel.addToCart(CartItemEntity(product.id, 1))
                                    scope.launch {
                                        snackbarHostState.showSnackbar("Added ${product.name} to cart")
                                    }
                                },
                                onDelete = { id ->
                                    viewModel.deleteProduct(id)
                                    scope.launch {
                                        snackbarHostState.showSnackbar("Product removed")
                                    }
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Artisan Spotlight Card
                Box(
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth()
                        .height(450.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .background(Color(0xFF062116))
                ) {
                    // Background Gradient/Image
                    AsyncImage(
                        model = "https://images.unsplash.com/photo-1542601906990-b4d3fb773b09?q=80&w=2026&auto=format&fit=crop",
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(24.dp)),
                        contentScale = ContentScale.Crop,
                        alpha = 0.3f
                    )
                    
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Family Portrait Frame
                        Box(
                            modifier = Modifier
                                .size(200.dp)
                                .clip(CircleShape)
                                .border(2.dp, Color(0xFFFFB74D), CircleShape)
                                .padding(4.dp)
                        ) {
                            AsyncImage(
                                model = "https://images.unsplash.com/photo-1489440543286-a69330151c0b?q=80&w=2070&auto=format&fit=crop",
                                contentDescription = "Munda Family",
                                modifier = Modifier.fillMaxSize().clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        Text("ARTISAN SPOTLIGHT", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = Color(0xFFFFB74D))
                        Text("The Munda\nFamily's Legacy", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, color = Color(0xFFFFB74D), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "\"The forest is not just where we live; it is our provider and our protector. Every bottle of honey carries the wisdom of seven generations of bee-keepers in our family.\"",
                            style = MaterialTheme.typography.bodySmall,
                            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                            color = Color.White.copy(alpha = 0.7f),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                        
                        Spacer(modifier = Modifier.weight(1f))
                        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            OutlinedButton(
                                onClick = { /* Read Story */ },
                                shape = RoundedCornerShape(24.dp),
                                border = BorderStroke(1.dp, Color(0xFFFFB74D).copy(alpha = 0.5f))
                            ) {
                                Text("Read\nTheir\nStory", color = Color.White, style = MaterialTheme.typography.labelSmall)
                            }
                            Spacer(modifier = Modifier.weight(1f))
                            Column(horizontalAlignment = Alignment.End) {
                                Text("Karan & Sita Munda", fontWeight = FontWeight.Bold, color = Color.White)
                                Text("Wild Honey Harvesters", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.6f))
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Shop by Category
                Text("Shop by Category", modifier = Modifier.padding(horizontal = 16.dp), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = Color.Black)
                Spacer(modifier = Modifier.height(16.dp))
                
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    // Category grid
                    val rows = categories.drop(1).chunked(2)
                    rows.forEach { row ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            row.forEach { cat ->
                                CategoryChip(
                                    name = cat,
                                    modifier = Modifier.weight(1f),
                                    onClick = {
                                        onCategoryClick(cat)
                                    }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }

                Spacer(modifier = Modifier.height(100.dp))
            }
        }
    }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductDialog(
    onDismiss: () -> Unit,
    onAdd: (String, Double, String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Honey") }
    var imageUrl by remember { mutableStateOf("") }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(0.9f).wrapContentHeight(),
            shape = RoundedCornerShape(24.dp),
            color = Color.White
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Add New Harvest", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = Color.Black)
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Product Name (English)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black
                    )
                )
                
                if (name.isNotEmpty()) {
                    Text(
                        "Auto-translated: ಕಾಡು ಜೇನುತುಪ್ಪ", // Simplified UI hint
                        style = MaterialTheme.typography.labelSmall,
                        color = PrimaryGreen,
                        modifier = Modifier.align(Alignment.Start).padding(top = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = price,
                    onValueChange = { if (it.all { c -> c.isDigit() || c == '.' }) price = it },
                    label = { Text("Price per kg (₹)") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.Black,
                        unfocusedTextColor = Color.Black
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text("Category", style = MaterialTheme.typography.labelMedium, modifier = Modifier.align(Alignment.Start), color = Color.Black)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Honey", "Herbs", "Crafts").forEach { cat ->
                        FilterChip(
                            selected = category == cat,
                            onClick = { category = cat },
                            label = { Text(cat) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                
                // Image Picker
                val launcher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.GetContent()
                ) { uri ->
                    uri?.let { imageUrl = it.toString() }
                }

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .clickable { launcher.launch("image/*") },
                    color = Color(0xFFF5F5F5),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color.LightGray)
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (imageUrl.isEmpty()) {
                            Icon(Icons.Filled.Add, contentDescription = null, tint = Color.Gray)
                            Text("Tap to Select from Gallery", color = Color.Gray)
                        } else {
                            AsyncImage(
                                model = imageUrl,
                                contentDescription = null,
                                modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(12.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Surface(
                                color = Color.Black.copy(alpha = 0.6f),
                                modifier = Modifier.align(Alignment.CenterHorizontally).padding(4.dp),
                                shape = RoundedCornerShape(4.dp)
                            ) {
                                Text("Change Photo", color = Color.White, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 4.dp))
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { 
                        val priceVal = price.toDoubleOrNull() ?: 0.0
                        val finalImg = if (imageUrl.isEmpty()) "https://upload.wikimedia.org/wikipedia/commons/e/e6/Honey_jar.jpg" else imageUrl
                        onAdd(name, priceVal, category, finalImg) 
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF062116)),
                    enabled = name.isNotBlank() && price.isNotBlank()
                ) {
                    Text("Add Product", color = Color.White)
                }
            }
        }
    }
}


@Composable
fun CategoryChip(name: String, modifier: Modifier = Modifier, onClick: (String) -> Unit) {
    Surface(
        modifier = modifier
            .height(48.dp)
            .clickable { onClick(name) }, // Make the chip clickable
        color = Color(0xFFE8F5E9),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.Eco, contentDescription = null, tint = Color(0xFF1B5E20), modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                name,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1B5E20),
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}
