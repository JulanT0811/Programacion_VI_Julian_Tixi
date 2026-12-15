// ConteoConBoton_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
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

// Función para distribuir tickets en cola par (Software) e impar (Hardware)
fun contarParesImpares(limiteTexto: String): String {
    val limite = limiteTexto.toIntOrNull()
    if (limite == null || limite <= 0) {
        return "Escribe una cantidad de tickets mayor a 0"
    }
    var pares = 0
    var impares = 0

    for (numero in 1..limite) {
        if (numero % 2 == 0) {
            pares++
        } else {
            impares++
        }
    }

    return "De $limite tickets: $pares para Software (par) y $impares para Hardware (impar)"
}

@Composable
fun ConteoConBoton() {
    var limiteTexto by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "Distribución de Tickets de Soporte",
            style = MaterialTheme.typography.titleMedium
        )

        OutlinedTextField(
            value = limiteTexto,
            onValueChange = { limiteTexto = it },
            label = { Text("Cantidad de tickets en lote...") },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                resultado = contarParesImpares(limiteTexto)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Distribuir tickets")
        }

        if (resultado.isNotEmpty()) {
            Text(
                text = resultado,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
