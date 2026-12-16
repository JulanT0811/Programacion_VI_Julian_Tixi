package com.ute.techdash.ui.multimedia


import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

@Composable
fun VisorVideo(
    uri:      Uri,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    // ExoPlayer se crea una sola vez por cada video
    val reproductor = remember(uri) {
        ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(uri))
            prepare()
            playWhenReady = true
        }
    }

    // Liberar el reproductor al salir de la pantalla o al cambiar de video
    DisposableEffect(reproductor) {
        onDispose { reproductor.release() }
    }

    // PlayerView es una vista clásica de Android — se integra con AndroidView
    AndroidView(
        factory  = { ctx ->
            PlayerView(ctx).apply {
                player        = reproductor
                useController = true    // botones de play, pausa y barra de tiempo
            }
        },
        update   = { it.player = reproductor },
        modifier = modifier
    )
}
