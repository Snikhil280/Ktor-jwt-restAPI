package com.example.user

import java.util.UUID

class UserService(
    private val userRepository: UserRepository
) {
    fun saveUser(user: User): User? {
        return if (userRepository.findUserByUsername(user.userName) == null) {
            userRepository.saveUser(user)
        } else null
    }

    fun getUserById(id: String): User? {
        return userRepository.getUserById(UUID.fromString(id))
    }

    fun getAllUsers(): List<User> {
        return userRepository.getAllUsers()
    }

    fun deleteUserById(id: String): Boolean {
        return userRepository.deleteUserById(UUID.fromString(id))
    }

    fun findUserByUsername(username: String): User? {
        return userRepository.findUserByUsername(username)
    }

}