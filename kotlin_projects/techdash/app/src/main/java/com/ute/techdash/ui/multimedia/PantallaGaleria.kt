package com.ute.techdash.ui.multimedia


import android.net.Uri
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight

// Pantalla para el menú: selector de galería + visor (imagen o video)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaGaleria() {
    var uriActual by remember { mutableStateOf<Uri?>(null) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Galería y videos", fontWeight = FontWeight.Bold) }) }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            SelectorGaleria(onImagenSeleccionada = { uriActual = it })
            uriActual?.let { VisorImagen(uri = it, modifier = Modifier.fillMaxWidth()) }
        }
    }
}
