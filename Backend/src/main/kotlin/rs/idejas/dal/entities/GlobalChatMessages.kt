package rs.idejas.dal.entities

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "global_chat_messages")
class GlobalChatMessages {
    
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "user_id", nullable = false)
    lateinit var user: Users

    lateinit var content: String

    @field:Column(name = "created_at", nullable = false, length = 35)
    var createdAt: Instant? = null
}
