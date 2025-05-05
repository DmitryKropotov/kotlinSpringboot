package org.example.repository

import org.example.entity.User
import org.springframework.stereotype.Repository
import java.sql.DriverManager.println

@Repository
class UserRepositoryImpl: UserRepository {
    override fun getUserById(id: String): User {
        return User(id, "John", "Doe")
    }

    override fun getAllUsers(): List<User> {
        var users = mutableListOf<User>()
        users.add(User("1", "John", "Doe"))
        users.add(User("2", "Jane", null))
        return users
    }

    override fun addUser(user: User) {
        user.id = "3"
        println("User added with id: ${user.id}")
    }
}