package rs.idejas.bl.services

import org.springframework.stereotype.Service
import rs.idejas.api.dto.users.UserDTO
import rs.idejas.bl.mappers.UserMapper
import rs.idejas.dal.repositories.UserRepository

@Service
class UserService (
    private val userRepository: UserRepository,
    private val userMapper: UserMapper
){
    fun getUsers(): List<UserDTO> =
        userRepository.findAll().map(userMapper::toDTO)
}