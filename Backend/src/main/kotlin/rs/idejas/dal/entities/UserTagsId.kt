package rs.idejas.dal.entities

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import java.io.Serializable

@Embeddable
data class UserTagsId (
    @field:Column(name = "tag_id", nullable = false)
    var tagId: Long = 0,

    @field:Column(name = "user_id", nullable = false)
    var userId: Long = 0
) : Serializable