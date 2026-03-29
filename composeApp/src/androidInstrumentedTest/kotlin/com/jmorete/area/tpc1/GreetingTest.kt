package com.jmorete.area.tpc1

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.assertIsDisplayed
import org.junit.Rule
import org.junit.Test

class GreetingTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun verifyButtonPress(){
        composeTestRule.setContent {
            App()
        }

        composeTestRule.onNodeWithText("Click me!").performClick()
        composeTestRule.onNodeWithText("Hi! my name is João!").assertIsDisplayed()
    }

}