package com.Tixi.shopapp.data.repository

import com.Tixi.shopapp.data.remote.api.CategoryApi
import com.Tixi.shopapp.data.remote.dto.toDomain
import com.Tixi.shopapp.data.remote.dto.toRequest
import com.Tixi.shopapp.data.remote.parseApiError
import com.Tixi.shopapp.domain.model.Category
import com.Tixi.shopapp.domain.model.CategoryPayload
import com.Tixi.shopapp.domain.repository.CategoryRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CategoryRepositoryImpl @Inject constructor(
    private val api: CategoryApi,
) : CategoryRepository {

    override suspend fun getCategories(): Result<List<Category>> = runCatching {
        val response = api.getCategories()
        if (response.isSuccessful) {
            response.body()!!.results.map { it.toDomain() }
        } else {
            throw parseApiError(response.code(), response.errorBody())
        }
    }

    override suspend fun getCategory(id: Int): Result<Category> = runCatching {
        val response = api.getCategory(id)
        if (response.isSuccessful) response.body()!!.toDomain()
        else throw parseApiError(response.code(), response.errorBody())
    }

    override suspend fun createCategory(payload: CategoryPayload): Result<Category> = runCatching {
        val response = api.createCategory(payload.toRequest())
        if (response.isSuccessful) response.body()!!.toDomain()
        else throw parseApiError(response.code(), response.errorBody())
    }

    override suspend fun updateCategory(id: Int, payload: CategoryPayload): Result<Category> =
        runCatching {
            val response = api.updateCategory(id, payload.toRequest())
            if (response.isSuccessful) response.body()!!.toDomain()
            else throw parseApiError(response.code(), response.errorBody())
        }

    override suspend fun deleteCategory(id: Int): Result<Unit> = runCatching {
        val response = api.deleteCategory(id)
        if (!response.isSuccessful) throw parseApiError(response.code(), response.errorBody())
    }

    override suspend fun getStats(): Result<Map<String, Any>> = runCatching {
        val response = api.getStats()
        if (response.isSuccessful) {
            val s = response.body()!!
            buildMap<String, Any> {
                put("total", s.total)
                put("active", s.active)
                put("inactive", s.inactive)
                s.detail?.let { put("detail", it) }
            }
        } else {
            throw parseApiError(response.code(), response.errorBody())
        }
    }
}
