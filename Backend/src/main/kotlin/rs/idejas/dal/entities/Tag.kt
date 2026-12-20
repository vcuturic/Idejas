package rs.idejas.dal.entities

import jakarta.persistence.*

@Entity
@Table(name = "tags")
class Tag {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:Column(name = "name", unique = true, length = 30)
    lateinit var name: String

    @field:Column(name = "qualification_level", length = 30)
    lateinit var qualificationLevel: String

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tag")
    var userTags: MutableSet<UserTag> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tag")
    var ideaRequiredTags: MutableSet<IdeaRequiredTag> = mutableSetOf()
}
