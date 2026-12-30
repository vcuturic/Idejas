package rs.idejas.api.controllers

import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import rs.idejas.api.dto.posts.CreatePostRequest
import rs.idejas.api.dto.posts.PostDTO
import rs.idejas.api.dto.posts.UpdatePostRequest
import rs.idejas.bl.services.PostService

@RestController
@RequestMapping("/api/posts")
class PostController(
    private var postService: PostService
) {
    @GetMapping
    fun getPosts() = postService.getPosts()

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createPost(
        @RequestBody @Valid request: CreatePostRequest
    ): PostDTO =
        postService.createPost(request, 1)

    @PutMapping("/{id}")
    fun updatePost(
        @PathVariable id: Long,
        @RequestBody @Valid request: UpdatePostRequest
    ): PostDTO =
        postService.updatePost(id, request)

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deletePost(@PathVariable id: Long) =
        postService.deletePost(id)
}
