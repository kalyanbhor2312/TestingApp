package com.kb.apptesting

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.kb.apptesting.data.TaskRepositoryImpl
import com.kb.apptesting.ui.TaskScreen
import com.kb.apptesting.ui.TaskViewModel
import com.kb.apptesting.ui.theme.AppTestingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTestingTheme {
                // In a real app, use Hilt or Koin for DI
                val repository = remember { TaskRepositoryImpl() }
                val viewModel: TaskViewModel = viewModel(
                    factory = object : androidx.lifecycle.ViewModelProvider.Factory {
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            @Suppress("UNCHECKED_CAST")
                            return TaskViewModel(repository) as T
                        }
                    }
                )
                TaskScreen(viewModel = viewModel)
            }
        }
    }
}
