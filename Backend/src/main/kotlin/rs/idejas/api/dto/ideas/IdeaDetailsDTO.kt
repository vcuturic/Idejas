package rs.idejas.api.dto.ideas

import rs.idejas.api.dto.tags.TagDTO

data class IdeaDetailsDTO(
    val requiredTags: List<TagDTO>,
    val members: List<IdeaMemberDTO>
)
