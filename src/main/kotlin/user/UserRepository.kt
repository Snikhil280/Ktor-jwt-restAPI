package com.example.user

import java.util.UUID

class UserRepository {
    private val users = mutableListOf<User>()

    fun saveUser(user: User): User {
        users.add(user)
        return user
    }

    fun getUserById(id: UUID): User? {
        return users.firstOrNull { it.id == id }
    }

    fun getAllUsers(): List<User> {
        return users
    }

    fun deleteUserById(id: UUID): Boolean {
        return users.removeIf { it.id == id }
    }

    fun findUserByUsername(username: String): User? {
        return users.firstOrNull { it.userName == username }
    }
}