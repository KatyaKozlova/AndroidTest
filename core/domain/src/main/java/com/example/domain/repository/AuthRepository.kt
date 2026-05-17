package com.example.core.domain.repository

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<Boolean>
    fun isValidEmail(email: String): Boolean
}