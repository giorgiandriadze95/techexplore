package com.hackathon.techexplore.login

import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText

class SignPage(
    private val rule: SemanticsNodeInteractionsProvider
) {
    private val titleText = "Authorization"
    private val signUpText = "Sign-up"

    fun title(): SemanticsNodeInteraction =
        rule.onNodeWithText(titleText, useUnmergedTree = true)

    fun signUpNodes() =
        rule.onAllNodesWithText(signUpText, useUnmergedTree = true)
}