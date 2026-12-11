// EjercicioBasicoTextFieldConteo_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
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

// Conteo de estaciones de trabajo en red par e impar para mantenimiento
@Composable
fun EjercicioBasicoTextFieldConteo() {
    var limiteTexto by remember { mutableStateOf("") }
    val limite = limiteTexto.toIntOrNull() ?: 0

    var pares = 0
    var impares = 0
    for (estacion in 1..limite) {
        if (estacion % 2 == 0) pares++ else impares++
    }

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Asignación de Equipos para Mantenimiento", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = limiteTexto,
            onValueChange = { limiteTexto = it },
            label = { Text("Cantidad de estaciones (1 hasta...)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        if (limite <= 0) {
            Text(
                text  = "Escribe un número de estaciones mayor a 0",
                color = MaterialTheme.colorScheme.error
            )
        } else {
            Text("Estaciones 1..$limite: $pares Turno Mañana (par), $impares Turno Tarde (impar)")
        }
    }
}
