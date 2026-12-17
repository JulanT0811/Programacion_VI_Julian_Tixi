// data/remote/dto/AuthDto.kt
package com.Tixi.shopapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    val username: String,
    val password: String,
)

data class RegisterRequest(
    val username:  String,
    val email:     String,
    val password:  String,
    @SerializedName("password2") val password2: String,
)

data class TokenRefreshRequest(
    val refresh: String,
)

data class LogoutRequest(
    val refresh: String,
)

data class AuthResponseDto(
    val access:   String,
    val refresh:  String,
    @SerializedName("user_id")  val userId:  Int,
    val username: String,
    val email:    String,
    @SerializedName("is_staff") val isStaff: Boolean,
)

data class TokenRefreshResponseDto(
    val access:  String,
    // ShopAPI SIEMPRE rota el refresh token: `RefreshTokenUseCase` invalida el
    // que enviaste (lo agrega a la blacklist) y devuelve uno nuevo. No es
    // opcional ni configurable — el token viejo deja de servir en cuanto lo
    // canjeas. Lo dejamos nullable solo por defensa ante un backend distinto.
    val refresh: String?,
)
