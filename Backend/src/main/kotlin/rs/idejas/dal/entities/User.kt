
package rs.idejas.dal.entities

import jakarta.persistence.*
import java.time.Instant

@Entity
@Table(name = "users")
class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:Column(name = "username", unique = true, length = 50)
    lateinit var username: String

    @field:Column(name = "umcn", unique = true, length = 20)
    var umcn: String? = null

    @field:Column(name = "email", unique = true, length = 50)
    var email: String? = null

    @field:Column(name = "password_hash")
    lateinit var passwordHash: String

    @field:Column(name = "display_name", length = 50)
    var displayName: String? = null

    var bio: String? = null

    @field:Column(name = "profile_picture_url")
    var profilePictureUrl: String? = null

    @field:Column(name = "created_at", nullable = false)
    var createdAt: Instant? = null

    @field:Column(name = "updated_at", nullable = false)
    var updatedAt: Instant? = null

    @field:Column(name = "is_active", nullable = false)
    var isActive: Boolean = true

    @field:Column(name = "is_banned", nullable = false)
    var isBanned: Boolean = false

    @field:Column(name = "is_online", nullable = false)
    var isOnline: Boolean = false

    @field:Column(name = "is_email_verified", nullable = false)
    var isEmailVerified: Boolean = false

    @field:Column(name = "is_phone_verified", nullable = false)
    var isPhoneVerified: Boolean = false

    @field:Column(name = "is_identity_verified", nullable = false)
    var isIdentityVerified: Boolean = false

    @field:Column(name = "email_verified_at")
    var emailVerifiedAt: Instant? = null

    @field:Column(name = "phone_verified_at")
    var phoneVerifiedAt: Instant? = null

    @field:Column(name = "identity_verified_at")
    var identityVerifiedAt: Instant? = null

    @field:Column(name = "last_seen_at")
    var lastSeenAt: Instant? = null

    @field:Column(length = 20)
    lateinit var role: String

    // Relationships

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "receiver")
    var appreciations: MutableSet<Appreciation> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sender")
    var appreciatedUsers: MutableSet<Appreciation> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "owner")
    var ideasOwned: MutableSet<Idea> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "author")
    var posts: MutableSet<Post> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sender")
    var messagesSent: MutableSet<Message> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "receiver")
    var messagesReceived: MutableSet<Message> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "owner")
    var ideasOwnedPreviously: MutableSet<IdeaOwnershipHistory> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "user")
    var votedOnPosts: MutableSet<PostVote> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "seller")
    var ideaListings: MutableSet<IdeaListing> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "bidder")
    var bidsOnIdeas: MutableSet<IdeaBid> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "user")
    var userPartOfTeams: MutableSet<IdeaMember> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "user")
    var globalChatMessages: MutableSet<GlobalChatMessage> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "user")
    var userTags: MutableSet<UserTag> = mutableSetOf()
}
