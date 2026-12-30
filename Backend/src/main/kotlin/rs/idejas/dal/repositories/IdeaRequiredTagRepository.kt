package rs.idejas.dal.repositories

import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import rs.idejas.dal.entities.IdeaRequiredTag
import rs.idejas.dal.entities.IdeaRequiredTagId

interface IdeaRequiredTagRepository : JpaRepository<IdeaRequiredTag, IdeaRequiredTagId> {
    @Query("select rt from IdeaRequiredTag rt join fetch rt.tag t where rt.id.ideaId in :ideaIds order by t.name")
    fun findAllWithTagByIdeaIds(ideaIds: Collection<Long>): List<IdeaRequiredTag>
}
