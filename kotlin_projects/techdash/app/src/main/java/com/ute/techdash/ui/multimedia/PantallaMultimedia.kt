package com.ute.techdash.ui.multimedia

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.PermMedia
import androidx.compose.material.icons.filled.Photo
import androidx.compose.material.icons.filled.PhotoLibrary
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.ute.techdash.R
import com.ute.techdash.ui.utils.PermisosHelper

// ItemMedia para representar imágenes y videos con título y descripción de contenido
sealed class ItemMedia {
    abstract val uri: Uri
    abstract val titulo: String
    abstract val descripcion: String

    data class Imagen(
        override val uri: Uri,
        override val titulo: String = "Fotografía de Galería",
        override val descripcion: String = "Imagen seleccionada desde los archivos locales del dispositivo."
    ) : ItemMedia()

    data class Video(
        override val uri: Uri,
        override val titulo: String = "Naturaleza en Flor (Video HD)",
        override val descripcion: String = "Video educativo en alta definición que muestra la apertura y detalle macro de una flor silvestre al sol. Reproducido en bucle continuo con Media3 ExoPlayer."
    ) : ItemMedia()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaMultimedia(onBackClick: (() -> Unit)? = null) {
    val context = LocalContext.current

    // Video local integrado en res/raw/sample_video.mp4 para reproducción instantánea y 100% offline
    val videoEjemploUri = remember(context) {
        Uri.parse("android.resource://${context.packageName}/${R.raw.sample_video}")
    }

    var mostrarCamara   by remember { mutableStateOf(false) }
    var mediaSeleccionado by remember { mutableStateOf<ItemMedia?>(ItemMedia.Video(videoEjemploUri)) }
    var galeriaItems    by remember { mutableStateOf<List<ItemMedia>>(listOf(ItemMedia.Video(videoEjemploUri))) }

    // Permisos necesarios
    var permisoCamara by remember {
        mutableStateOf(
            PermisosHelper.tienePermiso(context, android.Manifest.permission.CAMERA)
        )
    }
    val launcherPermisoCamara = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { permisoCamara = it }

    // PhotoPicker — imágenes
    val launcherImagen = rememberLauncherForActivityResult(
        ActivityResultContracts.PickMultipleVisualMedia(maxItems = 10)
    ) { uris ->
        if (uris.isNotEmpty()) {
            val nuevasImagenes = uris.map { ItemMedia.Imagen(it) }
            galeriaItems = galeriaItems + nuevasImagenes
            mediaSeleccionado = nuevasImagenes.last()
        }
    }

    // PhotoPicker — videos
    val launcherVideo = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        uri?.let {
            val nuevoVideo = ItemMedia.Video(
                uri = it,
                titulo = "Video Personal",
                descripcion = "Video seleccionado de la galería local del dispositivo."
            )
            galeriaItems = galeriaItems + nuevoVideo
            mediaSeleccionado = nuevoVideo
        }
    }

    // Si se está mostrando la cámara, ocupa toda la pantalla
    if (mostrarCamara) {
        PantallaCamara(
            onFotoTomada = { uri ->
                val fotoTomada = ItemMedia.Imagen(
                    uri = uri,
                    titulo = "Captura de Cámara",
                    descripcion = "Fotografía capturada con la cámara del dispositivo."
                )
                galeriaItems    = galeriaItems + fotoTomada
                mediaSeleccionado = fotoTomada
                mostrarCamara   = false
            },
            onCerrar = { mostrarCamara = false }
        )
        return
    }

    // Vista principal
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Multimedia", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    if (onBackClick != null) {
                        IconButton(onClick = onBackClick) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            // Botones de acción
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Cámara
                Button(
                    onClick = {
                        if (permisoCamara) mostrarCamara = true
                        else launcherPermisoCamara.launch(
                            android.Manifest.permission.CAMERA
                        )
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.CameraAlt, null)
                    Spacer(Modifier.width(4.dp))
                    Text("Cámara")
                }

                // Galería imágenes
                OutlinedButton(
                    onClick  = {
                        launcherImagen.launch(
                            PickVisualMediaRequest(
                                ActivityResultContracts.PickVisualMedia.ImageOnly
                            )
                        )
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.PhotoLibrary, null)
                    Spacer(Modifier.width(4.dp))
                    Text("Galería")
                }

                // Video
                OutlinedButton(
                    onClick  = {
                        launcherVideo.launch(
                            PickVisualMediaRequest(
                                ActivityResultContracts.PickVisualMedia.VideoOnly
                            )
                        )
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(Icons.Default.VideoLibrary, null)
                    Spacer(Modifier.width(4.dp))
                    Text("Video")
                }
            }

            // Visor del item seleccionado + Ficha descriptiva en la parte inferior
            AnimatedVisibility(visible = mediaSeleccionado != null) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(220.dp)
                            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                    ) {
                        when (val item = mediaSeleccionado) {
                            is ItemMedia.Imagen -> VisorImagen(
                                uri      = item.uri,
                                modifier = Modifier.fillMaxSize()
                            )
                            is ItemMedia.Video  -> ReproductorVideo(
                                uri      = item.uri,
                                modifier = Modifier.fillMaxSize()
                            )
                            null -> {}
                        }

                        // Botón cerrar visor
                        IconButton(
                            onClick  = { mediaSeleccionado = null },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(6.dp)
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(Color.Black.copy(alpha = 0.5f))
                        ) {
                            Icon(Icons.Default.Close, "Cerrar", tint = Color.White, modifier = Modifier.size(18.dp))
                        }
                    }

                    // Ficha informativa de lo que trata el video/imagen justo en la parte de abajo
                    mediaSeleccionado?.let { item ->
                        ElevatedCard(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        if (item is ItemMedia.Video) Icons.Default.Movie else Icons.Default.Photo,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = item.titulo,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = item.descripcion,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // Grid de miniaturas
            if (galeriaItems.isEmpty()) {
                Box(
                    modifier         = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.PermMedia,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint     = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Toma una foto o selecciona de la galería",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns         = GridCells.Fixed(3),
                    modifier        = Modifier.fillMaxSize(),
                    contentPadding  = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                    verticalArrangement   = Arrangement.spacedBy(4.dp)
                ) {
                    items(galeriaItems) { item ->
                        Box(
                            modifier = Modifier
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { mediaSeleccionado = item }
                        ) {
                            when (item) {
                                is ItemMedia.Imagen -> AsyncImage(
                                    model              = item.uri,
                                    contentDescription = null,
                                    contentScale       = ContentScale.Crop,
                                    modifier           = Modifier.fillMaxSize()
                                )
                                is ItemMedia.Video  -> {
                                    Box(
                                        Modifier
                                            .fillMaxSize()
                                            .background(Color.Black),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            Icons.Default.PlayCircle,
                                            contentDescription = "Video",
                                            tint     = Color.White,
                                            modifier = Modifier.size(40.dp)
                                        )
                                    }
                                }
                            }

                            // Indicador de seleccionado
                            if (mediaSeleccionado == item) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .border(
                                            3.dp,
                                            MaterialTheme.colorScheme.primary,
                                            RoundedCornerShape(8.dp)
                                        )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@androidx.compose.ui.tooling.preview.Preview(showBackground = true)
@Composable
private fun PantallaMultimediaPreview() {
    com.ute.techdash.ui.theme.TechDashTheme {
        PantallaMultimedia()
    }
}