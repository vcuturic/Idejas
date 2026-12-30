package rs.idejas.dal.repositories

import org.springframework.data.jpa.repository.EntityGraph
import org.springframework.data.jpa.repository.JpaRepository
import rs.idejas.dal.entities.Post

interface PostRepository : JpaRepository<Post, Long> {
    @EntityGraph(attributePaths = ["author"])
    fun findAllByDeletedAtIsNull(): List<Post>

    fun findByIdAndDeletedAtIsNull(id: Long): Post?
}
