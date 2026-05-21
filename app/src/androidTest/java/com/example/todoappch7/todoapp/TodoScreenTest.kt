package com.example.todoappch7.todoapp

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.todoappch7.TodoViewModel
import com.example.todoappch7.ui.screens.TodoScreen
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoScreenTest {
    @get:Rule
    val composeTestRule = createComposeRule()

    // a fresh ViewModel for each Test
    private lateinit var viewModel: TodoViewModel

    @Before
    fun setUp(){
        viewModel = TodoViewModel()
        //Set the content to Display same as MainActivity does
        composeTestRule.setContent {
            TodoScreen(viewModel = viewModel)
        }
    }
    @Test
    fun addTask_userTyesAndClicksAdd_taskAppearsInList(){
        //Arrange the setup() already launches TodoScreen

        //Verify the task does not exist yet
        composeTestRule.onNodeWithText("Buy Groceries").assertDoesNotExist()

        // act find the input field by it's testTag and type text
        composeTestRule
            .onNodeWithTag("input_field")
            .performTextInput(  "Buy Groceries")

        //Act fing the Add button and click it
        composeTestRule
            .onNodeWithTag( "add button")
            .performClick()

        //Assert verify the tas now appears on screen
        composeTestRule
            .onNodeWithText("0 task(s)")
            .assertIsDisplayed()




    }
}