
package rs.idejas.dal.entities

import jakarta.persistence.*

@Entity
@Table(name = "ideas")
class Idea {

    @field:Id
    var id: Long? = null

    @field:MapsId
    @field:OneToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "id")
    lateinit var post: Post

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "owner_id")
    lateinit var owner: User

    @field:Column(name = "min_verification_level", nullable = false)
    var minVerificationLevel: Short = 0

    // Relationships

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "idea")
    var appreciations: MutableSet<Appreciation> = mutableSetOf()

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "idea")
    var ideaOwnershipHistories: MutableSet<IdeaOwnershipHistory> = mutableSetOf()

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "idea")
    var ideaMembers: MutableSet<IdeaMember> = mutableSetOf()

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "idea")
    var ideaRequiredTags: MutableSet<IdeaRequiredTag> = mutableSetOf()

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "idea")
    var ideaListings: MutableSet<IdeaListing> = mutableSetOf()
}
