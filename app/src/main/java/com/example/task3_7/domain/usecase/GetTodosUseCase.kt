package com.example.task3_7.domain.usecase


import com.example.task3_7.domain.model.TodoItem
import com.example.task3_7.domain.repository.TodoRepository

class GetTodosUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(): List<TodoItem> = repository.getTodos()
}