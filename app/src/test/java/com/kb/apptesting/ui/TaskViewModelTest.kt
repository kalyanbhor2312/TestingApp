package com.kb.apptesting.ui

import app.cash.turbine.test
import com.kb.apptesting.data.Task
import com.kb.apptesting.data.TaskRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TaskViewModelTest {

    private val repository: TaskRepository = mockk()
    private lateinit var viewModel: TaskViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        // Mock getTasks to return a flow immediately to satisfy ViewModel initialization
        every { repository.getTasks() } returns flowOf(emptyList())
        viewModel = TaskViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `tasks flow should reflect repository tasks`() = runTest {
        val tasks = listOf(Task(1, "Test Task"))
        every { repository.getTasks() } returns flowOf(tasks)
        
        // Re-init viewModel to pick up the new flow
        val viewModel = TaskViewModel(repository)

        viewModel.tasks.test {
            // StateFlow initially emits its initialValue
            assertEquals(emptyList<Task>(), awaitItem())
            // Then it emits the value from the repository
            assertEquals(tasks, awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `addTask calls repository`() = runTest {
        coEvery { repository.addTask(any()) } returns Unit
        
        viewModel.addTask("New Task")
        testDispatcher.scheduler.advanceUntilIdle()

        coVerify { repository.addTask("New Task") }
    }

    @Test
    fun `toggleTask calls repository`() = runTest {
        coEvery { repository.toggleTaskCompletion(any()) } returns Unit
        
        viewModel.toggleTask(1)
        testDispatcher.scheduler.advanceUntilIdle()

        coVerify { repository.toggleTaskCompletion(1) }
    }
}
