package com.hackathon.login.presentation

interface LoginContract {

    data class LoginState(
        val email: String = "",
        val emailError: Int? = null,
        val password: String = "",
        val passwordError: Int? = null,
        val isPasswordVisible: Boolean = false,
        val isLoading: Boolean = false
    )

    sealed interface LoginEvent {
        data class OnEmailChanged(val email: String) : LoginEvent
        data class OnPasswordChanged(val password: String) : LoginEvent
        data object OnPasswordToggle : LoginEvent
        data object OnLoginClicked : LoginEvent
        data object OnRegisterClick : LoginEvent
        data object OnForgotPasswordClick : LoginEvent
    }

    sealed interface LoginSideEffect {
        data object NavigateToParentDashboard : LoginSideEffect
        data object NavigateToChildDashboard : LoginSideEffect
        data class ShowError(val message: String) : LoginSideEffect
    }
}