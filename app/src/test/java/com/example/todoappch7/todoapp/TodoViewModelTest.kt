package com.example.todoappch7.todoapp

import com.example.todoappch7.TodoViewModel
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import org.junit.Before
import org.junit.Test

class TodoViewModelTest {
    // the system under test recreates before each test
    private lateinit var viewModel: TodoViewModel

    @Before
    fun setUp() {
        viewModel = TodoViewModel()

    }

    @Test
    fun add_Task_withValidTitle_appearsInList(){
        // arrange - the setup already created empty ViewModel

        //Act  -- call the functions we want to test
        viewModel.addTask("Buy Groceries")

        //Asser--Verify teh results

        assertEquals(1,viewModel.getTaskCount())
        assertTrue(viewModel.containsTask("Buy Groceries"))

    }
    // mini Challenge
    //For add_Task the edge case4 is a blank title
    //the viewModel should silently ignore it

    @Test
    fun add_task_whiteBlankTitle_isIgnored(){

    }

    @Test
    fun add_Task_withEmptyString_isIgnored(){

    }

    @Test
    fun add_Task_titleIsTrimmed(){

    }
}
