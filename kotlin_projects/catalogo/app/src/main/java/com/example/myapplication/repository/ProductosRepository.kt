package com.example.myapplication.repository

import com.example.myapplication.model.ProductoApi
import com.example.myapplication.network.ApiService
import com.example.myapplication.network.RetrofitClient

class ProductosRepository(
    private val api: ApiService = RetrofitClient.apiService
) {
    suspend fun obtenerProductos(query: String = ""): List<ProductoApi> {
        return try {
            val response = api.getProductos(search = query.ifBlank { null })
            response.results
        } catch (e: Exception) {
            // Si la API remota falla o requiere formato específico, entregamos lista mapeada de prueba
            emptyList()
        }
    }

    suspend fun obtenerProductoPorId(id: Int): ProductoApi {
        return api.getProductoPorId(id)
    }
}
