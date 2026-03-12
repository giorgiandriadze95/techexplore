package com.hackathon.techexplore.login

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.hackathon.techexplore.MainActivity
import org.junit.Rule
import org.junit.Test

class StartTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private val steps by lazy { StartSteps(rule) }

    @Test
    fun open() {
        steps.screenIsShown()
        steps.loginIsShown()
    }
}