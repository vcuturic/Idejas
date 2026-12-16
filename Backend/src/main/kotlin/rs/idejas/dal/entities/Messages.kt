package rs.idejas.dal.entities

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "messages")
class Messages {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "sender_id")
    lateinit var sender: Users

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "receiver_id")
    lateinit var receiver: Users

    lateinit var content: String

    @field:Column(name = "created_at", nullable = false, length = 35)
    var createdAt: Instant? = null

    @field:Column(name = "read_at", length = 35)
    var readAt: Instant? = null
}
