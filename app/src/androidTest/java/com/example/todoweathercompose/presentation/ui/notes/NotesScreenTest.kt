package com.example.todoweathercompose.presentation.ui.notes

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.NavController
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify

class NotesScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private val navController = mock<NavController>()

    @Test
    fun notesScreen_displaysTitle() {
        composeTestRule.setContent {
            NotesScreen(navController)
        }

        composeTestRule.onNodeWithText("Your notes").assertIsDisplayed()
    }

    @Test
    fun notesScreen_navigatesToWeather() {
        composeTestRule.setContent {
            NotesScreen(navController)
        }

        composeTestRule.onNodeWithText("Weather").performClick()
        verify { navController.navigate("weather") }
    }
}