package com.example.task3_7


import com.example.task3_7.domain.model.TodoItem
import com.example.task3_7.domain.repository.TodoRepository
import com.example.task3_7.domain.usecase.GetTodosUseCase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class FakeRepo(private val items: MutableList<TodoItem>) : TodoRepository {
    override suspend fun getTodos(): List<TodoItem> = items.toList()
    override suspend fun toggleTodo(id: Int) {
        val i = items.indexOfFirst { it.id == id }
        if (i >= 0) items[i] = items[i].copy(isCompleted = !items[i].isCompleted)
    }
}

class GetTodosUseCaseTest {
    @Test
    fun `GetTodosUseCase returns 3 items`() = runBlocking {
        val items = mutableListOf(
            TodoItem(1, "a","", false),
            TodoItem(2, "b","", false),
            TodoItem(3, "c","", false)
        )
        val repo = FakeRepo(items)
        val useCase = GetTodosUseCase(repo)
        val result = useCase()
        assertEquals(3, result.size)
    }
}
