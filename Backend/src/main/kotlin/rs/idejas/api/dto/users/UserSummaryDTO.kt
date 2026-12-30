package rs.idejas.api.dto.users

data class UserSummaryDTO(
    val id: Long,
    val username: String,
    val displayName: String?,
    val profilePictureUrl: String?,
    val role: String
)
