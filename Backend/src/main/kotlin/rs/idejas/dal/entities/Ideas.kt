
package rs.idejas.dal.entities

import jakarta.persistence.*

@Entity
@Table(name = "ideas")
class Ideas {

    @field:Id
    var id: Long? = null

    @field:MapsId
    @field:OneToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "id")
    lateinit var post: Posts

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "owner_id")
    lateinit var owner: Users

    @field:Column(name = "min_verification_level", nullable = false)
    var minVerificationLevel: Short = 0

    // Relationships

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "idea")
    var appreciations: MutableSet<Appreciations> = mutableSetOf()

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "idea")
    var ideaOwnershipHistories: MutableSet<IdeaOwnershipHistory> = mutableSetOf()

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "idea")
    var ideaMembers: MutableSet<IdeaMembers> = mutableSetOf()

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "idea")
    var ideaRequiredTags: MutableSet<IdeaRequiredTags> = mutableSetOf()

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "idea")
    var ideaListings: MutableSet<IdeaListings> = mutableSetOf()
}
