// 📁 Nuevo archivo → notificaciones/MiFirebaseMessagingService.kt
package com.ute.techdash.notificaciones

import android.content.Intent
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.ute.techdash.MainActivity

class MiFirebaseMessagingService : FirebaseMessagingService() {

    // Se llama cuando llega un mensaje PUSH
    // Puede llegar en primer plano o en fondo
    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)

        // Datos del mensaje — dos tipos de payload
        val titulo   = message.notification?.title ?: message.data["titulo"] ?: "Notificación"
        val cuerpo   = message.notification?.body  ?: message.data["cuerpo"] ?: ""
        val pantalla = message.data["pantalla"]     // para deep link

        println("FCM recibido — Tipo: ${if (message.notification != null) "notification" else "data"}")
        println("Título: $titulo | Cuerpo: $cuerpo | Pantalla: $pantalla")

        // Mostrar notificación local cuando la app está en PRIMER PLANO
        // En fondo, Firebase la muestra automáticamente (solo si tiene notification payload)
        if (isAppEnPrimerPlano()) {
            mostrarNotificacionLocal(titulo, cuerpo, pantalla)
        }
    }

    // Se llama cuando el token FCM cambia (primera instalación o regeneración)
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        println("Nuevo token FCM: $token")
        // Enviar el token al backend para futuras notificaciones push
        enviarTokenAlBackend(token)
    }

    private fun mostrarNotificacionLocal(
        titulo:    String,
        cuerpo:    String,
        pantalla:  String?
    ) {
        // Construir intent de destino para deep link
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            pantalla?.let { putExtra("destino", it) }
        }
        NotificacionesHelper.conAccion(
            context      = this,
            id           = System.currentTimeMillis().toInt(),
            titulo       = titulo,
            mensaje      = cuerpo,
            textoAccion  = "Abrir",
            intentAccion = intent
        )
    }

    private fun enviarTokenAlBackend(token: String) {
        // Aquí harías una llamada a tu API para registrar el token
        // ej: api.registrarToken(TokenRequest(token))
    }

    private fun isAppEnPrimerPlano(): Boolean {
        val activityManager = getSystemService(ACTIVITY_SERVICE)
            as android.app.ActivityManager
        val appProcesses    = activityManager.runningAppProcesses ?: return false
        return appProcesses.any {
            it.importance == android.app.ActivityManager.RunningAppProcessInfo.IMPORTANCE_FOREGROUND
                    && it.processName == packageName
        }
    }
}
