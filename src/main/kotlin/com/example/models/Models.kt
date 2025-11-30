package com.example.models

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonElement

@Serializable
data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val completed: Boolean = false
)

@Serializable
data class TaskRequest(
    val title: String,
    val description: String,
    val completed: Boolean = false
)

@Serializable
data class ApiResponse(
    val success: Boolean,
    val message: String,
    val data: JsonElement? = null
)

@Serializable
data class TaskResponse(
    val success: Boolean,
    val message: String,
    val data: Task? = null
)

@Serializable
data class TaskListResponse(
    val success: Boolean,
    val message: String,
    val data: List<Task>? = null
)

@Serializable
data class ErrorResponse(
    val success: Boolean = false,
    val error: String,
    val code: Int
)