package rs.idejas.dal.entities

import jakarta.persistence.*

@Entity
@Table(name = "idea_required_tags")
class IdeaRequiredTags {

    @field:AttributeOverrides(
        AttributeOverride(name = "ideaId", column = Column(name = "idea_id", nullable = false)),
        AttributeOverride(name = "tagId", column = Column(name = "tag_id", nullable = false))
    )
    @field:EmbeddedId
    var id: IdeaRequiredTagsId? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "tag_id", insertable = false, updatable = false)
    lateinit var tag: Tags

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "idea_id", insertable = false, updatable = false)
    lateinit var idea: Ideas

    @field:Column(name = "min_verification", length = 30)
    lateinit var minVerification: String

    @field:Column(name = "min_qualification", length = 30)
    lateinit var minQualification: String
}
