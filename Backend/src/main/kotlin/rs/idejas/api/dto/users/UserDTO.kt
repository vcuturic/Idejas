package rs.idejas.api.dto.users

data class UserDTO(
    val id: Long,
    val username: String,
    val displayName: String?
)