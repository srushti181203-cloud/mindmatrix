package com.budakattu.sante.ui.detail

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.budakattu.sante.data.local.entity.ProductEntity
import com.budakattu.sante.ui.theme.AccentAmber
import com.budakattu.sante.ui.theme.BackgroundCream
import com.budakattu.sante.ui.theme.PrimaryGreen
import com.budakattu.sante.ui.theme.SecondaryBrown
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    onNavigateBack: () -> Unit,
    onNavigateToOrders: () -> Unit,
    onNavigateToCart: () -> Unit,
    onNavigateToProfile: () -> Unit,
    viewModel: ProductDetailViewModel = hiltViewModel()
) {
    val product by viewModel.product.collectAsState()
    val family by viewModel.family.collectAsState()
    val orderPlaced by viewModel.orderPlaced.collectAsState()

    val cartViewModel: com.budakattu.sante.ui.cart.CartViewModel = hiltViewModel()
    val cartItems by cartViewModel.cartItems.collectAsState()
    val cartCount = cartItems.sumOf { it.cartItem.quantity }

    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    var showOrderDialog by remember { mutableStateOf(false) }

    LaunchedEffect(orderPlaced) {
        if (orderPlaced) {
            viewModel.resetOrderPlaced()
            onNavigateToOrders()
        }
    }

    if (showOrderDialog && product != null) {
        Dialog(
            onDismissRequest = { showOrderDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .wrapContentHeight(),
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                tonalElevation = 8.dp
            ) {
                PreOrderForm(
                    product = product!!,
                    onDismiss = { showOrderDialog = false },
                    onPlaceOrder = { name, phone, address, pincode, quantity ->
                        viewModel.placeOrder(name, phone, address, pincode, quantity)
                        showOrderDialog = false
                    }
                )
            }
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("BUDAKATTU-SANTE", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.ExtraBold, letterSpacing = 1.sp, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { 
                        // Navigation to cart logic will be in BudakattuSanteApp
                        onNavigateToCart()
                    }) {
                        BadgedBox(
                            badge = { if (cartCount > 0) Badge { Text("$cartCount") } }
                        ) {
                            Icon(Icons.Filled.ShoppingCart, contentDescription = "Cart", tint = Color.White)
                        }
                    }
                    IconButton(onClick = onNavigateToProfile) {
                        Icon(Icons.Outlined.AccountCircle, contentDescription = "Profile", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 16.dp,
                color = Color.Black
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    var quantity by remember { mutableStateOf(1) }
                    
                    OutlinedButton(
                        onClick = { 
                            viewModel.addToCart(quantity) 
                            scope.launch {
                                snackbarHostState.showSnackbar("Added to cart")
                            }
                        },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, AccentAmber)
                    ) {
                        Text("Add to Cart", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                    
                    Button(
                        onClick = { showOrderDialog = true },
                        modifier = Modifier.weight(1f).height(50.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AccentAmber)
                    ) {
                        Text("Buy Now", color = Color.Black, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    ) { paddingValues ->
        product?.let { p ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
                    .background(Color.Black)
            ) {
                // Product Image
                Box(modifier = Modifier.fillMaxWidth().height(350.dp)) {
                    AsyncImage(
                        model = p.imageUrl,
                        contentDescription = p.name,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Column(modifier = Modifier.padding(24.dp)) {
                    Text(text = p.nameKannada, style = MaterialTheme.typography.titleMedium, color = Color.LightGray)
                    Text(text = p.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        repeat(5) { 
                            Icon(Icons.Filled.Star, contentDescription = null, tint = Color(0xFFFFD600), modifier = Modifier.size(16.dp))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("4.8 (124 ratings)", style = MaterialTheme.typography.labelSmall, color = Color.LightGray)
                    }
                    Text(text = "By the ${family?.familyName ?: "Tribal"} Cooperative", style = MaterialTheme.typography.bodyMedium, color = Color.LightGray)

                    Spacer(modifier = Modifier.height(24.dp))

                    // Price
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text("₹${p.pricePerUnit}", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.ExtraBold, color = Color.White)
                        Text(" / ${p.unit}", style = MaterialTheme.typography.titleMedium, color = Color.LightGray, modifier = Modifier.padding(bottom = 6.dp))
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("FREE delivery by Tuesday, 12 May", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = Color.White)
                    Text("Only ${p.stockAvailable} left in stock - order soon.", color = Color.Red, style = MaterialTheme.typography.labelSmall)

                    Spacer(modifier = Modifier.height(32.dp))

                    // Harvest Story
                    Text("Harvest Story", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        "Hand-collected from the high canopies of the BR Hills, our honey is harvested using traditional methods that respect the bees' lifecycle.",
                        style = MaterialTheme.typography.bodyMedium,
                        lineHeight = 22.sp,
                        color = Color.LightGray
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    // Customer Reviews
                    Text("Customer Reviews", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    repeat(3) { index ->
                        Column(modifier = Modifier.padding(bottom = 16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Outlined.AccountCircle, contentDescription = null, tint = Color.Gray)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Verified Buyer ${index + 1}", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelMedium, color = Color.White)
                            }
                            Row {
                                repeat(5) { Icon(Icons.Filled.Star, contentDescription = null, tint = Color(0xFFFFD600), modifier = Modifier.size(12.dp)) }
                            }
                            Text("The purity of this honey is unmatched. You can taste the forest in every spoonful!", style = MaterialTheme.typography.bodySmall, color = Color.LightGray)
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(100.dp))
                }
            }
        }
    }
}

@Composable
fun PreOrderForm(
    product: ProductEntity,
    onDismiss: () -> Unit,
    onPlaceOrder: (String, String, String, String, Int) -> Unit
) {
    var quantity by rememberSaveable { mutableStateOf(1) }
    var name by rememberSaveable { mutableStateOf("") }
    var phone by rememberSaveable { mutableStateOf("") }
    var address by rememberSaveable { mutableStateOf("") }
    var pincode by rememberSaveable { mutableStateOf("") }

    // STRICT VALIDATION
    val isNameValid = name.isNotBlank() && name.all { it.isLetter() || it.isWhitespace() }
    val isPhoneValid = phone.length == 10 && phone.all { it.isDigit() }
    val isPincodeValid = pincode.length == 6 && pincode.all { it.isDigit() }

    Column(
        modifier = Modifier
            .padding(24.dp)
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Order Details", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold, color = Color.Black)
            IconButton(onClick = onDismiss) {
                Icon(Icons.Filled.Close, contentDescription = "Close", tint = Color.Black)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        // Name
        OutlinedTextField(
            value = name,
            onValueChange = { if (it.all { char -> char.isLetter() || char.isWhitespace() }) name = it },
            label = { Text("Full Name") },
            modifier = Modifier.fillMaxWidth(),
            isError = !isNameValid && name.isNotEmpty(),
            supportingText = { if (!isNameValid && name.isNotEmpty()) Text("Only alphabets allowed") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Phone
        OutlinedTextField(
            value = phone,
            onValueChange = { if (it.length <= 10 && it.all { char -> char.isDigit() }) phone = it },
            label = { Text("Phone Number") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            isError = phone.isNotEmpty() && phone.length != 10,
            supportingText = { if (phone.isNotEmpty() && phone.length != 10) Text("Must be exactly 10 digits") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Address
        OutlinedTextField(
            value = address,
            onValueChange = { address = it },
            label = { Text("Delivery Address") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )
        Spacer(modifier = Modifier.height(12.dp))

        // Pincode
        OutlinedTextField(
            value = pincode,
            onValueChange = { if (it.length <= 6 && it.all { char -> char.isDigit() }) pincode = it },
            label = { Text("Pincode") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = pincode.isNotEmpty() && pincode.length != 6,
            supportingText = { if (pincode.isNotEmpty() && pincode.length != 6) Text("Must be exactly 6 digits") },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Quantity Selector
        Text("Quantity", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = Color.Black)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            IconButton(
                onClick = { if (quantity > 1) quantity-- },
                modifier = Modifier.size(32.dp).background(Color(0xFFEEEEEE), CircleShape)
            ) {
                Icon(Icons.Filled.Remove, contentDescription = "Decrease", modifier = Modifier.size(16.dp))
            }

            Text(
                text = "$quantity ${product.unit}",
                modifier = Modifier.padding(horizontal = 16.dp),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            IconButton(
                onClick = { if (quantity < product.stockAvailable) quantity++ },
                modifier = Modifier.size(32.dp).background(Color(0xFFEEEEEE), CircleShape)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Increase", modifier = Modifier.size(16.dp))
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { onPlaceOrder(name, phone, address, pincode, quantity) },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            enabled = isNameValid && isPhoneValid && isPincodeValid && address.isNotBlank(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = PrimaryGreen)
        ) {
            Text("Confirm Pre-order", fontWeight = FontWeight.Bold, color = Color.White)
        }
    }
}
