package com.budakattu.sante.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.budakattu.sante.data.local.dao.*
import com.budakattu.sante.data.local.entity.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        ProductEntity::class,
        SupplyLogEntity::class,
        OrderEntity::class,
        FamilyEntity::class,
        CartItemEntity::class
    ],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun supplyLogDao(): SupplyLogDao
    abstract fun orderDao(): OrderDao
    abstract fun familyDao(): FamilyDao
    abstract fun cartDao(): CartDao

    companion object {
        fun populateDatabase(database: AppDatabase) {
            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val productDao = database.productDao()
                    if (productDao.getCount() > 0) return@launch

                    val familyDao = database.familyDao()
                    val supplyLogDao = database.supplyLogDao()
                    val orderDao = database.orderDao()

                    // 1. Insert Families
                    val families = listOf(
                        FamilyEntity(id = 1, familyName = "Ramu Gowda", village = "Kodagu", totalEarnings = 15000.0, productsSupplied = 150),
                        FamilyEntity(id = 2, familyName = "Savitha", village = "Chikmagalur", totalEarnings = 8500.0, productsSupplied = 40),
                        FamilyEntity(id = 3, familyName = "Devaiah", village = "Hassan", totalEarnings = 12000.0, productsSupplied = 80),
                        FamilyEntity(id = 4, familyName = "Mallesh", village = "Mysuru", totalEarnings = 5000.0, productsSupplied = 25),
                        FamilyEntity(id = 5, familyName = "Lakshmi", village = "Uttara Kannada", totalEarnings = 9200.0, productsSupplied = 60),
                        FamilyEntity(id = 6, familyName = "Bheema", village = "Biligirirangana Hills", totalEarnings = 7500.0, productsSupplied = 45),
                        FamilyEntity(id = 7, familyName = "Kaveri", village = "Madikeri", totalEarnings = 3200.0, productsSupplied = 12)
                    )
                    familyDao.insertFamilies(families)

                    // 2. Insert Products
                    val products = listOf(
                        ProductEntity(id = 1, name = "Wild Rock Honey", nameKannada = "ಕಾಡು ಜೇನುತುಪ್ಪ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Raw Honey", pricePerUnit = 450.0, unit = "kg", stockAvailable = 25, season = "Summer", familyId = 1, imageUrl = "https://himalayanrockhoney.com/wp-content/uploads/2024/12/himalayan-rock-2-450x450.jpg"),
                        ProductEntity(id = 2, name = "Honey Soaked Amla", nameKannada = "ಜೇನು ನೆಲ್ಲಿಕಾಯಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Forest Herbs", pricePerUnit = 280.0, unit = "500g", stockAvailable = 60, season = "Winter", familyId = 2, imageUrl = "https://honeyandspice.in/cdn/shop/files/2._Honey_Soaked_Amla_102_11zon.jpg?v=1735298538&width=480.jpg"),
                        ProductEntity(id = 3, name = "Bamboo Fruit Basket", nameKannada = "ಬಿದಿರಿನ ಬುಟ್ಟಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Bamboo Crafts", pricePerUnit = 320.0, unit = "piece", stockAvailable = 12, season = "All Year", familyId = 3, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRnymU4C2mLkyDq0pRaSxEA9pkLdCD8Uwr_xw&s.jpg"),
                        ProductEntity(id = 4, name = "Pure Wild Turmeric", nameKannada = "ಕಾಡು ಅರಿಶಿನ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 180.0, unit = "250g", stockAvailable = 40, season = "Winter", familyId = 1, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTnFN606bsRoMoKNSZYIm9g-FrzUEKLI6A3fg&s.jpg"),
                        ProductEntity(id = 5, name = "BR Hills Tribal Coffee", nameKannada = "ಬುಡಕಟ್ಟು ಕಾಫಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Beverages", pricePerUnit = 550.0, unit = "kg", stockAvailable = 15, season = "Winter", familyId = 6, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTc5t-_uEjytrF6j01F5n1DMU5b7Mah9mrrFw&s.jpg"),
                        ProductEntity(id = 6, name = "Natural Soapnuts", nameKannada = "ಅಂಟುವಾಳ ಕಾಯಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Forest Herbs", pricePerUnit = 120.0, unit = "kg", stockAvailable = 100, season = "Summer", familyId = 5, imageUrl = "https://www.anveya.com/cdn/shop/articles/Soap-Nuts-1.jpg?v=1613560627.jpg"),
                        ProductEntity(id = 7, name = "Black Forest Pepper", nameKannada = "ಕರಿಮೆಣಸು", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 750.0, unit = "kg", stockAvailable = 20, season = "Winter", familyId = 1, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRHYm3XISLBuG2jk9fxG5CS7c0FHPJbW_x1pg&s.jpg"),
                        ProductEntity(id = 8, name = "Wild Shikakai Powder", nameKannada = "ಸೀಗೆಕಾಯಿ ಪುಡಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Forest Herbs", pricePerUnit = 160.0, unit = "500g", stockAvailable = 45, season = "All Year", familyId = 5, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTcIboOJL2wwb6Xep1PZEiorqGa4GbJ4Ks4Nw&s.jpg"),
                        ProductEntity(id = 9, name = "Lichen (Stone Flower)", nameKannada = "ಕಲ್ಲು ಹೂವು", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 90.0, unit = "100g", stockAvailable = 35, season = "Rainy", familyId = 6, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQjKysu6Gg7hpbK_IOR70-b4UpbSMg9HnTdxg&s.JPG"),
                        ProductEntity(id = 10, name = "Haritaki (Alale)", nameKannada = "ಅಳಲೆಕಾಯಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Forest Herbs", pricePerUnit = 210.0, unit = "kg", stockAvailable = 25, season = "Winter", familyId = 4, imageUrl = "https://www.shudhonline.com/cdn/shop/products/15A.3Haradseed_1999x.jpg?v=1629310903.JPG"),
                        ProductEntity(id = 11, name = "Wild Dry Ginger", nameKannada = "ಒಣ ಶುಂಠಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 140.0, unit = "250g", stockAvailable = 55, season = "Winter", familyId = 2, imageUrl = "https://static.toiimg.com/thumb/imgsize-23456,msid-106903747,width-600,resizemode-4/106903747.jpg"),
                        ProductEntity(id = 12, name = "Sun-Dried Kokum", nameKannada = "ಪುನರ್ಪುಳಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Forest Herbs", pricePerUnit = 190.0, unit = "500g", stockAvailable = 30, season = "Summer", familyId = 5, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSl0wS7dFjpS3Gj3PKsSIkEW7THATTnYFmsyQ&s.jpg"),
                        ProductEntity(id = 13, name = "Roasted Wild Cashews", nameKannada = "ಕಾಡು ಗೇರುಬೀಜ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 480.0, unit = "500g", stockAvailable = 18, season = "Summer", familyId = 3, imageUrl = "https://estaasweets.com/cdn/shop/files/RoastedCashewNut-EstaaSweets-Bangalore.webp?v=1756090795.jpg"),
                        ProductEntity(id = 14, name = "Forest Tamarind", nameKannada = "ಹುಣಸೆಹಣ್ಣು", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 85.0, unit = "kg", stockAvailable = 150, season = "Winter", familyId = 4, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ9GktN7LYUUkM1UvnnYPgc9Y5FwuSMYcTBqA&s.jpg"),
                        ProductEntity(id = 15, name = "Pure Neem Oil", nameKannada = "ಬೇವು ಎಣ್ಣೆ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Forest Herbs", pricePerUnit = 220.0, unit = "200ml", stockAvailable = 25, season = "All Year", familyId = 2, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSjucEVpcGvfRPcYPomUjYfZwOpqN7bOoCdWA&s.jpg"),
                        ProductEntity(id = 16, name = "Tribal Rajamudi Rice", nameKannada = "ರಾಜಮುಡಿ ಅಕ್ಕಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 95.0, unit = "kg", stockAvailable = 200, season = "Winter", familyId = 1, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQqcaR4wWw5auSZ_7SDqvtMTpew3_tYnzzTSQ&s.jpg"),
                        ProductEntity(id = 17, name = "Cold Pressed Castor Oil", nameKannada = "ಹರಳೆಣ್ಣೆ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Forest Herbs", pricePerUnit = 180.0, unit = "250ml", stockAvailable = 35, season = "All Year", familyId = 5, imageUrl = "https://www.ambujasolvex.com/ast/uploads/2024/04/Regular-Castor-Oil-vs.-Cold-Pressed-Castor-Oil-781x781.jpg"),
                        ProductEntity(id = 18, name = "Vetiver (Cooling Root)", nameKannada = "ರಾಮಚಪ್ಪ ಹುಲ್ಲು", description = "Pure forest treasure sourced directly from tribal communities.", category = "Forest Herbs", pricePerUnit = 110.0, unit = "bundle", stockAvailable = 50, season = "Summer", familyId = 3, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcScsjVAT9296RbQspvxDiQ5h0DOloHhlJyccQ&s.jpg"),
                        ProductEntity(id = 19, name = "Wild Mango Pickle", nameKannada = "ಕಾಡು ಮಾವಿನ ಉಪ್ಪಿನಕಾಯಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 240.0, unit = "500g", stockAvailable = 40, season = "Summer", familyId = 4, imageUrl = "https://bhatnbhat.in/cdn/shop/files/BhatnBhat_7_-min_2.jpg?v=1722001753&width=1445.jpg"),
                        ProductEntity(id = 20, name = "Herbal Bath Soap", nameKannada = "ಗಿಡಮೂಲಿಕೆ ಸೋಪು", description = "Pure forest treasure sourced directly from tribal communities.", category = "Forest Herbs", pricePerUnit = 85.0, unit = "piece", stockAvailable = 60, season = "All Year", familyId = 5, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSoZiovKCoTSKpcUEjxIrdVpfeOlxdGfnZe7g&s.jpg"),
                        ProductEntity(id = 21, name = "Wild Cardamom", nameKannada = "ಏಲಕ್ಕಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 320.0, unit = "100g", stockAvailable = 25, season = "Winter", familyId = 1, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTfsoMh5xYTSLC1eUj7nITBk7nBQsPeD0budg&s.jpg"),
                        ProductEntity(id = 22, name = "Forest Cloves", nameKannada = "ಲವಂಗ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 280.0, unit = "100g", stockAvailable = 30, season = "Winter", familyId = 2, imageUrl = "https://cdn.shopify.com/s/files/1/0555/9861/files/f4e296f16ea25f79853a65771ab7aa9b.png?v=1774347089.jpg"),
                        ProductEntity(id = 23, name = "Wild Cinnamon Bark", nameKannada = "ದಾಲ್ಚಿನ್ನಿ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 150.0, unit = "200g", stockAvailable = 45, season = "All Year", familyId = 3, imageUrl = "https://cdn.shopify.com/s/files/1/0599/4145/3910/files/Cinnamon2.jpg?v=1769215485.jpg"),
                        ProductEntity(id = 24, name = "Dried Forest Mushroom", nameKannada = "ಕಾಡು ಅಣಬೆ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Forest Herbs", pricePerUnit = 450.0, unit = "250g", stockAvailable = 12, season = "Rainy", familyId = 6, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRQBrefjnhEqORcoThECG_BoKIq1zfHp2zapg&s.jpg"),
                        ProductEntity(id = 25, name = "Mahua Seed Oil", nameKannada = "ಇಪ್ಪೆ ಎಣ್ಣೆ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Forest Herbs", pricePerUnit = 310.0, unit = "500ml", stockAvailable = 20, season = "Summer", familyId = 5, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTxqhLh-5ZLeJHjmxvfRrbhOkyXw_ILSBnvDQ&s.jpg"),
                        ProductEntity(id = 26, name = "Pickled Bamboo Shoots", nameKannada = "ಬಿದಿರಿನ ಕಂಠೆ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 180.0, unit = "500g", stockAvailable = 35, season = "Rainy", familyId = 4, imageUrl = "https://img-global.cpcdn.com/recipes/6356996321181696/1200x630cq80/photo.jpg"),
                        ProductEntity(id = 27, name = "Tribal Handwoven Shawl", nameKannada = "ಬುಡಕಟ್ಟು ಶಾಲು", description = "Pure forest treasure sourced directly from tribal communities.", category = "Bamboo Crafts", pricePerUnit = 1250.0, unit = "piece", stockAvailable = 8, season = "All Year", familyId = 7, imageUrl = "https://www.mystore.in/s/62ea2c599d1398fa16dbae0a/g/6936cd819242631fe803c1e8/20.png"),
                        ProductEntity(id = 28, name = "Natural Grass Mat", nameKannada = "ದರ್ಭೆ ಹಾಸಿಗೆ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Bamboo Crafts", pricePerUnit = 650.0, unit = "piece", stockAvailable = 15, season = "All Year", familyId = 3, imageUrl = "https://4.imimg.com/data4/TR/OJ/MY-23309673/natural-grass-carpet-500x500.jpg"),
                        ProductEntity(id = 29, name = "Wild Berry Preserve", nameKannada = "ಕಾಡು ಹಣ್ಣಿನ ಜ್ಯಾಮ್", description = "Pure forest treasure sourced directly from tribal communities.", category = "Spices & Grains", pricePerUnit = 220.0, unit = "250g", stockAvailable = 25, season = "Summer", familyId = 2, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcThD0CjRV7p9X_e_9gbmoJ3a2upQddDgkP4Ig&s.jpg"),
                        ProductEntity(id = 30, name = "Traditional Tribal Art", nameKannada = "ಬುಡಕಟ್ಟು ಚಿತ್ರಕಲೆ", description = "Pure forest treasure sourced directly from tribal communities.", category = "Bamboo Crafts", pricePerUnit = 1800.0, unit = "piece", stockAvailable = 5, season = "All Year", familyId = 7, imageUrl = "https://cdn11.bigcommerce.com/s-x49po/images/stencil/1500x1500/products/86868/252201/1658165357848_Tribal_Art-Kilbil_6__36625.1687004462.jpg?c=2&imbypass=on.jpg")
                    )
                    productDao.insertProducts(products)

                    // 3. Insert Supply Logs
                    val supplyLogs = listOf(
                        SupplyLogEntity(id = 1, productId = 1, familyName = "Ramu Gowda", village = "Kodagu", quantitySupplied = 20, harvestDate = System.currentTimeMillis() - 86400000 * 2, isPaid = true, syncedToServer = true),
                        SupplyLogEntity(id = 2, productId = 2, familyName = "Savitha", village = "Chikmagalur", quantitySupplied = 50, harvestDate = System.currentTimeMillis() - 86400000 * 5, isPaid = false, syncedToServer = false)
                    )
                    supplyLogDao.insertSupplyLogs(supplyLogs)

                    // 4. Insert Sample Orders
                    val orders = listOf(
                        OrderEntity(id = 1, productId = 1, buyerName = "Anil Kumar", buyerPhone = "9876543210", address = "123 MG Road, Bangalore", pincode = "560001", quantity = 2, totalAmount = 450.0, orderStatus = "Ready to Ship", orderDate = System.currentTimeMillis() - 86400000 * 1, syncedToServer = true)
                    )
                    orderDao.insertOrders(orders)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }
}
