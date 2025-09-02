package com.example.user

import kotlinx.serialization.Serializable

@Serializable
data class UserRequest(
    val userName: String,
    val password: String
)
