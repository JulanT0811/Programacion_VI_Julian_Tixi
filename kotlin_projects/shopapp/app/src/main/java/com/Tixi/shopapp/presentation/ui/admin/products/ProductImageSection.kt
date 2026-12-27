package com.Tixi.shopapp.presentation.ui.admin.products

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.Tixi.shopapp.presentation.viewmodel.ProductImageViewModel
import com.Tixi.shopapp.theme.Accent
import com.Tixi.shopapp.theme.AccentOnDark
import com.Tixi.shopapp.theme.Surface2
import com.Tixi.shopapp.theme.TextPrimary
import com.Tixi.shopapp.theme.TextSecondary

@Composable
fun ProductImageSection(
    productId: Int,
    currentImageUrl: String?,
    isStaff: Boolean,
    onImageUpdated: () -> Unit,
    modifier: Modifier = Modifier,
    imageViewModel: ProductImageViewModel = hiltViewModel(),
) {
    val isUploading by imageViewModel.isUploading.collectAsState()
    val uploadResult by imageViewModel.uploadResult.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uploadResult) {
        uploadResult?.let { result ->
            result
                .onSuccess {
                    onImageUpdated()
                    snackbarHostState.showSnackbar("Imagen actualizada correctamente")
                }
                .onFailure { e ->
                    snackbarHostState.showSnackbar(
                        "Error al subir imagen: ${e.message ?: "desconocido"}",
                    )
                }
            imageViewModel.clearResult()
        }
    }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent(),
    ) { uri: Uri? ->
        uri?.let { imageViewModel.uploadImage(productId, it) }
    }

    Box(modifier = modifier) {
        if (!currentImageUrl.isNullOrBlank()) {
            SubcomposeAsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(currentImageUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = "Imagen del producto",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                loading = {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize(),
                    ) { CircularProgressIndicator(color = Accent) }
                },
                error = { ImagePlaceholder() },
            )
        } else {
            ImagePlaceholder()
        }

        AnimatedVisibility(
            visible = isUploading,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.fillMaxSize(),
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .background(androidx.compose.ui.graphics.Color.Black.copy(alpha = 0.55f)),
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = Accent)
                    Spacer(Modifier.height(8.dp))
                    Text("Subiendo imagen...", color = AccentOnDark)
                }
            }
        }

        if (isStaff && !isUploading) {
            FloatingActionButton(
                onClick = { launcher.launch("image/*") },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(12.dp)
                    .size(40.dp),
                shape = CircleShape,
                containerColor = Accent,
                contentColor = AccentOnDark,
            ) {
                Icon(
                    imageVector = Icons.Default.CameraAlt,
                    contentDescription = "Cambiar imagen",
                    modifier = Modifier.size(20.dp),
                )
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier.align(Alignment.BottomCenter),
        )
    }
}

@Composable
private fun ImagePlaceholder() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(Surface2, MaterialTheme.shapes.medium),
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = Icons.Default.BrokenImage,
                contentDescription = null,
                tint = TextSecondary,
                modifier = Modifier.size(44.dp),
            )
            Spacer(Modifier.height(4.dp))
            Text("Sin imagen", color = TextPrimary)
        }
    }
}
