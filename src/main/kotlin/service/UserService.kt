package org.example.service

import org.example.entity.User

interface UserService {
    fun  getUserById(id: String): User
    fun getAllUsers(): List<User>
    fun addUser(user: User)
}