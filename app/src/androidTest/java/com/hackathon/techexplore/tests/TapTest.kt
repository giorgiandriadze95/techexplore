package com.hackathon.techexplore.login

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.hackathon.techexplore.MainActivity
import org.junit.Rule
import org.junit.Test

class TapTest {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private val steps by lazy { TapSteps(rule) }

    @Test
    fun tap() {
        steps.seeTitle()
        steps.clickLogin()
        steps.stayOnScreen()
    }
}