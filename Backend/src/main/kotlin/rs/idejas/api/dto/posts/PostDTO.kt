package rs.idejas.api.dto.posts

import rs.idejas.api.dto.ideas.IdeaDetailsDTO
import rs.idejas.api.dto.users.UserSummaryDTO
import java.time.Instant

data class PostDTO (
    val id: Long,
    val author: UserSummaryDTO,
    val title: String?,
    val content: String,
    val createdAt: Instant,
    val updatedAt: Instant,
    val deletedAt: Instant?,
    val status: String,
    /** Null for a standard post. */
    val idea: IdeaDetailsDTO?
)
