package org.example.controller


import org.example.entity.User
import org.example.service.UserService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
class UserController {

    @Autowired
    lateinit var userService: UserService

    @GetMapping("/{id}")
    fun getUser(@PathVariable id: String): User {
            return userService.getUserById(id)
        }

}