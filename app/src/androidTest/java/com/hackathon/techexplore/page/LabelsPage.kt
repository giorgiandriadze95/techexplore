package com.hackathon.techexplore.login

import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.SemanticsNodeInteractionCollection
import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText

class LabelsPage(
    private val rule: SemanticsNodeInteractionsProvider
) {
    private val titleText = "Authorization"
    private val emailText = "Email"
    private val passwordText = "Password"

    fun title(): SemanticsNodeInteraction =
        rule.onNodeWithText(titleText, useUnmergedTree = true)

    fun emailNodes(): SemanticsNodeInteractionCollection =
        rule.onAllNodesWithText(emailText, useUnmergedTree = true)

    fun passwordNodes(): SemanticsNodeInteractionCollection =
        rule.onAllNodesWithText(passwordText, useUnmergedTree = true)
}