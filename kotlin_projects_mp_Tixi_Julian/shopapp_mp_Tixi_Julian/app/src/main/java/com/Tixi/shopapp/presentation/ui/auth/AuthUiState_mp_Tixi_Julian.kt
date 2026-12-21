// presentation/ui/auth/AuthUiState.kt
package com.Tixi.shopapp.presentation.ui.auth

import com.Tixi.shopapp.domain.model.LoggedUser

sealed interface AuthUiState {
    data object Idle        : AuthUiState
    data object Loading     : AuthUiState
    data class  Success(val user: LoggedUser) : AuthUiState

    /**
     * `fieldErrors` viene de parseApiError(): permite pintar el mensaje del
     * backend junto al campo correspondiente (por ejemplo, "este usuario ya
     * existe" debajo de Usuario) en vez de solo en el banner general.
     */
    data class Error(
        val message: String,
        val fieldErrors: Map<String, List<String>> = emptyMap(),
    ) : AuthUiState
}
