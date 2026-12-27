package com.Tixi.shopapp.presentation.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Tixi.shopapp.domain.model.User
import com.Tixi.shopapp.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileUiState(
    val profile: User? = null,
    val isLoading: Boolean = false,
    val isUploading: Boolean = false,
    val error: String? = null,
    val avatarUrl: String? = null,
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val repository: UserRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileUiState())
    val state: StateFlow<ProfileUiState> = _state.asStateFlow()

    private val _snackbar = MutableSharedFlow<String>(extraBufferCapacity = 1)
    val snackbar: SharedFlow<String> = _snackbar.asSharedFlow()

    init {
        loadProfile()
    }

    fun loadProfile() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            repository.getProfile()
                .onSuccess { profile ->
                    _state.update {
                        it.copy(
                            profile = profile,
                            avatarUrl = profile.avatarUrl,
                            isLoading = false,
                        )
                    }
                }
                .onFailure { e ->
                    _state.update { it.copy(isLoading = false, error = e.message ?: "Error al cargar el perfil") }
                }
        }
    }

    fun uploadAvatar(uri: Uri) {
        if (_state.value.isUploading) return
        viewModelScope.launch {
            _state.update { it.copy(isUploading = true) }
            repository.uploadAvatar(uri)
                .onSuccess { url ->
                    _state.update { it.copy(isUploading = false, avatarUrl = url) }
                    _snackbar.tryEmit("Avatar actualizado correctamente")
                }
                .onFailure { e ->
                    _state.update { it.copy(isUploading = false) }
                    _snackbar.tryEmit("Error al subir el avatar: ${e.message ?: "desconocido"}")
                }
        }
    }
}
