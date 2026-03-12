package com.hackathon.common.util

import com.hackathon.ui.R

sealed class ValidationResult {
    object Success : ValidationResult()
    data class Error(val errorResId: Int) : ValidationResult()
}

object Validator {
    fun validateEmail(email: String): ValidationResult {
        val emailPattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}\$"
        return when {
            email.isBlank() -> ValidationResult.Error(R.string.error_empty_field)
            !email.matches(emailPattern.toRegex()) -> ValidationResult.Error(R.string.error_invalid_email)
            else -> ValidationResult.Success
        }
    }

    fun validatePassword(password: String): ValidationResult {
        return when {
            password.isBlank() -> ValidationResult.Error(R.string.error_empty_field)
            password.length < 2 -> ValidationResult.Error(R.string.error_short_password)
            else -> ValidationResult.Success
        }
    }

    fun validateRequiredField(text: String): ValidationResult {
        return if (text.isNotBlank()) {
            ValidationResult.Success
        } else {
            ValidationResult.Error(R.string.error_empty_field)
        }
    }
}