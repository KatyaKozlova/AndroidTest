package com.example.core.data.api

import retrofit2.http.POST
import retrofit2.http.Query

interface AuthApiService {

    @POST("api/login")
    suspend fun login(
        @Query("email") email: String,
        @Query("password") password: String
    ): LoginResponse
}

data class LoginResponse(
    val success: Boolean,
    val message: String? = null,
    val token: String? = null
)