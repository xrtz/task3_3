package com.example.task3_7


import com.example.task3_7.domain.model.TodoItem
import com.example.task3_7.domain.usecase.GetTodosUseCase
import com.example.task3_7.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ToggleTodoUseCaseTest {
    @Test
    fun `toggle toggles isCompleted`() = runBlocking {
        val items = mutableListOf(TodoItem(1, "a", "", false))
        val repo = object : com.example.task3_7.domain.repository.TodoRepository {
            override suspend fun getTodos(): List<TodoItem> = items.toList()
            override suspend fun toggleTodo(id: Int) {
                val i = items.indexOfFirst { it.id == id }
                if (i >= 0) items[i] = items[i].copy(isCompleted = !items[i].isCompleted)
            }
        }
        val toggle = ToggleTodoUseCase(repo)
        val get = GetTodosUseCase(repo)

        toggle(1)
        val after = get()
        assertTrue(after.first().isCompleted)
        toggle(1)
        val after2 = get()
        assertFalse(after2.first().isCompleted)
    }
}
