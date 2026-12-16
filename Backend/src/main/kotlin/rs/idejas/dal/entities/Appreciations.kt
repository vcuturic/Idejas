package rs.idejas.dal.entities

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "appreciations")
class Appreciations {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "receiver_id")
    lateinit var receiver: Users

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "sender_id")
    lateinit var sender: Users

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "idea_id")
    lateinit var idea: Ideas

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "post_id")
    lateinit var post: Posts

    var description: String? = null

    @field:Column(name = "created_at", nullable = false)
    var createdAt: Instant? = null
}
