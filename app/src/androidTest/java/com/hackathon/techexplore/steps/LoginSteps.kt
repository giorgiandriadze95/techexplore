package com.hackathon.techexplore.login

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.hackathon.techexplore.MainActivity

class LoginSteps(
    private val rule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>
) {
    private val page = LoginPage(rule)

    fun givenLoginScreenIsVisible() {
        page.title().assertIsDisplayed()
        page.loginButton().assertIsDisplayed()
    }

    fun whenUserClicksLogin() {
        page.clickLogin()
    }
}