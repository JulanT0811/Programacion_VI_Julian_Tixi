// viewmodel/ProductosViewModel.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.example.myapplication.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Producto
import com.example.myapplication.model.productosDeMuestra
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductosViewModel : ViewModel() {

    private val _productos = MutableStateFlow<List<Producto>>(emptyList())
    val productos: StateFlow<List<Producto>> = _productos.asStateFlow()

    private val _busqueda = MutableStateFlow("")
    val busqueda: StateFlow<String> = _busqueda.asStateFlow()

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando.asStateFlow()

    private var todosLosProductos: List<Producto> = emptyList()

    init {
        cargarProductos()
    }

    private fun cargarProductos() {
        viewModelScope.launch {
            _cargando.value = true
            delay(800)
            todosLosProductos = productosDeMuestra
            _productos.value = todosLosProductos
            _cargando.value = false
        }
    }

    fun actualizarBusqueda(query: String) {
        _busqueda.value = query
        _productos.value = if (query.isBlank()) {
            todosLosProductos
        } else {
            todosLosProductos.filter {
                it.nombre.contains(query, ignoreCase = true) ||
                it.categoria.contains(query, ignoreCase = true)
            }
        }
    }

    fun recargar() {
        cargarProductos()
    }
}
