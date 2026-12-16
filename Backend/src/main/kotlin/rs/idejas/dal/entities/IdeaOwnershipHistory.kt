package rs.idejas.dal.entities

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "idea_ownership_history")
class IdeaOwnershipHistory {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "owner_id")
    lateinit var owner: Users

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "idea_id")
    lateinit var idea: Ideas

    @field:Column(name = "valid_from", length = 35)
    lateinit var validFrom: Instant

    @field:Column(name = "valid_to", length = 35)
    var validTo: Instant? = null
}
