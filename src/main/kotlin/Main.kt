package org.example

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import java.sql.DriverManager.println

fun main(args: Array<String>) {
    runApplication<Main>(*args)
}

@SpringBootApplication
open class Main {}