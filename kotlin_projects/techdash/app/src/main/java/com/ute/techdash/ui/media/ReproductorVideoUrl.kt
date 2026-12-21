// 📁 Nuevo archivo → ui/media/ReproductorVideoUrl.kt
package com.ute.techdash.ui.media

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Forward10
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Replay10
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.compose.PlayerSurface
import androidx.media3.ui.compose.SURFACE_TYPE_SURFACE_VIEW

// URLs de ejemplo para pruebas (fuentes públicas y gratuitas)
object MediaEjemplos {
    // Video MP4 directo
    const val VIDEO_MP4   =
        "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"

    // Video HLS (streaming adaptativo)
    const val VIDEO_HLS   =
        "https://demo.unified-streaming.com/k8s/features/stable/video/tears-of-steel/tears-of-steel.iss/.m3u8"

    // Audio MP3 directo
    const val AUDIO_MP3   =
        "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3"

    // Radio online (stream continuo)
    const val RADIO_STREAM =
        "https://stream.live.vc.bbcmedia.co.uk/bbc_world_service"
}

@Composable
fun ReproductorVideoUrl(
    url:      String,
    modifier: Modifier = Modifier
) {
    val context        = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    // El reproductor se recrea si cambia la URL
    val reproductor = remember(url) {
        ExoPlayer.Builder(context).build().apply {
            val item = MediaItem.Builder()
                .setUri(url)
                .setMediaMetadata(
                    MediaMetadata.Builder()
                        .setTitle("Video en streaming")
                        .build()
                )
                .build()
            setMediaItem(item)
            prepare()
            playWhenReady = true
        }
    }

    // Pausar/reanudar con el ciclo de vida
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_RESUME -> reproductor.play()
                Lifecycle.Event.ON_PAUSE  -> reproductor.pause()
                else -> {}
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            reproductor.release()
        }
    }

    Box(modifier = modifier.background(Color.Black)) {
        PlayerSurface(
            player      = reproductor,
            surfaceType = SURFACE_TYPE_SURFACE_VIEW,
            modifier    = Modifier.fillMaxSize()
        )
        ControlesReproductor(reproductor = reproductor)
    }
}

@Composable
fun ControlesReproductor(reproductor: Player) {
    var reproduciendo by remember { mutableStateOf(reproductor.isPlaying) }
    var progreso      by remember { mutableFloatStateOf(0f) }
    var buffering     by remember { mutableStateOf(false) }
    var duracion      by remember { mutableLongStateOf(0L) }
    var visible       by remember { mutableStateOf(true) }

    // Ocultar controles automáticamente tras 3 segundos de inactividad
    LaunchedEffect(visible) {
        if (visible) {
            kotlinx.coroutines.delay(3_000)
            visible = false
        }
    }

    // Actualizar estado del reproductor
    LaunchedEffect(reproductor) {
        while (true) {
            reproduciendo = reproductor.isPlaying
            buffering     = reproductor.playbackState == Player.STATE_BUFFERING
            duracion      = reproductor.duration.coerceAtLeast(0)
            progreso      = if (duracion > 0)
                reproductor.currentPosition.toFloat() / duracion else 0f
            kotlinx.coroutines.delay(500)
        }
    }

    // Listener para detectar eventos del reproductor
    DisposableEffect(reproductor) {
        val listener = object : Player.Listener {
            override fun onPlaybackStateChanged(state: Int) {
                buffering = state == Player.STATE_BUFFERING
            }
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                reproduciendo = isPlaying
            }
        }
        reproductor.addListener(listener)
        onDispose { reproductor.removeListener(listener) }
    }

    // Capa de controles — tap para mostrar/ocultar
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable { visible = !visible }
    ) {
        // Spinner de buffering
        if (buffering) {
            CircularProgressIndicator(
                color    = Color.White,
                modifier = Modifier.align(Alignment.Center).size(48.dp)
            )
        }

        // Controles visibles
        AnimatedVisibility(
            visible = visible,
            enter   = fadeIn(),
            exit    = fadeOut(),
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        brush = androidx.compose.ui.graphics.Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f))
                        )
                    )
                    .padding(16.dp)
            ) {
                // Barra de progreso interactiva
                Slider(
                    value         = progreso,
                    onValueChange = { valor ->
                        reproductor.seekTo((valor * duracion).toLong())
                    },
                    colors   = SliderDefaults.colors(
                        thumbColor       = Color.White,
                        activeTrackColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    // Tiempo
                    Text(
                        "${formatearTiempo(reproductor.currentPosition)} / ${formatearTiempo(duracion)}",
                        color = Color.White,
                        style = MaterialTheme.typography.labelSmall
                    )

                    // Botones centrales
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        IconButton(onClick = {
                            reproductor.seekTo(
                                (reproductor.currentPosition - 10_000).coerceAtLeast(0)
                            )
                        }) {
                            Icon(Icons.Default.Replay10, null,
                                tint = Color.White, modifier = Modifier.size(28.dp))
                        }

                        IconButton(
                            onClick  = {
                                if (reproductor.isPlaying) reproductor.pause()
                                else reproductor.play()
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(Color.White.copy(alpha = 0.2f))
                        ) {
                            Icon(
                                if (reproduciendo) Icons.Default.Pause
                                else               Icons.Default.PlayArrow,
                                null,
                                tint     = Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                        }

                        IconButton(onClick = {
                            reproductor.seekTo(
                                (reproductor.currentPosition + 10_000)
                                    .coerceAtMost(duracion)
                            )
                        }) {
                            Icon(Icons.Default.Forward10, null,
                                tint = Color.White, modifier = Modifier.size(28.dp))
                        }
                    }

                    // Silenciar
                    IconButton(onClick = {
                        reproductor.volume = if (reproductor.volume > 0f) 0f else 1f
                    }) {
                        Icon(
                            if (reproductor.volume > 0f) Icons.Default.VolumeUp
                            else Icons.Default.VolumeOff,
                            null, tint = Color.White
                        )
                    }
                }
            }
        }
    }
}

