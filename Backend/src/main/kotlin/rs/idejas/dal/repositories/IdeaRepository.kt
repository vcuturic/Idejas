package rs.idejas.dal.repositories

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import rs.idejas.dal.entities.Idea

interface IdeaRepository : JpaRepository<Idea, Long> {
    @Query("select i.id from Idea i where i.id in :ids")
    fun findIdsIn(ids: Collection<Long>): List<Long>
}
