package rs.idejas.api.controllers

import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class UserController(
    private val jdbcTemplate: JdbcTemplate
) {
    @GetMapping("/users")
    fun getUsers(): List<Map<String, Any?>> {
        return jdbcTemplate.queryForList(
            """
            SELECT username, email, password_hash
            FROM users
            """
        )
    }
}