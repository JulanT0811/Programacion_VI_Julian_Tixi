// EjercicioBasicoNavigationBar_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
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

// NavigationBar para calcular ingreso o cierre de tickets en cola
@Composable
fun EjercicioBasicoNavigationBar() {
    var operacion by remember { mutableStateOf("ingresar") }
    var a by remember { mutableStateOf("") }
    var b by remember { mutableStateOf("") }

    val ticketsActuales = a.toDoubleOrNull() ?: 0.0
    val ticketsMovimiento = b.toDoubleOrNull() ?: 0.0
    val resultado = if (operacion == "ingresar") ticketsActuales + ticketsMovimiento else ticketsActuales - ticketsMovimiento

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = operacion == "ingresar",
                    onClick  = { operacion = "ingresar" },
                    icon     = { Icon(Icons.Default.Add, contentDescription = "Ingresar Tickets") },
                    label    = { Text("Nuevos (+)") }
                )
                NavigationBarItem(
                    selected = operacion == "cerrar",
                    onClick  = { operacion = "cerrar" },
                    icon     = { Icon(Icons.Default.Remove, contentDescription = "Cerrar Tickets") },
                    label    = { Text("Resueltos (-)") }
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = a,
                onValueChange = { a = it },
                label = { Text("Tickets actuales en cola") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            OutlinedTextField(
                value = b,
                onValueChange = { b = it },
                label = { Text("Tickets a registrar / resolver") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Text(
                "Cola resultante ($operacion): $resultado tickets",
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EjercicioBasicoNavigationBarPreview() {
    MaterialTheme { EjercicioBasicoNavigationBar() }
}
