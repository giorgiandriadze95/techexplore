package com.hackathon.techexplore.login

import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick

class TapPage(
    private val rule: SemanticsNodeInteractionsProvider
) {
    private val titleText = "Authorization"
    private val loginText = "Login"

    fun title(): SemanticsNodeInteraction =
        rule.onNodeWithText(titleText, useUnmergedTree = true)

    fun loginButton(): SemanticsNodeInteraction =
        rule.onNodeWithText(loginText, useUnmergedTree = true)

    fun tapLogin() {
        loginButton().performClick()
    }
}