package rs.idejas.dal.repositories

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import rs.idejas.dal.entities.IdeaMember

interface IdeaMemberRepository : JpaRepository<IdeaMember, Long> {
    @Query("select m from IdeaMember m join fetch m.user where m.idea.id in :ideaIds order by m.id")
    fun findAllWithUserByIdeaIds(ideaIds: Collection<Long>): List<IdeaMember>
}
