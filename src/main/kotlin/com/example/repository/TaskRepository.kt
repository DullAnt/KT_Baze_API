package com.example.repository

import com.example.models.Task
import com.example.models.TaskRequest
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.atomic.AtomicInteger

object TaskRepository {
    private val tasks = ConcurrentHashMap<Int, Task>()
    private val idCounter = AtomicInteger(0)

    init {
        // Добавляем тестовые данные
        create(TaskRequest("Изучить Ktor", "Разобраться с основами фреймворка"))
        create(TaskRequest("Написать API", "Реализовать REST endpoints"))
        create(TaskRequest("Тестирование", "Проверить работу всех маршрутов", completed = true))
    }

    fun getAll(): List<Task> = tasks.values.toList()

    fun getById(id: Int): Task? = tasks[id]

    fun create(request: TaskRequest): Task {
        val id = idCounter.incrementAndGet()
        val task = Task(
            id = id,
            title = request.title,
            description = request.description,
            completed = request.completed
        )
        tasks[id] = task
        return task
    }

    fun delete(id: Int): Boolean {
        return tasks.remove(id) != null
    }

    fun filter(completed: Boolean?): List<Task> {
        return if (completed != null) {
            tasks.values.filter { it.completed == completed }
        } else {
            tasks.values.toList()
        }
    }

    fun search(query: String): List<Task> {
        val lowerQuery = query.lowercase()
        return tasks.values.filter {
            it.title.lowercase().contains(lowerQuery) ||
            it.description.lowercase().contains(lowerQuery)
        }
    }
}
