package rs.idejas.bl.services

import org.springframework.stereotype.Service
import rs.idejas.dal.repositories.UserRepository

@Service
class UserService (
    private val userRepository: UserRepository
){
    fun getUsers() = userRepository.findAll()
}