package org.example.service

import org.example.entity.User
import org.example.repository.UserRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

@Service
class UserServiceImpl: UserService {

    @Autowired
    lateinit var userRepository: UserRepository


    override fun getUserById(id: String): User {
        return userRepository.getUserById(id)
    }

    override fun getAllUsers(): List<User> {
        return userRepository.getAllUsers()
    }

    override fun addUser(user: User) {
        userRepository.addUser(user)
    }
}