package com.example.core.domain.usecase

import com.example.core.domain.repository.AuthRepository
import javax.inject.Inject

class ValidateEmailUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    operator fun invoke(email: String): Boolean {
        return authRepository.isValidEmail(email)
    }
}