// viewmodel/ProductosUiViewModel.kt — Sistema de Soporte Técnico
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

class ProductosUiViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Producto>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Producto>>> = _uiState.asStateFlow()

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    private var todosLosProductos: List<Producto> = emptyList()
    var simularError = false

    init {
        cargarProductos()
    }

    fun cargarProductos() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            delay(1000)
            if (simularError) {
                _uiState.value = UiState.Error("Error de conexión al consultar el inventario de soporte técnico.")
            } else {
                todosLosProductos = productosDeMuestra
                aplicarFiltro()
            }
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        if (_uiState.value is UiState.Success) {
            aplicarFiltro()
        }
    }

    private fun aplicarFiltro() {
        val query = _busqueda.value
        val filtrados = if (query.isBlank()) {
            todosLosProductos
        } else {
            todosLosProductos.filter {
                it.nombre.contains(query, ignoreCase = true) ||
                it.categoria.contains(query, ignoreCase = true)
            }
        }
        _uiState.value = UiState.Success(filtrados)
    }

    fun toggleSimularError() {
        simularError = !simularError
        cargarProductos()
    }
}
