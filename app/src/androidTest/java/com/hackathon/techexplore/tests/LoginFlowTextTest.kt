package com.hackathon.techexplore.login

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import com.hackathon.techexplore.MainActivity
import org.junit.Rule
import org.junit.Test

class LoginSmokeTesto {

    @get:Rule
    val rule = createAndroidComposeRule<MainActivity>()

    private val steps by lazy { LoginSteps(rule) }

    @Test
    fun loginScreen_smokeTest() {
        steps.givenLoginScreenIsVisible()
        steps.whenUserClicksLogin()
    }
}