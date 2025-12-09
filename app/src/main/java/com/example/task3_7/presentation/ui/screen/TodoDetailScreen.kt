package com.example.task3_7.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.task3_7.domain.model.TodoItem

@Composable
fun TodoDetailScreen(item: TodoItem?, onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Button(onClick = onBack) { Text("Назад") }
        Spacer(modifier = Modifier.height(16.dp))
        Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = item?.title ?: "Не найдено")
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = item?.description ?: "")
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Статус: ${if (item?.isCompleted == true) "Выполнена" else "Не выполнена"}")
            }
        }
    }
}