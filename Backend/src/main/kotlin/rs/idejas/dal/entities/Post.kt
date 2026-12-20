package rs.idejas.dal.entities

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "posts")
class Post {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "author_id")
    lateinit var author: User

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "root_post_id")
    lateinit var rootPost: Post

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "parent_post_id")
    lateinit var parentPost: Post

    @field:Column(length = 50)
    var title: String? = null
    
    lateinit var content: String

    @field:Column(name = "created_at", nullable = false, length = 35)
    var createdAt: Instant? = null

    @field:Column(name = "updated_at", nullable = false, length = 35)
    var updatedAt: Instant? = null

    @field:Column(name = "deleted_at", length = 35)
    var deletedAt: Instant? = null

    @field:Column(length = 20)
    lateinit var status: String

    @field:OneToOne(fetch = FetchType.LAZY, mappedBy = "post")
    lateinit var idea: Idea

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "post")
    var postVotes: MutableSet<PostVote> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "post")
    var appreciations: MutableSet<Appreciation> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "rootPost")
    var rootPosts: MutableSet<Post> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentPost")
    var parentPosts: MutableSet<Post> = mutableSetOf()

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
