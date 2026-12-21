// 📁 Nuevo archivo → ui/acerca/PantallaAcercaDe.kt
package com.ute.techdash.ui.acerca

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAcercaDe() {
    val context = LocalContext.current

    // Obtener versionName y versionCode en runtime
    val versionName = remember {
        context.packageManager
            .getPackageInfo(context.packageName, 0)
            .versionName ?: "N/A"
    }
    val versionCode = remember {
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.P) {
            context.packageManager
                .getPackageInfo(context.packageName, 0)
                .longVersionCode
        } else {
            @Suppress("DEPRECATION")
            context.packageManager
                .getPackageInfo(context.packageName, 0)
                .versionCode.toLong()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Acerca de", fontWeight = FontWeight.Bold) }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier        = Modifier.padding(padding).fillMaxSize(),
            contentPadding  = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Icono y nombre
            item {
                Column(
                    Modifier.fillMaxWidth().padding(vertical = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier
                            .size(80.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.Memory,
                            contentDescription = null,
                            modifier = Modifier.size(48.dp),
                            tint     = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "TechDash",
                        style      = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Versión $versionName (build $versionCode)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Información de la app
            item {
                ElevatedCard(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Información",
                            fontWeight = FontWeight.SemiBold,
                            style      = MaterialTheme.typography.titleSmall,
                            color      = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.height(8.dp))

                        FilaInfo("Versión",       versionName)
                        FilaInfo("Build",          versionCode.toString())
                        FilaInfo("Package",        context.packageName)
                        FilaInfo("Android mínimo", "7.0 (API 24)")
                        FilaInfo("Target SDK",     "API 37")
                    }
                }
            }

            // Stack tecnológico
            item {
                ElevatedCard(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Tecnologías",
                            fontWeight = FontWeight.SemiBold,
                            style      = MaterialTheme.typography.titleSmall,
                            color      = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.height(8.dp))

                        val stack = listOf(
                            "Kotlin 2.2.10"         to "Lenguaje principal",
                            "Jetpack Compose"       to "UI declarativa",
                            "Material Design 3"     to "Sistema de diseño",
                            "Coroutines + Flow"     to "Concurrencia y reactividad",
                            "Room"                  to "Base de datos local",
                            "DataStore"             to "Preferencias",
                            "Retrofit"              to "Cliente HTTP",
                            "Firebase FCM"          to "Notificaciones push",
                            "Media3/ExoPlayer"      to "Reproducción de medios",
                            "CameraX"               to "Acceso a cámara"
                        )

                        stack.forEach { (tech, desc) ->
                            Row(
                                Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment     = Alignment.CenterVertically
                            ) {
                                Text(tech,
                                    fontWeight = FontWeight.Medium,
                                    style      = MaterialTheme.typography.bodySmall)
                                Text(desc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            if (stack.last().first != tech) HorizontalDivider(thickness = 0.5.dp)
                        }
                    }
                }
            }

            // Enlaces
            item {
                ElevatedCard(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(8.dp)) {
                        Text("Enlaces",
                            fontWeight = FontWeight.SemiBold,
                            style      = MaterialTheme.typography.titleSmall,
                            color      = MaterialTheme.colorScheme.primary,
                            modifier   = Modifier.padding(8.dp))

                        ListItem(
                            headlineContent = { Text("Política de privacidad") },
                            leadingContent  = { Icon(Icons.Default.PrivacyTip, null) },
                            modifier        = Modifier.clickable {
                                context.startActivity(Intent(Intent.ACTION_VIEW,
                                    Uri.parse("https://ejemplo.com/privacidad")))
                            }
                        )
                        HorizontalDivider()
                        ListItem(
                            headlineContent = { Text("Términos y condiciones") },
                            leadingContent  = { Icon(Icons.Default.Description, null) },
                            modifier        = Modifier.clickable {
                                context.startActivity(Intent(Intent.ACTION_VIEW,
                                    Uri.parse("https://ejemplo.com/terminos")))
                            }
                        )
                        HorizontalDivider()
                        ListItem(
                            headlineContent = { Text("Valorar en Google Play") },
                            leadingContent  = { Icon(Icons.Default.Star, null,
                                tint = MaterialTheme.colorScheme.primary) },
                            modifier        = Modifier.clickable {
                                context.startActivity(Intent(Intent.ACTION_VIEW,
                                    Uri.parse("market://details?id=${context.packageName}")))
                            }
                        )
                        HorizontalDivider()
                        ListItem(
                            headlineContent = { Text("Reportar un problema") },
                            leadingContent  = { Icon(Icons.Default.BugReport, null) },
                            modifier        = Modifier.clickable {
                                val intent = Intent(Intent.ACTION_SENDTO).apply {
                                    data    = Uri.parse("mailto:soporte@ejemplo.com")
                                    putExtra(Intent.EXTRA_SUBJECT,
                                        "Bug report - TechDash $versionName")
                                }
                                context.startActivity(intent)
                            }
                        )
                    }
                }
            }

            item {
                Text(
                    "© ${java.util.Calendar.getInstance().get(java.util.Calendar.YEAR)} " +
                    "Rahi Ruilova · Todos los derechos reservados",
                    style    = MaterialTheme.typography.bodySmall,
                    color    = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun FilaInfo(etiqueta: String, valor: String) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically
    ) {
        Text(etiqueta,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(valor,
            style      = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.Medium)
    }
}
