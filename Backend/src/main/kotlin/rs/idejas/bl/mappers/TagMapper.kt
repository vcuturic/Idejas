package rs.idejas.bl.mappers

import org.springframework.stereotype.Component
import rs.idejas.api.dto.tags.TagDTO
import rs.idejas.dal.entities.Tag

@Component
class TagMapper {
    fun toDTO(tag: Tag) = TagDTO(
        id = tag.id!!,
        name = tag.name
    )
}
