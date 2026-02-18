package com.example.prueba

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

/* ----------- PALETA DEL LOGO ----------- */
val BrandRed = Color(0xFF9B1C1C)
val BrandGold = Color(0xFFFFB300)
val BrandCream = Color(0xFFFFF3E0)

val AppColors = lightColorScheme(
    primary = BrandRed,
    secondary = BrandGold,
    background = BrandCream
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = AppColors) {
                MainScreen()
            }
        }
    }
}

/* ----------- MODELOS ----------- */
data class MenuItem(
    val name: String,
    val price: String,
    val imageRes: Int,
    val description: String
)

enum class Screen {
    Home, Menu, About, Contact, AddProduct
}

/* ----------- CONTROL PRINCIPAL ----------- */
@Composable
fun MainScreen() {
    var selectedItem by remember { mutableStateOf<MenuItem?>(null) }
    var currentScreen by remember { mutableStateOf(Screen.Home) }
    var productList by remember { mutableStateOf<List<MenuItem>>(emptyList()) }

    Surface(modifier = Modifier.fillMaxSize()) {
        when {
            selectedItem != null -> {
                MenuItemDetailScreen(
                    menuItem = selectedItem!!,
                    onBackClick = { selectedItem = null }
                )
            }
            else -> {
                when (currentScreen) {
                    Screen.Home -> HomeScreen(
                        onStartClick = { currentScreen = Screen.Menu },
                        onAboutClick = { currentScreen = Screen.About },
                        onContactClick = { currentScreen = Screen.Contact },
                        onAddProductClick = { currentScreen = Screen.AddProduct }
                    )
                    Screen.Menu -> FastFoodMenuScreen(
                        onBackClick = { currentScreen = Screen.Home },
                        onItemClick = { selectedItem = it },
                        extraItems = productList
                    )
                    Screen.About -> AboutScreen { currentScreen = Screen.Home }
                    Screen.Contact -> ContactScreen { currentScreen = Screen.Home }
                    Screen.AddProduct -> AddProductScreen(
                        onBackClick = { currentScreen = Screen.Home },
                        onProductAdded = { newProduct ->
                            productList = productList + newProduct
                        }
                    )
                }
            }
        }
    }
}

/* ----------- BOTON PROFESIONAL ----------- */
@Composable
fun AppButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .width(230.dp)
            .height(55.dp),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = BrandRed,
            contentColor = Color.White
        )
    ) {
        Text(text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
    }
}

/* ----------- HOME ----------- */
@Composable
fun HomeScreen(
    onStartClick: () -> Unit,
    onAboutClick: () -> Unit,
    onContactClick: () -> Unit,
    onAddProductClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().background(BrandCream),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Bienvenido a Crispy Point", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = BrandRed)
        Spacer(modifier = Modifier.height(16.dp))
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = "Logo",
            modifier = Modifier.size(220.dp)
        )
        Spacer(modifier = Modifier.height(28.dp))
        AppButton("Nosotros", onAboutClick)
        Spacer(modifier = Modifier.height(12.dp))
        AppButton("Ver Menú", onStartClick)
        Spacer(modifier = Modifier.height(12.dp))
        AppButton("Contáctanos", onContactClick)
        Spacer(modifier = Modifier.height(12.dp))
        Button(
            onClick = onAddProductClick,
            modifier = Modifier.width(230.dp).height(55.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = BrandGold, contentColor = Color.Black)
        ) {
            Text("Agregar Productos", fontWeight = FontWeight.Bold)
        }
    }
}

/* ----------- ABOUT ----------- */
@Composable
fun AboutScreen(onBackClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(BrandCream).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Sobre Nosotros", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = BrandRed)
        Spacer(modifier = Modifier.height(20.dp))
        Image(painter = painterResource(R.drawable.logo), contentDescription = null, modifier = Modifier.size(180.dp))
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            "Crispy Point es una app creada para ofrecer comida rápida deliciosa, con calidad y sabor dominicano.",
            textAlign = TextAlign.Center, fontSize = 17.sp
        )
        Spacer(modifier = Modifier.height(30.dp))
        AppButton("Volver al Inicio", onBackClick)
    }
}

