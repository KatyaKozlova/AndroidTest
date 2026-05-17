package com.example.core.domain.usecase

import com.example.core.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<Boolean> {
        return if (authRepository.isValidEmail(email) && password.isNotEmpty()) {
            authRepository.login(email, password)
        } else {
            Result.failure(Exception("Invalid credentials"))
        }
    }
}