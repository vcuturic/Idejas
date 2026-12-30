package rs.idejas.bl.mappers

import org.springframework.stereotype.Component
import rs.idejas.api.dto.users.UserDTO
import rs.idejas.api.dto.users.UserSummaryDTO
import rs.idejas.dal.entities.User

@Component
class UserMapper {

    fun toDTO(user: User) = UserDTO(
        id = user.id!!,
        username = user.username,
        displayName = user.displayName
    )

    fun toSummaryDTO(user: User) = UserSummaryDTO(
        id = user.id!!,
        username = user.username,
        displayName = user.displayName,
        profilePictureUrl = user.profilePictureUrl,
        role = user.role
    )
}