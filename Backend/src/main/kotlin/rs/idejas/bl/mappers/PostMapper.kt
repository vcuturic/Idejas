package rs.idejas.bl.mappers

import org.springframework.stereotype.Component
import rs.idejas.api.dto.posts.CreatePostRequest
import rs.idejas.api.dto.posts.PostDTO
import rs.idejas.dal.entities.Post
import rs.idejas.dal.entities.User
import java.time.Instant

@Component
class PostMapper {
    fun toDTO(post: Post) = PostDTO(
        id = post.id!!,
        authorId = post.author.id!!,
        title = post.title,
        content = post.content,
        createdAt = post.createdAt!!,
        updatedAt = post.updatedAt!!,
        deletedAt = post.deletedAt,
        status = post.status
    )

    fun toEntity(
        request: CreatePostRequest,
        author: User,
        parentPost: Post?
    ) = Post(
        title = request.title,
        content = request.content,
        author = author,
        createdAt = Instant.now(),
        updatedAt = Instant.now(),
        status = "PUBLISHED"
    )
}