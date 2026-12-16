package rs.idejas.dal.entities

import jakarta.persistence.*
import java.io.Serializable
import java.math.BigDecimal
import java.sql.Timestamp
import java.time.Instant

@Entity
@Table(name = "idea_listings")
class IdeaListings {
    
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "seller_id")
    lateinit var seller: Users

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "idea_id")
    lateinit var idea: Ideas

    @field:Column(name = "starting_price", precision = 12, scale = 2)
    lateinit var startingPrice: BigDecimal

    @field:Column(name = "fixed_price", precision = 12, scale = 2)
    lateinit var fixedPrice: BigDecimal

    @field:Column(length = 3)
    lateinit var currency: String

    @field:Column(length = 20)
    lateinit var status: String

    @field:Column(name = "created_at", nullable = false, length = 35)
    var createdAt: Instant? = null

    @field:Column(name = "expires_at", length = 35)
    lateinit var expiresAt: Instant

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "ideaListing")
    var ideaBids: MutableSet<IdeaBids> = mutableSetOf()

    fun addBid(bid: IdeaBids) {
        ideaBids.add(bid)
        bid.ideaListing = this
    }

    fun removeBid(bid: IdeaBids) {
        ideaBids.remove(bid)
    }
}
