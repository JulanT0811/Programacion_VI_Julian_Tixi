// EjercicioBasicoCard_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Card condicional según calificación de calidad SLA del soporte técnico
@Composable
fun EjercicioBasicoCard(promedio: Double = 8.5) {
    val cumpleSla = promedio >= 7.0

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = if (cumpleSla)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Evaluación de Calidad HelpDesk", style = MaterialTheme.typography.labelLarge)
            Text("Índice de satisfacción SLA: %.2f / 10".format(promedio))
            Text(if (cumpleSla) "SLA Cumplido ✓" else "SLA Incumplido ✗")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun EjercicioBasicoCardPreview() {
    MaterialTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EjercicioBasicoCard(promedio = 8.5)
            EjercicioBasicoCard(promedio = 5.0)
        }
    }
}
