package rs.idejas.api.controllers

import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import rs.idejas.api.dto.ideas.CreateIdeaRequest
import rs.idejas.api.dto.posts.PostDTO
import rs.idejas.bl.services.IdeaService

@RestController
@RequestMapping("/api/ideas")
class IdeaController(
    private val ideaService: IdeaService
) {
    // Hardcoded user until there is authentication, as in PostController.
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createIdea(
        @RequestBody @Valid request: CreateIdeaRequest
    ): PostDTO =
        ideaService.createIdea(request, 1)
}
