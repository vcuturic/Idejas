package rs.idejas.api.dto

data class UserDTO(
    val id: Long,
    val username: String,
    val displayName: String?
)