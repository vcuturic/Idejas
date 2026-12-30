package rs.idejas.api.dto.ideas

import rs.idejas.api.dto.users.UserSummaryDTO

data class IdeaMemberDTO(
    val user: UserSummaryDTO,
    val teamRole: String
)
