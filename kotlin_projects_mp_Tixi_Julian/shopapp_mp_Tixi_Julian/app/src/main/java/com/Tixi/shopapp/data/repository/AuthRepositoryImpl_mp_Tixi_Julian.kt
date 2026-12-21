// data/repository/AuthRepositoryImpl.kt
package com.Tixi.shopapp.data.repository

import android.util.Log
import com.Tixi.shopapp.data.local.TokenDataStore
import com.Tixi.shopapp.data.remote.api.AuthApi
import com.Tixi.shopapp.data.remote.dto.*
import com.Tixi.shopapp.data.remote.parseApiError
import com.Tixi.shopapp.domain.model.LoggedUser
import com.Tixi.shopapp.domain.repository.AuthRepository
import kotlinx.coroutines.flow.first
import javax.inject.Inject
import javax.inject.Singleton

private const val TAG = "AuthRepo"

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val api:            AuthApi,
    private val tokenDataStore: TokenDataStore,
) : AuthRepository {

    override suspend fun login(username: String, password: String): Result<LoggedUser> =
        runCatching {
            Log.d(TAG, "login: intentando con usuario=$username")
            val response = api.login(LoginRequest(username, password))
            if (!response.isSuccessful) {
                throw parseApiError(response.code(), response.errorBody())
            }
            val body = response.body()!!
            tokenDataStore.saveTokens(body.access, body.refresh)
            tokenDataStore.saveUser(body.userId, body.username, body.email, body.isStaff)
            Log.d(TAG, "login OK: userId=${body.userId}, isStaff=${body.isStaff}")
            LoggedUser(body.userId, body.username, body.email, body.isStaff)
        }.onFailure { error ->
            Log.w(TAG, "login fallido: ${error.message}")
        }

    override suspend fun register(
        username: String,
        email: String,
        password: String,
        password2: String,
    ): Result<LoggedUser> = runCatching {
        Log.d(TAG, "register: intentando con usuario=$username, email=$email")
        val response = api.register(RegisterRequest(username, email, password, password2))
        if (!response.isSuccessful) {
            throw parseApiError(response.code(), response.errorBody())
        }
        val body = response.body()!!
        tokenDataStore.saveTokens(body.access, body.refresh)
        tokenDataStore.saveUser(body.userId, body.username, body.email, body.isStaff)
        Log.d(TAG, "register OK: userId=${body.userId}, isStaff=${body.isStaff}")
        LoggedUser(body.userId, body.username, body.email, body.isStaff)
    }.onFailure { error ->
        Log.w(TAG, "register fallido: ${error.message}")
    }

    override suspend fun logout(): Result<Unit> = runCatching {
        Log.d(TAG, "logout: cerrando sesión")
        val refresh = tokenDataStore.getRefreshToken()
        if (refresh != null) {
            runCatching { api.logout(LogoutRequest(refresh)) }
                .onFailure { Log.w(TAG, "logout: el backend rechazó el refresh: ${it.message}") }
        }
        tokenDataStore.clearSession()
        Log.d(TAG, "logout OK: sesión eliminada del DataStore")
    }

    override suspend fun getStoredUser(): TokenDataStore.UserSnapshot? =
        tokenDataStore.userSnapshot.first()

    override suspend fun isLoggedIn(): Boolean =
        !tokenDataStore.getAccessToken().isNullOrBlank()
}
