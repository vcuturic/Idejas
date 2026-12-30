package rs.idejas.api.controllers

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import rs.idejas.api.dto.tags.TagDTO
import rs.idejas.bl.services.TagService

@RestController
@RequestMapping("/api/tags")
class TagController(
    private val tagService: TagService
) {
    @GetMapping
    fun getTags(): List<TagDTO> = tagService.getTags()
}
