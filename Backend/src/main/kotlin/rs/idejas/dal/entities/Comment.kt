package rs.idejas.dal.entities

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "comments")
class Comment(
    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "post_id", nullable = false)
    var post: Post,

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "author_id", nullable = false)
    var author: User,

    @field:Column(nullable = false)
    var content: String,

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "parent_id")
    var parent: Comment? = null,

    @field:Column(name = "created_at", nullable = false)
    var createdAt: Instant? = null,

    @field:Column(name = "updated_at", nullable = false)
    var updatedAt: Instant? = null,

    @field:Column(name = "deleted_at")
    var deletedAt: Instant? = null
) {
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:OneToMany(mappedBy = "parent", fetch = FetchType.LAZY)
    var replies: MutableSet<Comment> = mutableSetOf()

    fun addReply(reply: Comment) {
        replies.add(reply)
        reply.parent = this
    }

    fun removeReply(reply: Comment) {
        replies.remove(reply)
        reply.parent = null
    }
}