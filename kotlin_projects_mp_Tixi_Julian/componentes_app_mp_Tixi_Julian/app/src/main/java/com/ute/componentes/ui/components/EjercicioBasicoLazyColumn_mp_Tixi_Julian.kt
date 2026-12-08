// EjercicioBasicoLazyColumn_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Lista de tickets asignados por turno (Par: Remoto, Impar: Presencial)
@Composable
fun EjercicioBasicoLazyColumn() {
    val tickets = (1..20).toList()

    LazyColumn(
        contentPadding      = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(tickets) { ticket ->
            val esRemoto = ticket % 2 == 0
            Text(
                text  = "Ticket #$ticket → ${if (esRemoto) "Soporte Remoto" else "Soporte En Sitio"}",
                color = if (esRemoto) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.error
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EjercicioBasicoLazyColumnPreview() {
    MaterialTheme { EjercicioBasicoLazyColumn() }
}
