package rs.idejas.bl.services

import org.springframework.stereotype.Service
import rs.idejas.api.dto.tags.TagDTO
import rs.idejas.bl.mappers.TagMapper
import rs.idejas.dal.repositories.TagRepository

@Service
class TagService(
    private val tagRepository: TagRepository,
    private val tagMapper: TagMapper
) {
    fun getTags(): List<TagDTO> =
        tagRepository.findAllByOrderByName().map(tagMapper::toDTO)
}
