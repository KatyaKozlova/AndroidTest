package com.example.core.common.utils

object EmailValidator {

    private val EMAIL_REGEX = Regex("^[A-Za-z0-9]+@[A-Za-z0-9]+\\.[A-Za-z]{2,}$")

    fun isValid(email: String): Boolean {
        return EMAIL_REGEX.matches(email)
    }

    fun filterLatinAndAllowedSymbols(input: String): String {
        return input.filter { char ->
            char in 'a'..'z' || char in 'A'..'Z' || char in '0'..'9' ||
                    char == '@' || char == '.' || char == '_' || char == '-'
        }
    }
}