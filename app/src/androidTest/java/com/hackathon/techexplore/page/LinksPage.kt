package com.hackathon.techexplore.login

import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import androidx.compose.ui.test.onNodeWithText

class LinksPage(
    private val rule: SemanticsNodeInteractionsProvider
) {
    private val titleText = "Authorization"
    private val signUpText = "Sign-up"
    private val passwordResetText = "Password Reset"

    fun title(): SemanticsNodeInteraction =
        rule.onNodeWithText(titleText, useUnmergedTree = true)

    fun signUp(): SemanticsNodeInteraction =
        rule.onNodeWithText(signUpText, useUnmergedTree = true)

    fun passwordReset(): SemanticsNodeInteraction =
        rule.onNodeWithText(passwordResetText, useUnmergedTree = true)
}