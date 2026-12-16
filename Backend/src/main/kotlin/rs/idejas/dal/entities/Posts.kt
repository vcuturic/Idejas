package rs.idejas.dal.entities

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "posts")
class Posts {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "author_id")
    lateinit var author: Users

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "root_post_id")
    lateinit var rootPost: Posts

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "parent_post_id")
    lateinit var parentPost: Posts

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
    lateinit var idea: Ideas

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "post")
    var postVotes: MutableSet<PostVotes> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "post")
    var appreciations: MutableSet<Appreciations> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "rootPost")
    var rootPosts: MutableSet<Posts> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "parentPost")
    var parentPosts: MutableSet<Posts> = mutableSetOf()

    fun addVote(vote: PostVotes) {
        postVotes.add(vote)
        vote.post = this
    }

    fun removeVote(vote: PostVotes) {
        postVotes.remove(vote)
    }

    fun addAppreciation(appreciation: Appreciations) {
        appreciations.add(appreciation)
        appreciation.post = this
    }

    fun removeAppreciation(appreciation: Appreciations) {
        appreciations.remove(appreciation)
    }
}
