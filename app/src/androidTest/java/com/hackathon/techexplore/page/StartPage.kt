package com.hackathon.techexplore.login

import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import androidx.compose.ui.test.onNodeWithText

class StartPage(
    private val rule: SemanticsNodeInteractionsProvider
) {
    private val titleText = "Authorization"
    private val loginButtonText = "Login"

    fun title(): SemanticsNodeInteraction =
        rule.onNodeWithText(titleText, useUnmergedTree = true)

    fun loginButton(): SemanticsNodeInteraction =
        rule.onNodeWithText(loginButtonText, useUnmergedTree = true)
}