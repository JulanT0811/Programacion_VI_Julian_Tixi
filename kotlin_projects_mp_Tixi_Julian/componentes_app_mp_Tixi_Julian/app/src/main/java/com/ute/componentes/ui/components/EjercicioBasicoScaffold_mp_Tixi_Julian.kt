// EjercicioBasicoScaffold_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Scaffold con TopAppBar para evaluar desempeño promedio de técnico HelpDesk
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EjercicioBasicoScaffold() {
    var puntajeHardware by remember { mutableStateOf("") }
    var puntajeSoftware by remember { mutableStateOf("") }
    val promedio = ((puntajeHardware.toDoubleOrNull() ?: 0.0) + (puntajeSoftware.toDoubleOrNull() ?: 0.0)) / 2

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Evaluación Técnica SLA") })
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = puntajeHardware,
                onValueChange = { puntajeHardware = it },
                label = { Text("Calificación Soporte Hardware") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            OutlinedTextField(
                value = puntajeSoftware,
                onValueChange = { puntajeSoftware = it },
                label = { Text("Calificación Soporte Software") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Text(
                if (promedio >= 7.0) "Desempeño Óptimo ✓ (${"%.2f".format(promedio)})"
                else "Requiere Capacitación ✗ (${"%.2f".format(promedio)})"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EjercicioBasicoScaffoldPreview() {
    MaterialTheme { EjercicioBasicoScaffold() }
}
