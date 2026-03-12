package com.hackathon.techexplore.login

import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.SemanticsNodeInteractionCollection
import androidx.compose.ui.test.SemanticsNodeInteractionsProvider
import androidx.compose.ui.test.assertTextContains
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import com.hackathon.login.presentation.LoginTestTags

class LoginValidationPage(
    private val rule: SemanticsNodeInteractionsProvider
) {
    private val titleText = "Authorization"

    // Errors from strings.xml
    private val emptyFieldError = "This field cannot be empty"
    private val invalidEmailError = "Please enter a valid email address"
    private val shortPasswordError = "Password must be at least 8 characters long"

    fun title(): SemanticsNodeInteraction =
        rule.onNodeWithText(titleText, useUnmergedTree = true)

    fun emailField(): SemanticsNodeInteraction =
        rule.onNodeWithTag(LoginTestTags.EmailField, useUnmergedTree = true)

    fun passwordField(): SemanticsNodeInteraction =
        rule.onNodeWithTag(LoginTestTags.PasswordField, useUnmergedTree = true)

    fun loginButton(): SemanticsNodeInteraction =
        rule.onNodeWithTag(LoginTestTags.LoginButton, useUnmergedTree = true)

    fun emptyFieldErrors(): SemanticsNodeInteractionCollection =
        rule.onAllNodesWithText(emptyFieldError, useUnmergedTree = true)

    fun invalidEmailError(): SemanticsNodeInteraction =
        rule.onNodeWithText(invalidEmailError, useUnmergedTree = true)

    fun shortPasswordError(): SemanticsNodeInteraction =
        rule.onNodeWithText(shortPasswordError, useUnmergedTree = true)

    fun typeEmail(text: String) {
        emailField().performTextClearance()
        emailField().performTextInput(text)
        emailField().assertTextContains(text, substring = true)
    }

    fun typePassword(text: String) {
        passwordField().performTextClearance()
        passwordField().performTextInput(text)
        // NOTE: თუ ეს დაგეფეილა visualTransformation-ის გამო, მითხარი და მოვხსნით
        passwordField().assertTextContains(text, substring = true)
    }

    fun tapLogin() {
        loginButton().performClick()
    }
}