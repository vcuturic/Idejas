package rs.idejas.dal.entities

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "post_votes", uniqueConstraints = [UniqueConstraint(columnNames = ["post_id", "user_id"])])
class PostVote {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "user_id")
    lateinit var user: User

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "post_id")
    lateinit var post: Post

    @field:Column(name = "post_liked", nullable = false)
    var postLiked: Boolean = true

    @field:Column(name = "created_at", nullable = false, length = 35)
    var createdAt: Instant? = null
}
