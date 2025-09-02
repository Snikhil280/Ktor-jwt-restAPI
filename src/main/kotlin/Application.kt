package com.example

import com.example.routing.configureRouting
import com.example.user.UserRepository
import com.example.user.UserService
import io.ktor.server.application.*

fun main(args: Array<String>) {
    io.ktor.server.netty.EngineMain.main(args)
}

fun Application.module() {
    val userRepository = UserRepository()
    val userService = UserService(userRepository)
//    configureSecurity()
    configureSerialization()
    configureRouting(userService)
}
