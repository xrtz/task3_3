package com.example.task3_7.data.repository

import android.content.Context
import com.example.task3_7.data.local.TodoJsonDataSource
import com.example.task3_7.domain.model.TodoItem
import com.example.task3_7.domain.repository.TodoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class TodoRepositoryImpl(context: Context) : TodoRepository {
    private val dataSource = TodoJsonDataSource(context)
    // локальный in-memory cache для возможности toggle
    private val mutex = Mutex()
    private var cache: MutableList<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {
        mutex.withLock {
            if (cache == null) {
                cache = dataSource.getTodos().map {
                    TodoItem(it.id, it.title, it.description, it.isCompleted)
                }.toMutableList()
            }
            return cache!!.toList()
        }
    }

    override suspend fun toggleTodo(id: Int) {
        mutex.withLock {
            if (cache == null) getTodos()
            val idx = cache!!.indexOfFirst { it.id == id }
            if (idx >= 0) {
                val t = cache!![idx]
                cache!![idx] = t.copy(isCompleted = !t.isCompleted)
            }
        }
    }
}