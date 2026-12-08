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
                    // Fallback con datos de demostración si la API está offline
                    val demoList = listOf(
                        ProductoApi(1, "Smartphone Pro Max", "smartphone-pro", "999.99", 25, true, "https://via.placeholder.com/150", "Electrónica"),
                        ProductoApi(2, "Laptop UltraSlim 15\"", "laptop-ultraslim", "1299.50", 10, true, "https://via.placeholder.com/150", "Computación"),
                        ProductoApi(3, "Smartwatch Sport", "smartwatch-sport", "199.99", 50, true, "https://via.placeholder.com/150", "Wearables"),
                        ProductoApi(4, "Auriculares Noise Cancelling", "auriculares-nc", "249.00", 15, true, "https://via.placeholder.com/150", "Audio")
                    )
                    val filtrados = if (_busqueda.value.isBlank()) demoList else demoList.filter {
                        it.name.contains(_busqueda.value, ignoreCase = true) || it.category_name.contains(_busqueda.value, ignoreCase = true)
                    }
                    _uiState.value = UiState.Success(filtrados)
                } else {
                    _uiState.value = UiState.Success(resultado)
                }
            } catch (e: Exception) {
                _uiState.value = UiState.Error("No se pudo conectar a la API: ${e.localizedMessage ?: "Error desconocido"}")
            }
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        cargarProductos()
    }
}
