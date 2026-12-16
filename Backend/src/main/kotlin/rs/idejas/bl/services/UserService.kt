package rs.idejas.bl.services

import org.springframework.stereotype.Service
import rs.idejas.api.dto.UserDTO
import rs.idejas.dal.repositories.UserRepository

@Service
class UserService (
    private val userRepository: UserRepository
){
    fun getUsers(): List<UserDTO> {
        return userRepository.findAll().map { user ->
            UserDTO(
                id = user.id!!,
                username = user.username,
                displayName = user.displayName
            )
        }
    }
}