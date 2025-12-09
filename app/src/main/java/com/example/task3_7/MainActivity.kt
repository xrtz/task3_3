package com.example.task3_7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.task3_7.data.repository.TodoRepositoryImpl
import com.example.task3_7.domain.usecase.GetTodosUseCase
import com.example.task3_7.domain.usecase.ToggleTodoUseCase
import com.example.task3_7.presentation.viewmodel.TodosViewModel
import com.example.task3_7.navigation.AppNavGraph

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<TodosViewModel> {
        object : androidx.lifecycle.ViewModelProvider.Factory {
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                val repo = TodoRepositoryImpl(applicationContext)
                val get = GetTodosUseCase(repo)
                val toggle = ToggleTodoUseCase(repo)
                @Suppress("UNCHECKED_CAST")
                return TodosViewModel(get, toggle) as T
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavGraph(viewModel = viewModel)
        }
    }
}