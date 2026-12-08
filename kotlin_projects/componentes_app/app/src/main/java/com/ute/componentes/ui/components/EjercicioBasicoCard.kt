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

// Ejercicio básico: Card con color condicional
@Composable
fun EjercicioBasicoCard(promedio: Double = 8.5) {
    val aprobado = promedio >= 7.0

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            // containerColor condicional: verde-ish si aprueba, rojo-ish si no
            containerColor = if (aprobado)
                MaterialTheme.colorScheme.primaryContainer
            else
                MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Resultado", style = MaterialTheme.typography.labelLarge)
            Text("Promedio: %.2f".format(promedio))
            Text(if (aprobado) "Aprobado ✓" else "Reprobado ✗")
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
