package com.example.core.data.repository

import com.example.core.common.utils.EmailValidator
import com.example.core.domain.repository.AuthRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor() : AuthRepository {

    override suspend fun login(email: String, password: String): Result<Boolean> {
        return try {
            if (isValidEmail(email) && password.isNotEmpty()) {
                Result.success(true)
            } else {
                Result.failure(Exception("Неверный email или пароль"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun isValidEmail(email: String): Boolean {
        return EmailValidator.isValid(email)
    }
}