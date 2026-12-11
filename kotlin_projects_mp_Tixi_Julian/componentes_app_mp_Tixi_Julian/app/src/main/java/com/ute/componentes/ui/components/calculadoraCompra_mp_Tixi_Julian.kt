// calculadoraCompra_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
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

// Cálculo de cotización de servicios técnicos con descuento según plan de soporte
fun calcularCompra(
    precio: Double,
    cantidad: Int,
    tipoCliente: Int
): Double {
    val subtotal = precio * cantidad

    // Porcentaje según plan de soporte del cliente
    val porcentajeCliente = when (tipoCliente) {
        1 -> 0.0   // Básico
        2 -> 0.05  // Contrato Mensual (5%)
        3 -> 0.15  // Corporativo SLA 24/7 (15%)
        else -> 0.0
    }

    // Descuento adicional acumulado del 5% si el servicio supera los $200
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
            text = "Cotizador de Servicios de Soporte Técnico",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = precioTexto,
            onValueChange = { precioTexto = it },
            label = { Text("Costo por mantenimiento o repuesto ($)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = cantidadTexto,
            onValueChange = { cantidadTexto = it },
            label = { Text("Cantidad de equipos a intervenir") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = tipoClienteTexto,
            onValueChange = { tipoClienteTexto = it },
            label = { Text("Plan (1 = Básico, 2 = Contrato, 3 = Corporativo)") },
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
                        resultado = "Error: Ingrese un costo unitario válido mayor a 0."
                        esError = true
                    }
                    cantidad == null || cantidad <= 0 -> {
                        resultado = "Error: Ingrese una cantidad de equipos mayor a 0."
                        esError = true
                    }
                    tipoCliente == null || tipoCliente !in 1..3 -> {
                        resultado = "Error: Plan no válido. Use 1 (Básico), 2 (Contrato) o 3 (Corporativo)."
                        esError = true
                    }
                    else -> {
                        val subtotal = precio * cantidad
                        val totalFinal = calcularCompra(precio, cantidad, tipoCliente)
                        val descuentoAplicado = subtotal - totalFinal

                        resultado = buildString {
                            appendLine("Subtotal servicio: $%.2f".format(subtotal))
                            appendLine("Descuento por plan SLA: $%.2f".format(descuentoAplicado))
                            append("Total orden de soporte: $%.2f".format(totalFinal))
                        }
                        esError = false
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular cotización de soporte")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = resultado,
            style = MaterialTheme.typography.titleMedium,
            color = if (esError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
        )
    }
}
