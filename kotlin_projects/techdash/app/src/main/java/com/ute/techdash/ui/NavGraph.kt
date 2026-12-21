package com.ute.techdash.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ute.techdash.ui.acerca.PantallaAcercaDe
import com.ute.techdash.ui.ajustes.PantallaAjustes
import com.ute.techdash.ui.hardware.DashboardHardware
import com.ute.techdash.ui.hardware.gps.PantallaGPS
import com.ute.techdash.ui.hardware.red.BannerConectividad
import com.ute.techdash.ui.hardware.red.ConectividadRepository
import com.ute.techdash.ui.hardware.sensores.PantallaSensores
import com.ute.techdash.ui.media.PantallaStreaming
import com.ute.techdash.ui.multimedia.PantallaGaleria
import com.ute.techdash.ui.notificaciones.PantallaConfigFCM
import com.ute.techdash.ui.notificaciones.PantallaNotificacionesLocales
import com.ute.techdash.ui.tareas.PantallaTareas

@Composable
fun TechDashNavGraph() {
    val navController = rememberNavController()
    val contexto      = LocalContext.current
    val repositorioRed = remember { ConectividadRepository(contexto) }

    // El banner de red envuelve toda la app (p21)
    Column {
        BannerConectividad(repositorioRed)

        NavHost(navController, startDestination = "dashboard") {
            composable("dashboard") { PantallaDashboard(navController) }
            composable("gps")       { PantallaGPS() }
            composable("sensores")  { PantallaSensores() }
            composable("hardware")  { DashboardHardware() }
            composable("ajustes")   { PantallaAjustes() }
            composable("tareas")    { PantallaTareas() }
            composable("notificaciones") { PantallaNotificacionesLocales() }    // ← nuevo (p20)
            composable("config_fcm")     { PantallaConfigFCM() }                // ← nuevo (p20)
            composable("streaming")      { PantallaStreaming() }                // ← nuevo (p21)
            composable("galeria")        { PantallaGaleria() }                  // ← galería con video (p17)
            composable("acerca")         { PantallaAcercaDe() }                 // ← nuevo (p22)
        }
    }
}
