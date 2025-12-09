package com.example.task3_7.presentation.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.task3_7.domain.model.TodoItem

@Composable
fun TodoItemRow(item: TodoItem, onToggle: (Int) -> Unit, onClick: (Int) -> Unit) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(8.dp)
        .clickable { onClick(item.id) }
    ) {
        Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = item.title)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = item.description)
            }
            Checkbox(checked = item.isCompleted, onCheckedChange = { onToggle(item.id) },
                modifier = Modifier.testTag("todo_checkbox"))
        }
    }
}