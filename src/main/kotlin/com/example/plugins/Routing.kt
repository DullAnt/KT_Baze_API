package com.example.plugins

import com.example.routes.taskRoutes
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respond(HttpStatusCode.OK, mapOf(
                "success" to true,
                "message" to "Ktor REST API Server",
                "version" to "1.0.0"
            ))
        }

        taskRoutes()
    }
}