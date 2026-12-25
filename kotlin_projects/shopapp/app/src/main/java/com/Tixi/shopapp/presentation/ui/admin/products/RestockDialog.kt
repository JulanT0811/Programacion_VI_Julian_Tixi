package com.Tixi.shopapp.presentation.ui.admin.products

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.Tixi.shopapp.domain.model.Product
import com.Tixi.shopapp.presentation.components.ShopTextField
import com.Tixi.shopapp.theme.Accent
import com.Tixi.shopapp.theme.AccentOnDark
import com.Tixi.shopapp.theme.Error
import com.Tixi.shopapp.theme.Surface
import com.Tixi.shopapp.theme.Success
import com.Tixi.shopapp.theme.TextPrimary
import com.Tixi.shopapp.theme.TextSecondary

@Composable
fun RestockDialog(
    product: Product,
    onRestock: (Int) -> Unit,
    onDismiss: () -> Unit,
) {
    var qty by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var feedback by remember { mutableStateOf<String?>(null) }

    val qtyVal = qty.toIntOrNull()
    val qtyError = qty.isNotEmpty() && (qtyVal == null || qtyVal <= 0)
    val canRestock = qtyVal != null && qtyVal > 0 && !isLoading

    AlertDialog(
        onDismissRequest = { if (!isLoading) onDismiss() },
        containerColor = Surface,
        shape = MaterialTheme.shapes.large,
        title = {
            Column {
                Text(
                    "Restock: ${product.name}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    "Stock actual: ${product.stock} unidades",
                    style = MaterialTheme.typography.bodySmall,
                    color = if (product.stock == 0) Error else TextSecondary,
                )
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ShopTextField(
                    value = qty,
                    onValueChange = { qty = it; feedback = null },
                    label = "Cantidad a añadir *",
                    placeholder = "ej. 50",
                    isError = qtyError,
                    errorMessage = "Debe ser mayor que 0",
                    enabled = !isLoading,
                    keyboardType = KeyboardType.Number,
                )
                if (qtyVal != null && qtyVal > 0) {
                    Text(
                        "Nuevo stock: ${product.stock + qtyVal} unidades",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                    )
                }
                feedback?.let {
                    Text(
                        it,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (it.startsWith("Error")) Error else Success,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { isLoading = true; onRestock(qtyVal!!) },
                enabled = canRestock,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Accent,
                    contentColor = AccentOnDark,
                    disabledContainerColor = Accent.copy(alpha = 0.4f),
                ),
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = AccentOnDark,
                        modifier = Modifier.size(14.dp),
                        strokeWidth = 2.dp,
                    )
                    Spacer(Modifier.width(6.dp))
                }
                Text(if (isLoading) "Guardando..." else "Añadir stock", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = { if (!isLoading) onDismiss() }) {
                Text("Cancelar", color = TextSecondary)
            }
        },
    )
}
