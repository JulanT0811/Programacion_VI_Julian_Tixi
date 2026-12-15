package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

// Función independiente requerida por el enunciado
fun calcularCompra(
    precio: Double,
    cantidad: Int,
    tipoCliente: Int
): Double {
    val subtotal = precio * cantidad

    // Porcentaje según tipo de cliente
    val porcentajeCliente = when (tipoCliente) {
        1 -> 0.0   // Normal
        2 -> 0.05  // Frecuente (5%)
        3 -> 0.15  // VIP (15%)
        else -> 0.0
    }

    // Descuento adicional acumulado del 5% si supera los $200
    val porcentajeAdicional = if (subtotal > 200.0) 0.05 else 0.0

    val porcentajeTotal = porcentajeCliente + porcentajeAdicional
    val montoDescuento = subtotal * porcentajeTotal

    return subtotal - montoDescuento
}

@Composable
fun CalculadoraCompra() {
    var precioTexto by remember { mutableStateOf("") }
    var cantidadTexto by remember { mutableStateOf("") }
    var tipoClienteTexto by remember { mutableStateOf("") }

    var resultado by remember { mutableStateOf("") }
    var esError by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Calculadora de descuento en compra",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = precioTexto,
            onValueChange = { precioTexto = it },
            label = { Text("Precio del producto ($)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = cantidadTexto,
            onValueChange = { cantidadTexto = it },
            label = { Text("Cantidad (unidades)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = tipoClienteTexto,
            onValueChange = { tipoClienteTexto = it },
            label = { Text("Tipo de cliente (1 = Normal, 2 = Frecuente, 3 = VIP)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val precio = precioTexto.toDoubleOrNull()
                val cantidad = cantidadTexto.toIntOrNull()
                val tipoCliente = tipoClienteTexto.toIntOrNull()

                when {
                    precio == null || precio <= 0.0 -> {
                        resultado = "Error: Ingrese un precio válido y mayor a 0."
                        esError = true
                    }
                    cantidad == null || cantidad <= 0 -> {
                        resultado = "Error: Ingrese una cantidad entera mayor a 0."
                        esError = true
                    }
                    tipoCliente == null || tipoCliente !in 1..3 -> {
                        resultado = "Error: Tipo de cliente no válido. Use 1 (Normal), 2 (Frecuente) o 3 (VIP)."
                        esError = true
                    }
                    else -> {
                        val subtotal = precio * cantidad
                        val totalFinal = calcularCompra(precio, cantidad, tipoCliente)
                        val descuentoAplicado = subtotal - totalFinal

                        resultado = buildString {
                            appendLine("Subtotal: $%.2f".format(subtotal))
                            appendLine("Descuento aplicado: $%.2f".format(descuentoAplicado))
                            append("Total final a pagar: $%.2f".format(totalFinal))
                        }
                        esError = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular compra")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = resultado,
            style = MaterialTheme.typography.titleMedium,
            color = if (esError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
        )
    }
}