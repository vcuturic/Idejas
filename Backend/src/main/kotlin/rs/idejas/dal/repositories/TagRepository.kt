package rs.idejas.dal.repositories

import org.springframework.data.jpa.repository.JpaRepository
import rs.idejas.dal.entities.Tag

interface TagRepository : JpaRepository<Tag, Long> {
    fun findAllByOrderByName(): List<Tag>
}
