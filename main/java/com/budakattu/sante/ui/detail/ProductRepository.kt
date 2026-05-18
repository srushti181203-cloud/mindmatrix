package com.budakattu.sante.data.local

import com.budakattu.sante.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepository @Inject constructor() {

    fun getAllProducts(): Flow<List<ProductEntity>> = flow {
        val products = (1..30).map { id ->
            val productInfo = when (id) {
                1 -> Triple("Wild Rock Honey", "ಕಾಡು ಜೇನುತುಪ್ಪ", "https://himalayanrockhoney.com/wp-content/uploads/2024/12/himalayan-rock-2-450x450.jpg")
                2 -> Triple("Honey Soaked Amla", "ಜೇನು ನೆಲ್ಲಿಕಾಯಿ", "https://honeyandspice.in/cdn/shop/files/2._Honey_Soaked_Amla_102_11zon.jpg?v=1735298538&width=480.jpg")
                3 -> Triple("Bamboo Fruit Basket", "ಬಿದಿರಿನ ಬುಟ್ಟಿ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRnymU4C2mLkyDq0pRaSxEA9pkLdCD8Uwr_xw&s.jpg")
                4 -> Triple("Pure Wild Turmeric", "ಕಾಡು ಅರಿಶಿನ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTnFN606bsRoMoKNSZYIm9g-FrzUEKLI6A3fg&s.jpg")
                5 -> Triple("BR Hills Tribal Coffee", "ಬುಡಕಟ್ಟು ಕಾಫಿ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTc5t-_uEjytrF6j01F5n1DMU5b7Mah9mrrFw&s.jpg")
                6 -> Triple("Natural Soapnuts", "ಅಂಟುವಾಳ ಕಾಯಿ", "https://www.anveya.com/cdn/shop/articles/Soap-Nuts-1.jpg?v=1613560627.jpg")
                7 -> Triple("Black Forest Pepper", "ಕರಿಮೆಣಸು", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRHYm3XISLBuG2jk9fxG5CS7c0FHPJbW_x1pg&s.jpg")
                8 -> Triple("Wild Shikakai Powder", "ಸೀಗೆಕಾಯಿ ಪುಡಿ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTcIboOJL2wwb6Xep1PZEiorqGa4GbJ4Ks4Nw&s.jpg")
                9 -> Triple("Lichen (Stone Flower)", "ಕಲ್ಲು ಹೂವು", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQjKysu6Gg7hpbK_IOR70-b4UpbSMg9HnTdxg&s.JPG")
                10 -> Triple("Haritaki (Alale)", "ಅಳಲೆಕಾಯಿ", "https://www.shudhonline.com/cdn/shop/products/15A.3Haradseed_1999x.jpg?v=1629310903.JPG")
                11 -> Triple("Wild Dry Ginger", "ಒಣ ಶುಂಠಿ", "https://static.toiimg.com/thumb/imgsize-23456,msid-106903747,width-600,resizemode-4/106903747.jpg")
                12 -> Triple("Sun-Dried Kokum", "ಪುನರ್ಪುಳಿ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSl0wS7dFjpS3Gj3PKsSIkEW7THATTnYFmsyQ&s.jpg")
                13 -> Triple("Roasted Wild Cashews", "ಕಾಡು ಗೇರುಬೀಜ", "https://estaasweets.com/cdn/shop/files/RoastedCashewNut-EstaaSweets-Bangalore.webp?v=1756090795.jpg")
                14 -> Triple("Forest Tamarind", "ಹುಣಸೆಹಣ್ಣು", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQ9GktN7LYUUkM1UvnnYPgc9Y5FwuSMYcTBqA&s.jpg")
                15 -> Triple("Pure Neem Oil", "ಬೇವು ಎಣ್ಣೆ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSjucEVpcGvfRPcYPomUjYfZwOpqN7bOoCdWA&s.jpg")
                16 -> Triple("Tribal Rajamudi Rice", "ರಾಜಮುಡಿ ಅಕ್ಕಿ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQqcaR4wWw5auSZ_7SDqvtMTpew3_tYnzzTSQ&s.jpg")
                17 -> Triple("Cold Pressed Castor Oil", "ಹರಳೆಣ್ಣೆ", "https://www.ambujasolvex.com/ast/uploads/2024/04/Regular-Castor-Oil-vs.-Cold-Pressed-Castor-Oil-781x781.jpg")
                18 -> Triple("Vetiver (Cooling Root)", "ರಾಮಚಪ್ಪ ಹುಲ್ಲು", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcScsjVAT9296RbQspvxDiQ5h0DOloHhlJyccQ&s.jpg")
                19 -> Triple("Wild Mango Pickle", "ಕಾಡು ಮಾವಿನ ಉಪ್ಪಿನಕಾಯಿ", "https://bhatnbhat.in/cdn/shop/files/BhatnBhat_7_-min_2.jpg?v=1722001753&width=1445.jpg")
                20 -> Triple("Herbal Bath Soap", "ಗಿಡಮೂಲಿಕೆ ಸೋಪು", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSoZiovKCoTSKpcUEjxIrdVpfeOlxdGfnZe7g&s.jpg")
                21 -> Triple("Wild Cardamom", "ಏಲಕ್ಕಿ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTfsoMh5xYTSLC1eUj7nITBk7nBQsPeD0budg&s.jpg")
                22 -> Triple("Forest Cloves", "ಲವಂಗ", "https://cdn.shopify.com/s/files/1/0555/9861/files/f4e296f16ea25f79853a65771ab7aa9b.png?v=1774347089.jpg")
                23 -> Triple("Wild Cinnamon Bark", "ದಾಲ್ಚಿನ್ನಿ", "https://cdn.shopify.com/s/files/1/0599/4145/3910/files/Cinnamon2.jpg?v=1769215485.jpg")
                24 -> Triple("Dried Forest Mushroom", "ಕಾಡು ಅಣಬೆ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRQBrefjnhEqORcoThECG_BoKIq1zfHp2zapg&s.jpg")
                25 -> Triple("Mahua Seed Oil", "ಇಪ್ಪೆ ಎಣ್ಣೆ", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTxqhLh-5ZLeJHjmxvfRrbhOkyXw_ILSBnvDQ&s.jpg")
                26 -> Triple("Pickled Bamboo Shoots", "ಬಿದಿರಿನ ಕಂಠೆ", "https://img-global.cpcdn.com/recipes/6356996321181696/1200x630cq80/photo.jpg")
                27 -> Triple("Tribal Handwoven Shawl", "ಬುಡಕಟ್ಟು ಶಾಲು", "https://www.mystore.in/s/62ea2c599d1398fa16dbae0a/g/6936cd819242631fe803c1e8/20.png")
                28 -> Triple("Natural Grass Mat", "ದರ್ಭೆ ಹಾಸಿಗೆ", "https://4.imimg.com/data4/TR/OJ/MY-23309673/natural-grass-carpet-500x500.jpg")
                29 -> Triple("Wild Berry Preserve", "ಕಾಡು ಹಣ್ಣಿನ ಜ್ಯಾಮ್", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcThD0CjRV7p9X_e_9gbmoJ3a2upQddDgkP4Ig&s.jpg")
                else -> Triple("Traditional Tribal Art", "ಬುಡಕಟ್ಟು ಚಿತ್ರಕಲೆ", "https://cdn11.bigcommerce.com/s-x49po/images/stencil/1500x1500/products/86868/252201/1658165357848_Tribal_Art-Kilbil_6__36625.1687004462.jpg?c=2&imbypass=on.jpg")
            }
            val category = when (id % 5) {
                0 -> "Raw Honey"
                1 -> "Bamboo Crafts"
                2 -> "Forest Herbs"
                3 -> "Spices & Grains"
                else -> "Beverages"
            }
            ProductEntity(
                id = id,
                name = productInfo.first,
                nameKannada = productInfo.second,
                description = "Pure forest treasure sourced directly from tribal communities.",
                category = category,
                imageUrl = productInfo.third,
                pricePerUnit = 100.0 + (id * 10),
                unit = if (id % 2 == 0) "kg" else "500g",
                stockAvailable = 100 - id,
                season = "All Year",
                familyId = 1
            )
        }
        emit(products)
    }
}
