// E02_Perfil_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun E02_PerfilScreen() {
    var nombre       by remember { mutableStateOf("") }
    var bio          by remember { mutableStateOf("") }
    var website      by remember { mutableStateOf("") }
    var mensajeSnack by remember { mutableStateOf<String?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(mensajeSnack) {
        mensajeSnack?.let {
            snackbarHostState.showSnackbar(it)
            mensajeSnack = null
        }
    }

    val nombreValido  = nombre.trim().length >= 2
    val bioValida     = bio.trim().isNotEmpty()
    val websiteValido = website.startsWith("https://") && website.length > "https://".length
    val formValido    = nombreValido && bioValida && websiteValido

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Perfil Técnico HelpDesk", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Ficha del Especialista de Soporte",
                style      = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            OutlinedTextField(
                value           = nombre,
                onValueChange   = { nombre = it },
                label           = { Text("Nombre del técnico") },
                leadingIcon     = { Icon(Icons.Default.Person, contentDescription = null) },
                isError         = nombre.isNotEmpty() && !nombreValido,
                supportingText  = {
                    if (nombre.isNotEmpty() && !nombreValido) {
                        Text("Mínimo 2 caracteres", color = MaterialTheme.colorScheme.error)
                    }
                },
                singleLine      = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                modifier        = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value          = bio,
                onValueChange  = { bio = it },
                label          = { Text("Especialidades y certificaciones") },
                placeholder    = { Text("Ej: Redes Cisco, Linux, Soporte Hardware L2...") },
                maxLines       = 4,
                minLines       = 3,
                isError        = bio.isNotEmpty() && !bioValida,
                modifier       = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value           = website,
                onValueChange   = { website = it },
                label           = { Text("Portal de Mesa de Ayuda") },
                placeholder     = { Text("https://soporte.empresa.ec") },
                leadingIcon     = { Icon(Icons.Default.Language, contentDescription = null) },
                isError         = website.isNotEmpty() && !websiteValido,
                supportingText  = {
                    if (website.isNotEmpty() && !websiteValido) {
                        Text(
                            "Debe comenzar con https://",
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                },
                singleLine      = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Uri,
                    imeAction    = ImeAction.Done
                ),
                modifier        = Modifier.fillMaxWidth()
            )

            Button(
                onClick  = { mensajeSnack = "✅ Ficha técnica actualizada correctamente" },
                enabled  = formValido,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar Ficha Técnica")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun E02_PerfilPreview() {
    MaterialTheme { E02_PerfilScreen() }
}
