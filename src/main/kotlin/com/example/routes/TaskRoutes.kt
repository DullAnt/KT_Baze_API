package com.example.routes

import com.example.models.*
import com.example.repository.TaskRepository
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.taskRoutes() {
    route("/api/tasks") {

        get {
            val completed = call.request.queryParameters["completed"]?.toBooleanStrictOrNull()
            val search = call.request.queryParameters["search"]

            val tasks = when {
                search != null -> TaskRepository.search(search)
                completed != null -> TaskRepository.filter(completed)
                else -> TaskRepository.getAll()
            }

            call.respond(HttpStatusCode.OK, TaskListResponse(
                success = true,
                message = "Найдено задач: ${tasks.size}",
                data = tasks
            ))
        }

        get("{id}") {
            val id = call.parameters["id"]?.toIntOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, TaskResponse(
                    success = false,
                    message = "Некорректный ID задачи"
                ))
                return@get
            }

            val task = TaskRepository.getById(id)

            if (task == null) {
                call.respond(HttpStatusCode.NotFound, TaskResponse(
                    success = false,
                    message = "Задача с ID=$id не найдена"
                ))
                return@get
            }

            call.respond(HttpStatusCode.OK, TaskResponse(
                success = true,
                message = "Задача найдена",
                data = task
            ))
        }

        post {
            try {
                val request = call.receive<TaskRequest>()

                if (request.title.isBlank()) {
                    call.respond(HttpStatusCode.BadRequest, TaskResponse(
                        success = false,
                        message = "Название задачи не может быть пустым"
                    ))
                    return@post
                }

                val task = TaskRepository.create(request)

                call.respond(HttpStatusCode.Created, TaskResponse(
                    success = true,
                    message = "Задача успешно создана",
                    data = task
                ))
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, TaskResponse(
                    success = false,
                    message = "Ошибка при разборе JSON: ${e.message}"
                ))
            }
        }

        delete("{id}") {
            val id = call.parameters["id"]?.toIntOrNull()

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, TaskResponse(
                    success = false,
                    message = "Некорректный ID задачи"
                ))
                return@delete
            }

            val deleted = TaskRepository.delete(id)

            if (!deleted) {
                call.respond(HttpStatusCode.NotFound, TaskResponse(
                    success = false,
                    message = "Задача с ID=$id не найдена"
                ))
                return@delete
            }

            call.respond(HttpStatusCode.OK, TaskResponse(
                success = true,
                message = "Задача с ID=$id успешно удалена"
            ))
        }
    }
}