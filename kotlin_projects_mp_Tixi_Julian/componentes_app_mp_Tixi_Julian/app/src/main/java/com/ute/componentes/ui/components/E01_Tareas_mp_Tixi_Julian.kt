// E01_Tareas_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog

data class Tarea(
    val id:         Int,
    val texto:      String,
    val completada: Boolean = false,
    val prioridad:  Int = 1 // 1 = Baja, 2 = Media, 3 = Alta
)

private val tareasIniciales = listOf(
    Tarea(1, "TCK-101: Reemplazar fuente de poder en servidor", completada = true, prioridad = 2),
    Tarea(2, "TCK-102: Restablecer enlace VPN en sucursal norte", completada = false, prioridad = 3),
    Tarea(3, "TCK-103: Actualizar controlador de impresora red", completada = false, prioridad = 1)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun E01_TareasScreen() {
    var tareas         by remember { mutableStateOf(tareasIniciales) }
    var filtro         by remember { mutableStateOf("Todas") }
    var mostrarDialogo by remember { mutableStateOf(false) }

    val tareasFiltradas = tareas.filter { tarea ->
        when (filtro) {
            "Pendientes"  -> !tarea.completada
            "Resueltas"   -> tarea.completada
            else          -> true
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Órdenes de Soporte (${tareas.size})", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { mostrarDialogo = true }) {
                Icon(Icons.Default.Add, contentDescription = "Nueva orden de soporte")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
        ) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                contentPadding        = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
            ) {
                items(listOf("Todas", "Pendientes", "Resueltas")) { opcion ->
                    FilterChip(
                        selected    = filtro == opcion,
                        onClick     = { filtro = opcion },
                        label       = { Text(opcion) },
                        leadingIcon = if (filtro == opcion) {{
                            Icon(
                                Icons.Default.Check,
                                contentDescription = null,
                                modifier = Modifier.size(FilterChipDefaults.IconSize)
                            )
                        }} else null
                    )
                }
            }

            LazyColumn(
                contentPadding      = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(tareasFiltradas, key = { it.id }) { tarea ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier          = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked         = tarea.completada,
                                onCheckedChange = { marcada ->
                                    tareas = tareas.map {
                                        if (it.id == tarea.id) it.copy(completada = marcada) else it
                                    }
                                }
                            )
                            Spacer(Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text           = tarea.texto,
                                    style          = MaterialTheme.typography.bodyLarge,
                                    textDecoration = if (tarea.completada) TextDecoration.LineThrough
                                                     else TextDecoration.None
                                )
                                Text(
                                    text  = "Prioridad SLA P${tarea.prioridad}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
                item { Spacer(Modifier.height(80.dp)) }
            }
        }
    }

    if (mostrarDialogo) {
        var texto     by remember { mutableStateOf("") }
        var prioridad by remember { mutableStateOf(1) }

        Dialog(onDismissRequest = { mostrarDialogo = false }) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier            = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "Nueva Orden de Soporte",
                        style      = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    OutlinedTextField(
                        value         = texto,
                        onValueChange = { texto = it },
                        label         = { Text("Descripción de incidencia") },
                        singleLine    = true,
                        modifier      = Modifier.fillMaxWidth()
                    )

                    Text("Nivel de Prioridad", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        (1..3).forEach { nivel ->
                            FilterChip(
                                selected = prioridad == nivel,
                                onClick  = { prioridad = nivel },
                                label    = { Text("P$nivel") }
                            )
                        }
                    }

                    Row(
                        modifier              = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(onClick = { mostrarDialogo = false }) {
                            Text("Cancelar")
                        }
                        Spacer(Modifier.width(8.dp))
                        Button(
                            onClick = {
                                tareas = tareas + Tarea(
                                    id        = System.currentTimeMillis().toInt(),
                                    texto     = texto.trim(),
                                    prioridad = prioridad
                                )
                                mostrarDialogo = false
                            },
                            enabled = texto.trim().isNotEmpty()
                        ) {
                            Text("Crear Orden")
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun E01_TareasPreview() {
    MaterialTheme { E01_TareasScreen() }
}
