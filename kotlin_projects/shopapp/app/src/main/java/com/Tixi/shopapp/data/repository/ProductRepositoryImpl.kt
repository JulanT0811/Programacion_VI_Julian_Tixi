// data/repository/ProductRepositoryImpl.kt
package com.Tixi.shopapp.data.repository

import android.content.Context
import android.net.Uri
import com.Tixi.shopapp.data.remote.api.ProductApi
import com.Tixi.shopapp.data.remote.dto.RestockRequestDto
import com.Tixi.shopapp.data.remote.dto.toDomain
import com.Tixi.shopapp.data.remote.dto.toRequest
import com.Tixi.shopapp.data.remote.parseApiError
import com.Tixi.shopapp.data.remote.resolveMediaUrl
import com.Tixi.shopapp.domain.model.Product
import com.Tixi.shopapp.domain.model.ProductFilters
import com.Tixi.shopapp.domain.model.ProductPayload
import com.Tixi.shopapp.domain.repository.ProductRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepositoryImpl @Inject constructor(
    private val api: ProductApi,
    @ApplicationContext private val context: Context,
) : ProductRepository {

    override suspend fun getProducts(filters: ProductFilters): Result<Pair<List<Product>, Int>> =
        runCatching {
            val params = buildMap<String, String> {
                filters.search?.let   { put("search",    it) }
                filters.category?.let { put("category",  it.toString()) }
                filters.priceMin?.let { put("price_min", it.toString()) }
                filters.priceMax?.let { put("price_max", it.toString()) }
                filters.stockMin?.let { put("stock_min", it.toString()) }
                filters.isActive?.let { put("is_active", it.toString()) }
                filters.ordering?.let { put("ordering",  it) }
                put("page",      filters.page.toString())
                put("page_size", filters.pageSize.toString())
            }
            val response = api.getProducts(params)
            if (response.isSuccessful) {
                val body = response.body()!!
                Pair(body.results.map { it.toDomain() }, body.count)
            } else throw parseApiError(response.code(), response.errorBody())
        }

    override suspend fun getProduct(id: Int): Result<Product> = runCatching {
        val response = api.getProduct(id)
        if (response.isSuccessful) response.body()!!.toDomain()
        else throw parseApiError(response.code(), response.errorBody())
    }

    override suspend fun createProduct(payload: ProductPayload): Result<Product> = runCatching {
        val response = api.createProduct(payload.toRequest())
        if (response.isSuccessful) response.body()!!.toDomain()
        else throw parseApiError(response.code(), response.errorBody())
    }

    override suspend fun updateProduct(id: Int, payload: ProductPayload): Result<Product> =
        runCatching {
            val response = api.updateProduct(id, payload.toRequest())
            if (response.isSuccessful) response.body()!!.toDomain()
            else throw parseApiError(response.code(), response.errorBody())
        }

    override suspend fun deleteProduct(id: Int): Result<Unit> = runCatching {
        val response = api.deleteProduct(id)
        if (!response.isSuccessful) throw parseApiError(response.code(), response.errorBody())
    }

    override suspend fun restock(id: Int, quantity: Int): Result<Int> = runCatching {
        val response = api.restock(id, RestockRequestDto(quantity))
        if (response.isSuccessful) response.body()!!.newStock
        else throw parseApiError(response.code(), response.errorBody())
    }

    override suspend fun getStats(): Result<Map<String, Any>> = runCatching {
        val response = api.getStats()
        if (response.isSuccessful) {
            val s = response.body()!!
            mapOf(
                "total_active"   to s.totalActive,
                "total_inactive" to s.totalInactive,
                "avg_price"      to (s.avgPrice ?: 0.0),
                "total_stock"    to (s.totalStock ?: 0),
                "out_of_stock"   to s.outOfStock,
            )
        } else throw parseApiError(response.code(), response.errorBody())
    }

    override suspend fun uploadProductImage(id: Int, uri: Uri): Result<String> = runCatching {
        val part = uri.toMultipart(context, fieldName = "image")
        val response = api.uploadProductImage(id, part)
        if (response.isSuccessful) {
            resolveMediaUrl(response.body()?.imageUrl)
                ?: error("El servidor no devolvió una URL de imagen")
        } else throw parseApiError(response.code(), response.errorBody())
    }
}

/**
 * Convierte una URI de la galería en un [MultipartBody.Part] listo para Retrofit.
 * Detecta el MIME type real del archivo; si no puede determinarlo usa image/jpeg.
 * Visibilidad internal para reutilizarlo desde [UserRepositoryImpl].
 */
internal fun Uri.toMultipart(context: Context, fieldName: String): MultipartBody.Part {
    val resolver = context.contentResolver
    val mimeType = resolver.getType(this) ?: "image/jpeg"
    val bytes = resolver.openInputStream(this)?.readBytes()
        ?: error("No se pudo leer el archivo seleccionado")
    val requestBody = bytes.toRequestBody(mimeType.toMediaTypeOrNull())
    val fileName = "upload.${mimeType.substringAfterLast('/')}"
    return MultipartBody.Part.createFormData(fieldName, fileName, requestBody)
}
