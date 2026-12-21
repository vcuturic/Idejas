
package rs.idejas.dal.entities

import jakarta.persistence.*
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes
import java.time.Instant

@Entity
@Table(name = "posts")
class Post(

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "author_id")
    var author: User,

    @field:JdbcTypeCode(SqlTypes.JSON)
    @field:Column(nullable = false, columnDefinition = "jsonb")
    var content: String,

    @field:Column(length = 50)
    var title: String? = null,

    @field:Column(name = "created_at", nullable = false)
    var createdAt: Instant? = null,

    @field:Column(name = "updated_at", nullable = false)
    var updatedAt: Instant? = null,

    @field:Column(name = "deleted_at")
    var deletedAt: Instant? = null,

    @field:Column(length = 20, nullable = false)
    var status: String = "PUBLISHED"

) {
    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:OneToOne(fetch = FetchType.LAZY, mappedBy = "post")
    lateinit var idea: Idea

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "post")
    var postVotes: MutableSet<PostVote> = mutableSetOf()

    @field:OneToMany(fetch = FetchType.LAZY, mappedBy = "post")
    var appreciations: MutableSet<Appreciation> = mutableSetOf()

    fun addVote(vote: PostVote) {
        postVotes.add(vote)
        vote.post = this
    }

    fun removeVote(vote: PostVote) {
        postVotes.remove(vote)
    }

    fun addAppreciation(appreciation: Appreciation) {
        appreciations.add(appreciation)
        appreciation.post = this
    }

    fun removeAppreciation(appreciation: Appreciation) {
        appreciations.remove(appreciation)
    }
}
