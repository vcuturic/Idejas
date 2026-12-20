package rs.idejas.bl.services

import org.springframework.stereotype.Service
import rs.idejas.api.dto.posts.CreatePostRequest
import rs.idejas.api.dto.posts.PostDTO
import rs.idejas.bl.mappers.PostMapper
import rs.idejas.dal.repositories.PostRepository
import rs.idejas.dal.repositories.UserRepository

@Service
class PostService (
    private val postRepository: PostRepository,
    private val userRepository: UserRepository,
    private val postMapper: PostMapper
){
    fun getPosts(): List<PostDTO> =
        postRepository.findAll().map(postMapper::toDTO)

    fun createPost(request: CreatePostRequest, authorId: Long): PostDTO {
        val author = userRepository.findById(authorId)
            .orElseThrow { RuntimeException("User not found") }

        val post = postMapper.toEntity(request, author, null)

        val savedPost = postRepository.save(post)

        return postMapper.toDTO(savedPost)
    }
}