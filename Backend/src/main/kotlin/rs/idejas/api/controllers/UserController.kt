package rs.idejas.api.controllers
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import rs.idejas.api.dto.UserDTO
import rs.idejas.dal.repositories.UserRepository

@RestController
class UserController(
    private val userRepository: UserRepository
) {
    @GetMapping("/api/users")
    fun getUsers() = userRepository.findAll().map()
    {
        UserDTO(
            id = it.id!!,
            username = it.username,
            displayName = it.displayName
        )
    }
}