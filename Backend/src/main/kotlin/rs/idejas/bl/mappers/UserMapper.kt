package rs.idejas.bl.mappers

import org.springframework.stereotype.Component
import rs.idejas.api.dto.users.UserDTO
import rs.idejas.dal.entities.User

@Component
class UserMapper {

    fun toDTO(user: User) = UserDTO(
        id = user.id!!,
        username = user.username,
        displayName = user.displayName
    )
}