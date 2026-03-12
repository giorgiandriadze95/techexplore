package com.hackathon.techexplore.login

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.hackathon.techexplore.MainActivity

class TapSteps(
    rule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>
) {
    private val page = TapPage(rule)

    fun seeTitle() {
        page.title().assertIsDisplayed()
    }

    fun clickLogin() {
        page.loginButton().assertIsDisplayed()
        page.tapLogin()
    }

    fun stayOnScreen() {
        page.title().assertIsDisplayed()
    }
}