package com.hackathon.login.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.hackathon.login.presentation.LoginScreen
import com.hackathon.navigation.Screen

fun NavGraphBuilder.loginScreen(
    onNavigateToParent: () -> Unit,
    onNavigateToChild: () -> Unit
) {
    composable<Screen.Login> {
        LoginScreen(
            onNavigateToParent = onNavigateToParent,
            onNavigateToChild = onNavigateToChild,
            onRegisterClick = {  },
            onForgotPasswordClick = {  }
        )
    }
}