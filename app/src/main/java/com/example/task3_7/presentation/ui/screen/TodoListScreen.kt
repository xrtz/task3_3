package com.example.task3_7.presentation.ui.screen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.task3_7.domain.model.TodoItem
import com.example.task3_7.presentation.ui.component.TodoItemRow

@Composable
fun TodoListScreen(
    todos: List<TodoItem>,
    onToggle: (Int) -> Unit,
    onOpenDetail: (Int) -> Unit
) {
    LazyColumn {
        items(items = todos, key = { it.id }) { item ->
            TodoItemRow(item = item, onToggle = onToggle, onClick = onOpenDetail)
        }
    }
}