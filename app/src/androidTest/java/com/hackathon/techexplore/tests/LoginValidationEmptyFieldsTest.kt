package com.hackathon.techexplore.login

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.hackathon.techexplore.MainActivity
import org.junit.Rule
import org.junit.Test

class LoginValidation001EmptyFieldsTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private val steps by lazy { LoginValidationSteps(rule) }

    @Test
    fun LOGIN_VALID_001_emptyFields_showEmptyFieldErrors() {
        steps.givenLoginScreenIsVisible()
        steps.whenUserClicksLogin()
        steps.thenEmptyFieldErrorsAreShownForBothFields()
    }
}