// viewmodel/DetalleViewModel.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Producto
import com.example.myapplication.model.UiState
import com.example.myapplication.model.productosDeMuestra
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DetalleViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Producto>>(UiState.Loading)
    val uiState: StateFlow<UiState<Producto>> = _uiState.asStateFlow()

    fun cargarDetalle(productoId: Int) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            delay(500) // Simula consulta al inventario de soporte técnico
            val encontrado = productosDeMuestra.find { it.id == productoId }
            if (encontrado != null) {
                _uiState.value = UiState.Success(encontrado)
            } else {
                _uiState.value = UiState.Error("Equipo o servicio con ID $productoId no encontrado en soporte.")
            }
        }
    }
}
