package rs.idejas.bl.mappers

import org.springframework.stereotype.Component
import rs.idejas.api.dto.ideas.IdeaDetailsDTO
import rs.idejas.api.dto.posts.CreatePostRequest
import rs.idejas.api.dto.posts.PostDTO
import rs.idejas.dal.entities.Post
import rs.idejas.dal.entities.User
import java.time.Instant

@Component
class PostMapper(
    private val userMapper: UserMapper
) {
    fun toDTO(post: Post, idea: IdeaDetailsDTO?) = PostDTO(
        id = post.id!!,
        author = userMapper.toSummaryDTO(post.author),
        title = post.title,
        content = post.content,
        createdAt = post.createdAt!!,
        updatedAt = post.updatedAt!!,
        deletedAt = post.deletedAt,
        status = post.status,
        idea = idea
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