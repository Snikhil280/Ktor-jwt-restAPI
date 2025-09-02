package com.example.routing

import com.example.user.UserService
import io.ktor.server.application.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import userRoutes

fun Application.configureRouting(
    userService: UserService
) {
    routing {
        route("/api/user") {
            userRoutes(userService)
        }
    }
}
