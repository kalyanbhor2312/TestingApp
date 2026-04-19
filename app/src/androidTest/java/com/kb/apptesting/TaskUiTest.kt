package com.kb.apptesting

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.kb.apptesting.data.TaskRepository
import com.kb.apptesting.ui.TaskScreen
import com.kb.apptesting.ui.TaskViewModel
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Rule
import org.junit.Test

class TaskUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val repository: TaskRepository = mockk(relaxed = true)
    private val tasksFlow = MutableStateFlow(emptyList<com.kb.apptesting.data.Task>())

    @Test
    fun testAddTaskAndDisplay() {
        every { repository.getTasks() } returns tasksFlow
        val viewModel = TaskViewModel(repository)

        composeTestRule.setContent {
            TaskScreen(viewModel = viewModel)
        }

        // Check if the screen is displayed
        composeTestRule.onNodeWithText("Task Manager").assertIsDisplayed()

        // Enter text and click add
        composeTestRule.onNodeWithTag("").onChildAt(0) // Need to add test tags for better selection
        // Since I didn't add test tags, I'll use placeholders or find by text/hint
        composeTestRule.onNodeWithText("Enter task title").performTextInput("Buy Milk")
        composeTestRule.onNodeWithContentDescription("Add Task").performClick()

        // Verify repository call (in a real scenario, we might wait for the flow to update)
        // Here we can manually update the flow to simulate the repository adding the task
        tasksFlow.value = listOf(com.kb.apptesting.data.Task(1, "Buy Milk", false))

        // Check if "Buy Milk" is now displayed
        composeTestRule.onNodeWithText("Buy Milk").assertIsDisplayed()
    }
}
