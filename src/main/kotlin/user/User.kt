package com.example.user

import java.util.UUID

data class User(
    val id: UUID,
    val userName: String,
    val password: String
)
