package rs.idejas.api.dto.ideas

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateIdeaRequest(
    @field:Size(max = 50)
    val title: String?,
    @field:NotBlank
    val content: String,
    val requiredTagIds: Set<Long> = emptySet(),
    val memberIds: Set<Long> = emptySet()
)
