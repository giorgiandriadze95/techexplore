package com.hackathon.login.presentation

import androidx.lifecycle.viewModelScope
import com.hackathon.common.base.BaseViewModel
import com.hackathon.common.util.ValidationResult
import com.hackathon.common.util.Validator
import com.hackathon.login.presentation.LoginContract.LoginEvent
import com.hackathon.login.presentation.LoginContract.LoginSideEffect
import com.hackathon.login.presentation.LoginContract.LoginState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() :
    BaseViewModel<LoginState, LoginEvent, LoginSideEffect>(LoginState()) {

    override fun onEvent(event: LoginEvent) {
        when (event) {
            is LoginEvent.OnEmailChanged -> {
                updateState { it.copy(email = event.email, emailError = null) }
            }
            is LoginEvent.OnPasswordChanged -> {
                updateState { it.copy(password = event.password, passwordError = null) }
            }
            LoginEvent.OnPasswordToggle -> {
                updateState { it.copy(isPasswordVisible = !it.isPasswordVisible) }
            }
            LoginEvent.OnLoginClicked -> login()
            LoginEvent.OnRegisterClick -> {  }
            LoginEvent.OnForgotPasswordClick -> {  }
        }
    }

    private fun login() {
        val emailResult = Validator.validateEmail(currentState.email)
        val passwordResult = Validator.validatePassword(currentState.password)

        val emailError = (emailResult as? ValidationResult.Error)?.errorResId
        val passwordError = (passwordResult as? ValidationResult.Error)?.errorResId

        updateState { it.copy(
            emailError = emailError,
            passwordError = passwordError
        ) }

        if (emailResult is ValidationResult.Success && passwordResult is ValidationResult.Success) {
            viewModelScope.launch {
                updateState { it.copy(isLoading = true) }

                delay(1500)

                when {
                    currentState.email.contains("parent", ignoreCase = true) -> {
                        emitSideEffect(LoginSideEffect.NavigateToParentDashboard)
                    }
                    currentState.email.contains("child", ignoreCase = true) -> {
                        emitSideEffect(LoginSideEffect.NavigateToChildDashboard)
                    }
                    else -> {
                        emitSideEffect(LoginSideEffect.ShowError("User not found"))
                    }
                }

                updateState { it.copy(isLoading = false) }
            }
        }
    }
}