/* ----------- CONTACT ----------- */
@Composable
fun ContactScreen(onBackClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(BrandCream).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Contáctanos", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = BrandRed)
        Spacer(modifier = Modifier.height(16.dp))
        Image(painter = painterResource(R.drawable.contact), contentDescription = null, modifier = Modifier.size(150.dp))
        Spacer(modifier = Modifier.height(20.dp))
        Text("Krisanny Santos", fontWeight = FontWeight.Bold)
        Text("829 924 7789")
        Spacer(modifier = Modifier.height(12.dp))
        Text("Dismaury de Jesus Santos", fontWeight = FontWeight.Bold)
        Text("849 629 6557")
        Spacer(modifier = Modifier.height(12.dp))
        Text("Jima Abajo, La Vega")
        Spacer(modifier = Modifier.height(28.dp))
        AppButton("Volver al Inicio", onBackClick)
    }
}

/* ----------- MENU ----------- */
@Composable
fun FastFoodMenuScreen(onBackClick: () -> Unit, onItemClick: (MenuItem) -> Unit, extraItems: List<MenuItem>) {
    val defaultItems = listOf(
        MenuItem("Hamburguesa", "RD$ 350", R.drawable.burger, "Hamburguesa deliciosa"),
        MenuItem("Papas", "RD$ 150", R.drawable.fries, "Papas crujientes"),
        MenuItem("Refresco", "RD$ 100", R.drawable.soda, "Bebida fría"),
        MenuItem("Pollo", "RD$ 400", R.drawable.chicken, "Pollo frito")
    )
    val menuItems = defaultItems + extraItems
    Column(modifier = Modifier.fillMaxSize().background(BrandCream).padding(20.dp)) {
        Text("Nuestro Menú", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = BrandRed)
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(menuItems) { item ->
                MenuItemCard(item, onItemClick)
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        AppButton("Volver", onBackClick)
    }
}

/* ----------- CARD PROFESIONAL ----------- */
@Composable
fun MenuItemCard(menuItem: MenuItem, onItemClick: (MenuItem) -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp).clickable { onItemClick(menuItem) }
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(menuItem.imageRes),
                contentDescription = menuItem.name,
                modifier = Modifier.size(90.dp).clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(18.dp))
            Column {
                Text(menuItem.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(menuItem.price, color = BrandRed, fontWeight = FontWeight.Bold)
            }
        }
    }
}

/* ----------- DETALLE ----------- */
@Composable
fun MenuItemDetailScreen(menuItem: MenuItem, onBackClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(BrandCream).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(painter = painterResource(menuItem.imageRes), contentDescription = menuItem.name, modifier = Modifier.size(220.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text(menuItem.name, fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text(menuItem.price, fontSize = 22.sp, color = BrandRed)
        Spacer(modifier = Modifier.height(10.dp))
        Text(menuItem.description, textAlign = TextAlign.Center)
        Spacer(modifier = Modifier.height(24.dp))
        AppButton("Volver", onBackClick)
    }
}

/* ----------- ADD PRODUCT ----------- */
@Composable
fun AddProductScreen(onBackClick: () -> Unit, onProductAdded: (MenuItem) -> Unit) {
    var name by remember { mutableStateOf("") }
    var desc by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var show by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().background(BrandCream).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Agregar Producto", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = BrandRed)
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(name, { name = it }, label = { Text("Nombre") })
        OutlinedTextField(desc, { desc = it }, label = { Text("Descripción") })
        OutlinedTextField(price, { price = it }, label = { Text("Precio en RD$") })
        Spacer(modifier = Modifier.height(20.dp))
        AppButton("Guardar") {
            val newProduct = MenuItem(name, "RD$ $price", R.drawable.burger, desc)
            onProductAdded(newProduct)
            show = true
            name = ""; desc = ""; price = ""
        }
        if (show) {
            Spacer(modifier = Modifier.height(16.dp))
            Text("Producto agregado ✔", color = BrandRed)
            LaunchedEffect(true) {
                delay(1800)
                show = false
                onBackClick()
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        AppButton("Volver", onBackClick)
    }
}