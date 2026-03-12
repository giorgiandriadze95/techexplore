package com.hackathon.techexplore.login

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.hackathon.techexplore.MainActivity

class LoginValidationSteps(
    private val rule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>
) {
    private val page = LoginValidationPage(rule)

    fun givenLoginScreenIsVisible() {
        page.title().assertIsDisplayed()
        page.loginButton().assertIsDisplayed()
        page.emailField().assertIsDisplayed()
        page.passwordField().assertIsDisplayed()
    }

    fun whenUserTypesEmail(email: String) {
        page.typeEmail(email)
    }

    fun whenUserTypesPassword(password: String) {
        page.typePassword(password)
    }

    fun whenUserClicksLogin() {
        page.tapLogin()
    }

    fun thenEmptyFieldErrorsAreShownForBothFields() {
        page.emptyFieldErrors().assertCountEquals(2)
    }

    fun thenInvalidEmailErrorIsShown() {
        page.invalidEmailError().assertIsDisplayed()
    }

    fun thenShortPasswordErrorIsShown() {
        page.shortPasswordError().assertIsDisplayed()
    }
}