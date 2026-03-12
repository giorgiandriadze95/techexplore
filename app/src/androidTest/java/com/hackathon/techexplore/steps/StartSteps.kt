package com.hackathon.techexplore.login

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.hackathon.techexplore.MainActivity

class StartSteps(
    rule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>
) {
    private val page = StartPage(rule)

    fun screenIsShown() {
        page.title().assertIsDisplayed()
    }

    fun loginIsShown() {
        page.loginButton().assertIsDisplayed()
    }
}