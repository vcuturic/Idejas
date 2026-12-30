package rs.idejas.bl.mappers

import org.springframework.stereotype.Component
import rs.idejas.api.dto.ideas.IdeaDetailsDTO
import rs.idejas.api.dto.ideas.IdeaMemberDTO
import rs.idejas.dal.entities.IdeaMember
import rs.idejas.dal.entities.Tag

@Component
class IdeaMapper(
    private val tagMapper: TagMapper,
    private val userMapper: UserMapper
) {
    fun toDetailsDTO(requiredTags: List<Tag>, members: List<IdeaMember>) = IdeaDetailsDTO(
        requiredTags = requiredTags.map(tagMapper::toDTO),
        members = members.map { IdeaMemberDTO(userMapper.toSummaryDTO(it.user), it.teamRole) }
    )
}
