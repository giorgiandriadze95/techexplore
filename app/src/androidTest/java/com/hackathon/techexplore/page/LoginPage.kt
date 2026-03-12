package com.hackathon.techexplore.login

import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick

class LoginPage(
    private val rule: SemanticsNodeInteractionsProvider
) {

    private val titleText = "Authorization"
    private val loginButtonText = "Login"

    fun title() = rule.onNodeWithText(titleText)
    fun loginButton() = rule.onNodeWithText(loginButtonText)

    fun clickLogin() {
        loginButton().performClick()
    }
}