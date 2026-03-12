package com.hackathon.techexplore.login

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.hackathon.techexplore.MainActivity

class SignSteps(
    rule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>
) {
    private val page = SignPage(rule)

    fun screenIsOpen() {
        page.title().assertIsDisplayed()
    }

    fun signUpIsVisible() {
        check(page.signUpNodes().fetchSemanticsNodes().isNotEmpty()) { "Sign-up not found" }
    }
}