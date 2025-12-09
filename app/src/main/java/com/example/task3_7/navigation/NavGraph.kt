package com.example.task3_7.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.task3_7.presentation.ui.screen.TodoDetailScreen
import com.example.task3_7.presentation.ui.screen.TodoListScreen
import com.example.task3_7.presentation.viewmodel.TodosViewModel

@Composable
fun AppNavGraph(viewModel: TodosViewModel) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            val todos = viewModel.todos.collectAsState().value
            TodoListScreen(todos = todos, onToggle = { viewModel.onToggle(it) }, onOpenDetail = {
                navController.navigate("detail/$it")
            })
        }
        composable(
            route = "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: -1
            val item = viewModel.getTodoById(id)
            TodoDetailScreen(item = item, onBack = { navController.popBackStack() })
        }
    }
}