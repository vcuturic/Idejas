package rs.idejas.dal.entities

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "user_tags")
class UserTags {

    @field:AttributeOverrides(
        AttributeOverride(name = "tagId", column = Column(name = "tag_id", nullable = false)),
        AttributeOverride(name = "userId", column = Column(name = "user_id", nullable = false))
    )

    @field:EmbeddedId
    var id: UserTagsId? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "tag_id", insertable = false, updatable = false)
    lateinit var tag: Tags

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "user_id", insertable = false, updatable = false)
    lateinit var user: Users

    @field:Column(name = "verification_status", nullable = false, length = 20)
    var verificationStatus: String = "SELF_DECLARED"

    @field:Column(name = "assigned_at", nullable = false, length = 35)
    var assignedAt: Instant? = null

    @field:Column(name = "verified_at", length = 35)
    var verifiedAt: Instant? = null
}
