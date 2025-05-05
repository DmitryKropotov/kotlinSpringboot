package org.example.repository

import org.example.entity.User

interface UserRepository {
    fun  getUserById(id: String): User
    fun getAllUsers(): List<User>
    fun addUser(user: User)
}