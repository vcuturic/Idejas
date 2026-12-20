package rs.idejas.dal.entities

import jakarta.persistence.*

@Entity
@Table(name = "idea_required_tags")
class IdeaRequiredTag {

    @field:AttributeOverrides(
        AttributeOverride(name = "ideaId", column = Column(name = "idea_id", nullable = false)),
        AttributeOverride(name = "tagId", column = Column(name = "tag_id", nullable = false))
    )
    @field:EmbeddedId
    var id: IdeaRequiredTagId? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "tag_id", insertable = false, updatable = false)
    lateinit var tag: Tag

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "idea_id", insertable = false, updatable = false)
    lateinit var idea: Idea

    @field:Column(name = "min_verification", length = 30)
    lateinit var minVerification: String

    @field:Column(name = "min_qualification", length = 30)
    lateinit var minQualification: String
}
