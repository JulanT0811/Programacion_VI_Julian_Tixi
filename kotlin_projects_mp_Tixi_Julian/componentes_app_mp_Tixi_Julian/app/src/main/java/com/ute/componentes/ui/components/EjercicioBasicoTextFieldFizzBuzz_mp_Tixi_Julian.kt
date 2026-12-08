// EjercicioBasicoTextFieldFizzBuzz_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Clasificador automático de prioridad en cola de tickets (Hardware / Red / Crítico)
@Composable
fun EjercicioBasicoTextFieldFizzBuzz() {
    var limiteTexto by remember { mutableStateOf("") }
    val limite = (limiteTexto.toIntOrNull() ?: 0).coerceIn(0, 50)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Clasificador de Alertas de Soporte", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = limiteTexto,
            onValueChange = { limiteTexto = it },
            label = { Text("Cantidad de tickets a evaluar (máx. 50)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        for (ticket in 1..limite) {
            val texto = when {
                ticket % 15 == 0 -> "Ticket #$ticket → Crítico (Hardware + Red)"
                ticket % 3  == 0 -> "Ticket #$ticket → Revisión Hardware"
                ticket % 5  == 0 -> "Ticket #$ticket → Revisión Red"
                else             -> "Ticket #$ticket → Soporte Estándar"
            }
            Text(texto)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EjercicioBasicoTextFieldFizzBuzzPreview() {
    MaterialTheme { EjercicioBasicoTextFieldFizzBuzz() }
}
