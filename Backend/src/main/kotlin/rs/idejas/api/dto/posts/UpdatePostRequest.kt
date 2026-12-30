package rs.idejas.api.dto.posts

import jakarta.validation.constraints.Size

data class UpdatePostRequest(
    @field:Size(max = 50)
    val title: String?,
    val content: String
)
