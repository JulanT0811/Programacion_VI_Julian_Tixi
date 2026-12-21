// presentation/ui/auth/RegisterScreen.kt
package com.Tixi.shopapp.presentation.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.Tixi.shopapp.presentation.components.*
import com.Tixi.shopapp.presentation.viewmodel.AuthViewModel
import com.Tixi.shopapp.theme.*

@Composable
fun RegisterScreen(
    onRegisterSuccess:  (isStaff: Boolean) -> Unit,
    onNavigateToLogin:  () -> Unit,
    viewModel: AuthViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    var username  by remember { mutableStateOf("") }
    var email     by remember { mutableStateOf("") }
    var password  by remember { mutableStateOf("") }
    var password2 by remember { mutableStateOf("") }

    // ValidaciÃ³n local
    val passwordMismatch = password.isNotEmpty() &&
                           password2.isNotEmpty() &&
                           password != password2

    LaunchedEffect(uiState) {
        if (uiState is AuthUiState.Success) {
            val user = (uiState as AuthUiState.Success).user
            onRegisterSuccess(user.isStaff)
        }
    }

    val isLoading = uiState is AuthUiState.Loading
    val errorMsg  = (uiState as? AuthUiState.Error)?.message

    // Errores que vienen del backend (parseApiError), se pinta cada uno bajo su campo.
    val fieldErrors = (uiState as? AuthUiState.Error)?.fieldErrors ?: emptyMap()
    val usernameBackendError = fieldErrors["username"]?.firstOrNull()
    val emailBackendError    = fieldErrors["email"]?.firstOrNull()
    val passwordBackendError = fieldErrors["password"]?.firstOrNull()
    val password2BackendError = fieldErrors["password2"]?.firstOrNull()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .padding(top = 60.dp, bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text       = "Soporte Técnico",
                fontSize   = 36.sp,
                fontWeight = FontWeight.Bold,
                color      = Accent,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text  = "Crea tu cuenta gratis",
                color = TextSecondary,
                style = MaterialTheme.typography.bodyMedium,
            )
            Spacer(Modifier.height(32.dp))

            Surface(
                shape          = MaterialTheme.shapes.large,
                color          = Surface,
                tonalElevation = 0.dp,
                modifier       = Modifier.fillMaxWidth(),
            ) {
                Column(modifier = Modifier.padding(24.dp)) {

                    if (errorMsg != null) {
                        Surface(
                            color  = Error.copy(alpha = 0.1f),
                            shape  = MaterialTheme.shapes.small,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text     = errorMsg,
                                color    = Error,
                                style    = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(12.dp),
                            )
                        }
                        Spacer(Modifier.height(16.dp))
                    }

                    ShopTextField(
                        value         = username,
                        onValueChange = { username = it; viewModel.clearError() },
                        label         = "Usuario",
                        placeholder   = "mÃ­nimo 3 caracteres",
                        enabled       = !isLoading,
                        isError       = usernameBackendError != null ||
                                        (username.isNotEmpty() && username.length < 3),
                        errorMessage  = usernameBackendError ?: "MÃ­nimo 3 caracteres",
                        imeAction     = ImeAction.Next,
                    )
                    Spacer(Modifier.height(14.dp))

                    ShopTextField(
                        value         = email,
                        onValueChange = { email = it; viewModel.clearError() },
                        label         = "Email",
                        placeholder   = "tu@email.com",
                        enabled       = !isLoading,
                        keyboardType  = KeyboardType.Email,
                        isError       = emailBackendError != null ||
                                        (email.isNotEmpty() && !email.contains("@")),
                        errorMessage  = emailBackendError ?: "Email invÃ¡lido",
                        imeAction     = ImeAction.Next,
                    )
                    Spacer(Modifier.height(14.dp))

                    ShopTextField(
                        value         = password,
                        onValueChange = { password = it; viewModel.clearError() },
                        label         = "ContraseÃ±a",
                        placeholder   = "mÃ­nimo 8 caracteres",
                        isPassword    = true,
                        enabled       = !isLoading,
                        keyboardType  = KeyboardType.Password,
                        isError       = passwordBackendError != null ||
                                        (password.isNotEmpty() && password.length < 8),
                        errorMessage  = passwordBackendError ?: "MÃ­nimo 8 caracteres",
                        imeAction     = ImeAction.Next,
                    )
                    Spacer(Modifier.height(14.dp))

                    ShopTextField(
                        value         = password2,
                        onValueChange = { password2 = it; viewModel.clearError() },
                        label         = "Confirmar contraseÃ±a",
                        placeholder   = "repite la contraseÃ±a",
                        isPassword    = true,
                        enabled       = !isLoading,
                        keyboardType  = KeyboardType.Password,
                        isError       = password2BackendError != null || passwordMismatch,
                        errorMessage  = password2BackendError ?: "Las contraseÃ±as no coinciden",
                        imeAction     = ImeAction.Done,
                    )
                    Spacer(Modifier.height(24.dp))

                    val canSubmit = username.length >= 3 &&
                                   email.contains("@") &&
                                   password.length >= 8 &&
                                   !passwordMismatch &&
                                   !isLoading

                    ShopButton(
                        text      = "Crear mi cuenta",
                        onClick   = { viewModel.register(username, email, password, password2) },
                        isLoading = isLoading,
                        enabled   = canSubmit,
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text  = "Â¿Ya tienes cuenta? ",
                    color = TextSecondary,
                    style = MaterialTheme.typography.bodyMedium,
                )
                TextButton(onClick = onNavigateToLogin) {
                    Text(
                        text       = "Inicia sesiÃ³n",
                        color      = Accent,
                        style      = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        }
    }
}

