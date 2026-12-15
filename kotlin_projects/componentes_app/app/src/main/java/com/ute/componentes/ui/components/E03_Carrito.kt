package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.Store
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

data class Producto(
    val id:     Int,
    val nombre: String,
    val precio: Double
)

data class ItemCarrito(
    val producto: Producto,
    val cantidad: Int
)

private val catalogoProductos = listOf(
    Producto(1, "Teclado Mecánico", 65.00),
    Producto(2, "Mouse Inalámbrico", 29.50),
    Producto(3, "Monitor 24\"", 189.99),
    Producto(4, "Auriculares USB-C", 45.00),
    Producto(5, "Soporte Laptop", 22.00)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun E03_CarritoScreen() {
    var pestana by remember { mutableStateOf("catalogo") }
    val carrito = remember { mutableStateListOf<ItemCarrito>() }

    val totalItems = carrito.sumOf { it.cantidad }
    val totalPrecio = carrito.sumOf { it.producto.precio * it.cantidad }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        if (pestana == "catalogo") "Catálogo" else "Carrito ($totalItems)",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = pestana == "catalogo",
                    onClick  = { pestana = "catalogo" },
                    icon     = {
                        Icon(
                            if (pestana == "catalogo") Icons.Filled.Store else Icons.Outlined.Store,
                            contentDescription = "Catálogo"
                        )
                    },
                    label = { Text("Catálogo") }
                )
                NavigationBarItem(
                    selected = pestana == "carrito",
                    onClick  = { pestana = "carrito" },
                    icon     = {
                        Icon(
                            if (pestana == "carrito") Icons.Filled.ShoppingCart
                            else Icons.Outlined.ShoppingCart,
                            contentDescription = "Carrito"
                        )
                    },
                    label = { Text("Carrito ($totalItems)") }
                )
            }
        }
    ) { paddingValues ->
        if (pestana == "catalogo") {
            LazyColumn(
                modifier            = Modifier.padding(paddingValues).fillMaxSize(),
                contentPadding      = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(catalogoProductos, key = { it.id }) { producto ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier          = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    producto.nombre,
                                    style      = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    "$%.2f".format(producto.precio),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            FilledTonalButton(onClick = {
                                val index = carrito.indexOfFirst { it.producto.id == producto.id }
                                if (index >= 0) {
                                    val actual = carrito[index]
                                    carrito[index] = actual.copy(cantidad = actual.cantidad + 1)
                                } else {
                                    carrito.add(ItemCarrito(producto, 1))
                                }
                            }) {
                                Text("Agregar")
                            }
                        }
                    }
                }
            }
        } else {
            if (carrito.isEmpty()) {
                Box(
                    modifier         = Modifier.padding(paddingValues).fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Tu carrito está vacío",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .padding(paddingValues)
                        .fillMaxSize()
                ) {
                    LazyColumn(
                        modifier            = Modifier.weight(1f),
                        contentPadding      = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(carrito, key = { it.producto.id }) { item ->
                            ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier          = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            item.producto.nombre,
                                            fontWeight = FontWeight.SemiBold,
                                            style      = MaterialTheme.typography.titleSmall
                                        )
                                        Text(
                                            "Subtotal: $%.2f".format(item.producto.precio * item.cantidad),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    IconButton(onClick = {
                                        val index = carrito.indexOfFirst { it.producto.id == item.producto.id }
                                        if (index >= 0) {
                                            if (item.cantidad > 1) {
                                                carrito[index] = item.copy(cantidad = item.cantidad - 1)
                                            } else {
                                                carrito.removeAt(index)
                                            }
                                        }
                                    }) {
                                        Icon(Icons.Default.Remove, contentDescription = "Disminuir")
                                    }
                                    Text(
                                        "${item.cantidad}",
                                        style      = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    IconButton(onClick = {
                                        val index = carrito.indexOfFirst { it.producto.id == item.producto.id }
                                        if (index >= 0) {
                                            carrito[index] = item.copy(cantidad = item.cantidad + 1)
                                        }
                                    }) {
                                        Icon(Icons.Default.Add, contentDescription = "Aumentar")
                                    }
                                }
                            }
                        }
                    }

                    HorizontalDivider()
                    Row(
                        modifier              = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment     = Alignment.CenterVertically
                    ) {
                        Text(
                            "Total",
                            style      = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "$%.2f".format(totalPrecio),
                            style      = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color      = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun E03_CarritoPreview() {
    MaterialTheme { E03_CarritoScreen() }
}
