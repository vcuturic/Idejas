package rs.idejas.api.dto.posts

import java.time.Instant

data class PostDTO (
    val id: Long,
    val authorId: Long,
    val title: String?,
    val content: String,
    val createdAt: Instant,
    val updatedAt: Instant,
    val deletedAt: Instant?,
    val status: String
)