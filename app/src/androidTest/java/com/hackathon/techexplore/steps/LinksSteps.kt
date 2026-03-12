package com.hackathon.techexplore.login

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.AndroidComposeTestRule
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.hackathon.techexplore.MainActivity

class LinksSteps(
    rule: AndroidComposeTestRule<ActivityScenarioRule<MainActivity>, MainActivity>
) {
    private val page = LinksPage(rule)

    fun screenIsShown() {
        page.title().assertIsDisplayed()
    }

    fun linksAreVisible() {
        page.signUp().assertIsDisplayed()
        page.passwordReset().assertIsDisplayed()
    }
}