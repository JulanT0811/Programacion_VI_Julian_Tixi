package com.Tixi.shopapp.presentation.ui.admin.categories

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.Tixi.shopapp.domain.model.Category
import com.Tixi.shopapp.domain.model.CategoryPayload
import com.Tixi.shopapp.presentation.components.ShopTextField
import com.Tixi.shopapp.presentation.viewmodel.CategoryFormState
import com.Tixi.shopapp.theme.Accent
import com.Tixi.shopapp.theme.AccentOnDark
import com.Tixi.shopapp.theme.Border
import com.Tixi.shopapp.theme.Error
import com.Tixi.shopapp.theme.Surface
import com.Tixi.shopapp.theme.Surface2
import com.Tixi.shopapp.theme.TextFaint
import com.Tixi.shopapp.theme.TextPrimary
import com.Tixi.shopapp.theme.TextSecondary

fun String.toSlug(): String = this
    .lowercase()
    .replace(Regex("[áàäâã]"), "a")
    .replace(Regex("[éèëê]"), "e")
    .replace(Regex("[íìïî]"), "i")
    .replace(Regex("[óòöôõ]"), "o")
    .replace(Regex("[úùüû]"), "u")
    .replace(Regex("[ñ]"), "n")
    .replace(Regex("[^a-z0-9\\s-]"), "")
    .trim()
    .replace(Regex("\\s+"), "-")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryFormSheet(
    initial: Category?,
    formState: CategoryFormState,
    onSave: (CategoryPayload) -> Unit,
    onDismiss: () -> Unit,
) {
    val isEdit = initial != null

    var name by remember { mutableStateOf(initial?.name ?: "") }
    var slug by remember { mutableStateOf(initial?.slug ?: "") }
    var description by remember { mutableStateOf(initial?.description ?: "") }
    var isActive by remember { mutableStateOf(initial?.isActive ?: true) }
    var slugEdited by remember { mutableStateOf(isEdit) }

    // Auto-generar slug desde el nombre si no se ha editado manualmente
    LaunchedEffect(name) {
        if (!slugEdited) slug = name.toSlug()
    }

    // Cerrar al éxito
    LaunchedEffect(formState) {
        if (formState is CategoryFormState.Success) onDismiss()
    }

    val isSaving = formState is CategoryFormState.Saving
    val nameError = name.isNotEmpty() && name.length < 2
    val slugError = slug.isNotEmpty() && !slug.matches(Regex("[a-z0-9-]+"))
    val canSave = name.length >= 2 && slug.isNotEmpty() && !nameError && !slugError && !isSaving

    ModalBottomSheet(
        onDismissRequest = { if (!isSaving) onDismiss() },
        containerColor = Surface,
        dragHandle = {
            Box(
                modifier = Modifier.padding(vertical = 12.dp),
                contentAlignment = Alignment.Center,
            ) {
                Surface(
                    modifier = Modifier.size(40.dp, 4.dp),
                    color = Border,
                    shape = MaterialTheme.shapes.extraSmall,
                ) {}
            }
        },
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
                .navigationBarsPadding(),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text(
                text = if (isEdit) "Editar: ${initial?.name}" else "Nueva categoría",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = TextPrimary,
            )

            if (formState is CategoryFormState.Error) {
                Surface(
                    color = Error.copy(alpha = 0.1f),
                    shape = MaterialTheme.shapes.small,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = formState.message,
                        color = Error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(12.dp),
                    )
                }
            }

            ShopTextField(
                value = name,
                onValueChange = { name = it },
                label = "Nombre *",
                placeholder = "ej. Electrónica",
                isError = nameError,
                errorMessage = "Mínimo 2 caracteres",
                enabled = !isSaving,
            )

            ShopTextField(
                value = slug,
                onValueChange = { slug = it; slugEdited = true },
                label = "Slug (URL) *",
                placeholder = "ej. electronica",
                isError = slugError,
                errorMessage = "Solo minúsculas, números y guiones",
                enabled = !isSaving,
            )
            Text(
                text = "URL: /catalog?category=$slug",
                style = MaterialTheme.typography.bodySmall,
                color = TextFaint,
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Descripción") },
                placeholder = { Text("Descripción opcional", color = TextFaint) },
                minLines = 3,
                maxLines = 5,
                enabled = !isSaving,
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Accent,
                    focusedLabelColor = Accent,
                    unfocusedBorderColor = Border,
                    unfocusedLabelColor = TextSecondary,
                ),
            )

            Surface(
                color = Surface2,
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            "Categoría activa",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.SemiBold,
                            color = TextPrimary,
                        )
                        Text(
                            "Visible en el catálogo público",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary,
                        )
                    }
                    Switch(
                        checked = isActive,
                        onCheckedChange = { isActive = it },
                        enabled = !isSaving,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = AccentOnDark,
                            checkedTrackColor = Accent,
                            uncheckedThumbColor = TextSecondary,
                            uncheckedTrackColor = Surface,
                            uncheckedBorderColor = Border,
                        ),
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = { if (!isSaving) onDismiss() },
                    enabled = !isSaving,
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = TextSecondary),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        brush = androidx.compose.ui.graphics.SolidColor(Border),
                    ),
                    shape = MaterialTheme.shapes.medium,
                ) {
                    Text("Cancelar")
                }
                Button(
                    onClick = {
                        onSave(CategoryPayload(name.trim(), slug.trim(), description.trim(), isActive))
                    },
                    enabled = canSave,
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Accent,
                        contentColor = AccentOnDark,
                        disabledContainerColor = Accent.copy(alpha = 0.4f),
                    ),
                    shape = MaterialTheme.shapes.medium,
                ) {
                    if (isSaving) {
                        CircularProgressIndicator(
                            color = AccentOnDark,
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                        )
                        Spacer(Modifier.width(8.dp))
                    }
                    Text(
                        if (isSaving) "Guardando..."
                        else if (isEdit) "Guardar cambios"
                        else "Crear categoría",
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}
