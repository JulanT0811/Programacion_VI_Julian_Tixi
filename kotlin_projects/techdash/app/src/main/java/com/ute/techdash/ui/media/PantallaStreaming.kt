// 📁 Nuevo archivo → ui/media/PantallaStreaming.kt
package com.ute.techdash.ui.media

import com.ute.techdash.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.AssistChip
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaStreaming() {
    var modo by remember { mutableStateOf<ModoMedia>("video") }

    // Playlists de ejemplo
    val playlistAudio = remember {
        listOf(
            PistaAudio(
                id       = 1,
                titulo   = "Song 1",
                artista  = "SoundHelix",
                urlAudio = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"
            ),
            PistaAudio(
                id       = 2,
                titulo   = "Song 2",
                artista  = "SoundHelix",
                urlAudio = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3"
            ),
            PistaAudio(
                id       = 3,
                titulo   = "Song 3",
                artista  = "SoundHelix",
                urlAudio = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3"
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Streaming Media", fontWeight = FontWeight.Bold) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // Selector de modo
            TabRow(selectedTabIndex = if (modo == "video") 0 else 1) {
                Tab(
                    selected = modo == "video",
                    onClick  = { modo = "video" },
                    text     = { Text("Video") },
                    icon     = { Icon(Icons.Default.VideoLibrary, null) }
                )
                Tab(
                    selected = modo == "audio",
                    onClick  = { modo = "audio" },
                    text     = { Text("Audio") },
                    icon     = { Icon(Icons.Default.LibraryMusic, null) }
                )
            }

            when (modo) {
                "video" -> {
                    Column(modifier = Modifier.fillMaxSize()) {
                        // Reproductor de video
                        // Video guardado dentro de la app (res/raw) — carga al instante y sin internet
                        val context = LocalContext.current
                        ReproductorVideoUrl(
                            url      = "android.resource://${context.packageName}/${R.raw.video_ejemplo}",
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                        )

                        Spacer(Modifier.height(16.dp))

                        // Información del video
                        Column(Modifier.padding(16.dp)) {
                            Text("Video de ejemplo",
                                style      = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold)
                            Text("Archivo local MP4 · 640p · reproducido con ExoPlayer",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(Modifier.height(8.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                AssistChip(onClick = {}, label = { Text("640p") })
                                AssistChip(onClick = {}, label = { Text("Sin internet") })
                            }
                        }
                    }
                }

                "audio" -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        ReproductorAudio(
                            playlist = playlistAudio
                        )
                    }
                }
            }
        }
    }
}

// Alias de tipo para el modo de media
private typealias ModoMedia = String
