package rs.idejas.dal.entities

import jakarta.persistence.*

@Entity
@Table(name = "tags")
class Tags {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:Column(name = "name", unique = true, length = 30)
    lateinit var name: String

    @field:Column(name = "qualification_level", length = 30)
    lateinit var qualificationLevel: String

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tag")
    var userTags: MutableSet<UserTags> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "tag")
    var ideaRequiredTags: MutableSet<IdeaRequiredTags> = mutableSetOf()
}
