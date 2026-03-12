package com.hackathon.techexplore.login

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.hackathon.techexplore.MainActivity

class ResetSteps(
    rule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>
) {
    private val page = ResetPage(rule)

    fun screenIsOpen() {
        page.title().assertIsDisplayed()
    }

    fun resetIsVisible() {
        check(page.resetNodes().fetchSemanticsNodes().isNotEmpty()) { "Password Reset not found" }
    }
}