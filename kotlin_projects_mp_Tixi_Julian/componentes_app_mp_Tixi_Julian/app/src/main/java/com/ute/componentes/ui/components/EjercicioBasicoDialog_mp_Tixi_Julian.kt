// EjercicioBasicoDialog_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// AlertDialog condicional según tiempo sin respuesta de un ticket de soporte
@Composable
fun EjercicioBasicoDialog() {
    var horasTexto     by remember { mutableStateOf("") }
    var mostrarDialogo by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = horasTexto,
            onValueChange = { horasTexto = it },
            label = { Text("Horas transcurridas del ticket") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true
        )
        Button(onClick = { mostrarDialogo = true }) {
            Text("Verificar SLA del Ticket")
        }
    }

    if (mostrarDialogo) {
        val horas = horasTexto.toIntOrNull() ?: 0
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = { Text("Estado de SLA - Soporte Técnico") },
            text  = {
                Text(
                    if (horas >= 24) "Alerta Crítica: Ticket vencido, escalar a Nivel 2."
                    else "Ticket dentro del tiempo límite de atención."
                )
            },
            confirmButton = {
                TextButton(onClick = { mostrarDialogo = false }) { Text("Entendido") }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun EjercicioBasicoDialogPreview() {
    MaterialTheme { EjercicioBasicoDialog() }
}
