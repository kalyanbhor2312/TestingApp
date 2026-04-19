package com.kb.apptesting.data

import app.cash.turbine.test
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskRepositoryTest {

    private val repository = TaskRepositoryImpl()

    @Test
    fun `getTasks initially emits empty list`() = runTest {
        repository.getTasks().test {
            assertEquals(emptyList<Task>(), awaitItem())
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `addTask updates the task list`() = runTest {
        repository.getTasks().test {
            assertEquals(emptyList<Task>(), awaitItem())
            
            repository.addTask("New Task")
            
            val tasks = awaitItem()
            assertEquals(1, tasks.size)
            assertEquals("New Task", tasks[0].title)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `toggleTaskCompletion changes task status`() = runTest {
        repository.addTask("Task 1")
        
        repository.getTasks().test {
            val initialTasks = awaitItem()
            val taskId = initialTasks[0].id
            
            repository.toggleTaskCompletion(taskId)
            
            val updatedTasks = awaitItem()
            assertTrue(updatedTasks[0].isCompleted)
            cancelAndIgnoreRemainingEvents()
        }
    }
}
