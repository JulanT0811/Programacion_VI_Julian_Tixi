// E04_SwipeToDismiss_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ute.componentes.models.Contacto
import com.ute.componentes.models.contactosDeMuestra

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun E04_SwipeToDismissScreen() {
    var contactos         by remember { mutableStateOf(contactosDeMuestra) }
    var contactoAEliminar by remember { mutableStateOf<Contacto?>(null) }
    var mensajeSnack      by remember { mutableStateOf<String?>(null) }
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(mensajeSnack) {
        mensajeSnack?.let {
            snackbarHostState.showSnackbar(it)
            mensajeSnack = null
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Deslizar para Retirar (${contactos.size})", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        LazyColumn(
            modifier            = Modifier.padding(paddingValues).fillMaxSize(),
            contentPadding      = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(contactos, key = { it.id }) { contacto ->
                val dismissState = rememberSwipeToDismissBoxState(
                    confirmValueChange = { value ->
                        if (value == SwipeToDismissBoxValue.EndToStart) {
                            contactoAEliminar = contacto
                        }
                        false
                    }
                )

                SwipeToDismissBox(
                    state                       = dismissState,
                    enableDismissFromStartToEnd = false,
                    backgroundContent           = {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.errorContainer)
                                .padding(horizontal = 20.dp),
                            contentAlignment = Alignment.CenterEnd
                        ) {
                            Icon(
                                imageVector        = Icons.Default.Delete,
                                contentDescription = "Retirar técnico",
                                tint               = MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                ) {
                    TarjetaContacto(
                        contacto   = contacto,
                        onFavorito = {
                            contactos = contactos.map { c ->
                                if (c.id == contacto.id) c.copy(favorito = !c.favorito) else c
                            }
                        },
                        onLlamar   = { mensajeSnack = "📞 Contactando a ${contacto.nombre}..." }
                    )
                }
            }
        }
    }

    contactoAEliminar?.let { contacto ->
        AlertDialog(
            onDismissRequest = { contactoAEliminar = null },
            icon = {
                Icon(
                    Icons.Default.Warning,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error
                )
            },
            title = { Text("Retirar especialista") },
            text  = {
                Text(
                    "¿Seguro que quieres retirar a ${contacto.nombre} de la guardia de soporte? " +
                    "Esta acción no se puede deshacer."
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        contactos         = contactos.filter { it.id != contacto.id }
                        mensajeSnack      = "🗑 ${contacto.nombre} retirado de guardia"
                        contactoAEliminar = null
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.error
                    )
                ) { Text("Retirar") }
            },
            dismissButton = {
                OutlinedButton(onClick = { contactoAEliminar = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun E04_SwipeToDismissPreview() {
    MaterialTheme { E04_SwipeToDismissScreen() }
}
