// EjercicioBasicoTextField_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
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

// Promedio de calificación de atención en 2 tickets de soporte técnico
@Composable
fun EjercicioBasicoTextField() {
    var nota1 by remember { mutableStateOf("") }
    var nota2 by remember { mutableStateOf("") }

    val n1 = nota1.toDoubleOrNull() ?: 0.0
    val n2 = nota2.toDoubleOrNull() ?: 0.0
    val promedio = (n1 + n2) / 2

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Evaluación de Atención HelpDesk", style = MaterialTheme.typography.titleMedium)

        OutlinedTextField(
            value = nota1,
            onValueChange = { nota1 = it },
            label = { Text("Calificación Ticket 1 (0-10)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = nota2,
            onValueChange = { nota2 = it },
            label = { Text("Calificación Ticket 2 (0-10)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Text("Promedio de satisfacción: %.2f".format(promedio))

        Text(
            text  = if (promedio >= 7.0) "Calidad Aprobada ✓" else "Requiere Revisión SLA ✗",
            color = if (promedio >= 7.0) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.error
        )
    }
}
