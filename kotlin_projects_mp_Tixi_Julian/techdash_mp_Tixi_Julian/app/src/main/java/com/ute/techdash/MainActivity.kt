// MainActivity.kt — Sistema de Soporte Técnico (TechDash)
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.techdash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ute.techdash.ui.TechDashNavGraph
import com.ute.techdash.ui.theme.TechDashTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechDashTheme {
                // Módulos del Sistema de Soporte Técnico en Campo:
                // PantallaConPermiso()
                // SolicitarPermisosMultiples()
                // PantallaPermisos(onTodosConcedidos = { })
                // PantallaMultimedia()
                // PantallaGPS()
                // PantallaSensores()
                // DashboardHardware()
                TechDashNavGraph()
            }
        }
    }
}
