package com.hackathon.techexplore.login

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.hackathon.techexplore.MainActivity
import org.junit.Rule
import org.junit.Test

class LoginValidation003ShortPasswordTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private val steps by lazy { LoginValidationSteps(rule) }

    @Test
    fun LOGIN_VALID_003_shortPassword_showsShortPasswordError() {
        steps.givenLoginScreenIsVisible()
        steps.whenUserTypesEmail("parent@test.com") // valid email
        steps.whenUserTypesPassword("123")          // short password
        steps.whenUserClicksLogin()
        steps.thenShortPasswordErrorIsShown()
    }
}