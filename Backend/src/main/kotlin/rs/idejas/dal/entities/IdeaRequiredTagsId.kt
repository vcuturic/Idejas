package rs.idejas.dal.entities

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import java.io.Serializable

@Embeddable
class IdeaRequiredTagsId (
    @field:Column(name = "idea_id", nullable = false)
    var ideaId: Long = 0,

    @field:Column(name = "tag_id", nullable = false)
    var tagId: Long = 0
) : Serializable
