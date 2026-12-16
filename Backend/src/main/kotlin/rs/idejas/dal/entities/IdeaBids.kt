package rs.idejas.dal.entities

import jakarta.persistence.*
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "idea_bids")
class IdeaBids {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "bidder_id")
    lateinit var bidder: Users

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "listing_id")
    lateinit var ideaListing: IdeaListings

    @field:Column(precision = 12, scale = 2)
    lateinit var amount: BigDecimal

    @field:Column(name = "created_at", nullable = false, length = 35)
    var createdAt: Instant? = null
}
