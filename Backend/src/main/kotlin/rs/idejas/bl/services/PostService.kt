package rs.idejas.bl.services

import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException
import rs.idejas.api.dto.posts.CreatePostRequest
import rs.idejas.api.dto.posts.PostDTO
import rs.idejas.api.dto.posts.UpdatePostRequest
import rs.idejas.bl.mappers.PostMapper
import rs.idejas.dal.entities.Post
import rs.idejas.dal.repositories.PostRepository
import rs.idejas.dal.repositories.UserRepository
import java.time.Instant

@Service
class PostService (
    private val postRepository: PostRepository,
    private val userRepository: UserRepository,
    private val postMapper: PostMapper,
    private val ideaService: IdeaService
){
    @Transactional(readOnly = true)
    fun getPosts(): List<PostDTO> {
        val posts = postRepository.findAllByDeletedAtIsNull()
        val ideas = ideaService.getDetails(posts.map { it.id!! })

        return posts.map { postMapper.toDTO(it, ideas[it.id]) }
    }

    fun createPost(request: CreatePostRequest, authorId: Long): PostDTO {
        val author = userRepository.findById(authorId)
            .orElseThrow { RuntimeException("User not found") }

        val post = postMapper.toEntity(request, author, null)

        val savedPost = postRepository.save(post)

        return postMapper.toDTO(savedPost, null)
    }

    @Transactional
    fun updatePost(id: Long, request: UpdatePostRequest): PostDTO {
        val post = findActivePost(id)

        post.title = request.title
        post.content = request.content
        post.updatedAt = Instant.now()

        return postMapper.toDTO(postRepository.save(post), ideaService.getDetails(listOf(id))[id])
    }

    fun deletePost(id: Long) {
        val post = findActivePost(id)

        post.deletedAt = Instant.now()

        postRepository.save(post)
    }

    private fun findActivePost(id: Long): Post =
        postRepository.findByIdAndDeletedAtIsNull(id)
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found")
}
