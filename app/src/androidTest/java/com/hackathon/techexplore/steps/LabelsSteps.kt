package com.hackathon.techexplore.login

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.hackathon.techexplore.MainActivity

class LabelsSteps(
    rule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>
) {
    private val page = LabelsPage(rule)

    fun screenIsShown() {
        page.title().assertIsDisplayed()
    }

    fun labelsAreVisible() {

        check(page.emailNodes().fetchSemanticsNodes().isNotEmpty()) { "Email nodes not found" }
        check(page.passwordNodes().fetchSemanticsNodes().isNotEmpty()) { "Password nodes not found" }
    }
}