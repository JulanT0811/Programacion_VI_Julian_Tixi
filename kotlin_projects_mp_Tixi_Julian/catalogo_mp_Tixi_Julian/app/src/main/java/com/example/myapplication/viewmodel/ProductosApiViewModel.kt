// viewmodel/ProductosApiViewModel.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.ProductoApi
import com.example.myapplication.model.UiState
import com.example.myapplication.repository.ProductosRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductosApiViewModel(
    private val repository: ProductosRepository = ProductosRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<ProductoApi>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<ProductoApi>>> = _uiState.asStateFlow()

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    init {
        cargarProductos()
    }

    fun cargarProductos() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val resultado = repository.obtenerProductos(_busqueda.value)
                if (resultado.isEmpty()) {
                    // Fallback con equipos de demostración de Soporte Técnico si la API está offline
                    val demoList = listOf(
                        ProductoApi(1, "Firewall Fortinet FortiGate 60F", "fortigate-60f", "899.99", 6, true, "https://via.placeholder.com/150", "Seguridad Perimetral"),
                        ProductoApi(2, "Estación Diagnóstico HelpDesk Pro", "estacion-helpdesk", "1299.50", 4, true, "https://via.placeholder.com/150", "Equipos de Soporte"),
                        ProductoApi(3, "Kit Herramientas Redes RJ45", "kit-redes-rj45", "79.99", 22, true, "https://via.placeholder.com/150", "Herramientas Técnicas"),
                        ProductoApi(4, "Servidor Rack Dell PowerEdge T150", "dell-poweredge-t150", "1649.00", 3, true, "https://via.placeholder.com/150", "Servidores e Infraestructura")
                    )
                    val filtrados = if (_busqueda.value.isBlank()) demoList else demoList.filter {
                        it.name.contains(_busqueda.value, ignoreCase = true) || it.category_name.contains(_busqueda.value, ignoreCase = true)
                    }
                    _uiState.value = UiState.Success(filtrados)
                } else {
                    _uiState.value = UiState.Success(resultado)
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error("No se pudo conectar al servidor de soporte: ${e.localizedMessage ?: "Error desconocido"}")
            }
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        cargarProductos()
    }
}
