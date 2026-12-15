package com.example.myapplication.network

import com.example.myapplication.model.PaginatedResponse
import com.example.myapplication.model.ProductoApi
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("products")
    suspend fun getProductos(
        @Query("search") search: String? = null
    ): PaginatedResponse

    @GET("products/{id}")
    suspend fun getProductoPorId(
        @Path("id") id: Int
    ): ProductoApi
}
