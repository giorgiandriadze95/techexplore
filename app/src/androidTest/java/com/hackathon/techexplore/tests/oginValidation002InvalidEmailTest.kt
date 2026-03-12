package com.hackathon.techexplore.login

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.hackathon.techexplore.MainActivity
import org.junit.Rule
import org.junit.Test

class LoginValidation002InvalidEmailTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private val steps by lazy { LoginValidationSteps(rule) }

    @Test
    fun LOGIN_VALID_002_invalidEmail_showsInvalidEmailError() {
        steps.givenLoginScreenIsVisible()
        steps.whenUserTypesEmail("aaa")
        steps.whenUserTypesPassword("12345678")
        steps.whenUserClicksLogin()
        steps.thenInvalidEmailErrorIsShown()
    }
}