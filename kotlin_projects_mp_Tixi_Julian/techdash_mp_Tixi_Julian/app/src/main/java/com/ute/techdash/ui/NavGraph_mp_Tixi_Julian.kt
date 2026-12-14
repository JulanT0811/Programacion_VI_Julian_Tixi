// ui/NavGraph_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.techdash.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ute.techdash.ui.hardware.DashboardHardware
import com.ute.techdash.ui.hardware.gps.PantallaGPS
import com.ute.techdash.ui.hardware.sensores.PantallaSensores
import com.ute.techdash.ui.multimedia.PantallaMultimedia
import com.ute.techdash.ui.permisos.PantallaPermisos
import com.ute.techdash.ui.utils.ajustes.PantallaAjustes

@Composable
fun TechDashNavGraph() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "dashboard") {
        composable("dashboard")  { PantallaDashboard(navController) }
        composable("gps")        { PantallaGPS() }
        composable("sensores")   { PantallaSensores() }
        composable("hardware")   { DashboardHardware() }
        composable("multimedia") { PantallaMultimedia() }
        composable("permisos")   { PantallaPermisos(onTodosConcedidos = { navController.popBackStack() }) }
        composable("ajustes")    { PantallaAjustes() }
    }
}
