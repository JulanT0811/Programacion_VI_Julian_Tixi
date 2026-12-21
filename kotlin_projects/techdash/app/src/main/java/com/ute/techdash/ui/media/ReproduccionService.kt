// 📁 Nuevo archivo → ui/media/ReproduccionService.kt
package com.ute.techdash.ui.media

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaController
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.MoreExecutors

class ReproduccionService : MediaSessionService() {

    private var mediaSession: MediaSession? = null
    private lateinit var reproductor: ExoPlayer

    override fun onCreate() {
        super.onCreate()

        // Configurar atributos de audio — tipo MUSIC para ducking automático
        val atributosAudio = AudioAttributes.Builder()
            .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
            .setUsage(C.USAGE_MEDIA)
            .build()

        reproductor = ExoPlayer.Builder(this)
            .setAudioAttributes(atributosAudio, /* handleAudioFocus= */ true)
            .setHandleAudioBecomingNoisy(true)  // pausa al desconectar auriculares
            .build()

        // MediaSession vincula el reproductor con el sistema
        mediaSession = MediaSession.Builder(this, reproductor)
            .build()
    }

    // Retornar la sesión activa al cliente (la app)
    override fun onGetSession(
        controllerInfo: MediaSession.ControllerInfo
    ): MediaSession? = mediaSession

    override fun onDestroy() {
        mediaSession?.run {
            reproductor.release()
            release()
            mediaSession = null
        }
        super.onDestroy()
    }
}

// MediaController — conectar la UI al servicio
@Composable
fun rememberMediaController(): MediaController? {
    val context = LocalContext.current
    var controlador by remember { mutableStateOf<MediaController?>(null) }

    DisposableEffect(context) {
        val token = SessionToken(
            context,
            android.content.ComponentName(context, ReproduccionService::class.java)
        )

        val futuro = MediaController.Builder(context, token)
            .buildAsync()

        futuro.addListener(
            { controlador = futuro.get() },
            MoreExecutors.directExecutor()
        )

        onDispose {
            futuro.cancel(true)
            controlador?.release()
            controlador = null
        }
    }

    return controlador
}