fun formatearTiempo(ms: Long): String {
    if (ms <= 0L) return "0:00"
    val seg  = (ms / 1000) % 60
    val min  = (ms / 1000) / 60
    val hora = min / 60
    return if (hora > 0) "%d:%02d:%02d".format(hora, min % 60, seg)
    else                 "%d:%02d".format(min, seg)
}

// Manejo de errores en streaming
@Composable
fun ReproductorConManejadorErrores(url: String) {
    val context = LocalContext.current
    var estadoError by remember { mutableStateOf<String?>(null) }
    var intentos    by remember { mutableIntStateOf(0) }

    val reproductor = remember(url, intentos) {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(url))
            prepare()
            playWhenReady = true
        }
    }

    DisposableEffect(reproductor) {
        val listener = object : Player.Listener {
            override fun onPlayerError(error: androidx.media3.common.PlaybackException) {
                estadoError = when (error.errorCode) {
                    androidx.media3.common.PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED ->
                        "Sin conexión a internet"
                    androidx.media3.common.PlaybackException.ERROR_CODE_IO_FILE_NOT_FOUND ->
                        "Archivo no encontrado"
                    androidx.media3.common.PlaybackException.ERROR_CODE_TIMEOUT ->
                        "Tiempo de espera agotado"
                    else ->
                        "Error de reproducción: ${error.message}"
                }
            }
        }
        reproductor.addListener(listener)
        onDispose {
            reproductor.removeListener(listener)
            reproductor.release()
        }
    }

    if (estadoError != null) {
        Column(
            Modifier.fillMaxWidth().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(Icons.Default.ErrorOutline, null,
                modifier = Modifier.size(48.dp),
                tint     = MaterialTheme.colorScheme.error)
            Text(estadoError!!, color = MaterialTheme.colorScheme.error)
            Button(onClick = {
                estadoError = null
                intentos++   // fuerza la recreación del reproductor vía remember(url, intentos)
            }) {
                Icon(Icons.Default.Refresh, null)
                Spacer(Modifier.width(4.dp))
                Text("Reintentar")
            }
        }
    } else {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 9f)
        ) {
            PlayerSurface(
                player      = reproductor,
                surfaceType = SURFACE_TYPE_SURFACE_VIEW,
                modifier    = Modifier.fillMaxSize()
            )
            ControlesReproductor(reproductor)
        }
    }
}
