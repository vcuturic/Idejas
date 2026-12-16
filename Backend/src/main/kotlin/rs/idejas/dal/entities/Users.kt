
package rs.idejas.dal.entities

import jakarta.persistence.*
import java.io.Serializable
import java.time.Instant

@Entity
@Table(name = "users")
class Users : Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @Column(name = "username", unique = true, length = 50)
    lateinit var username: String

    @Column(name = "umcn", unique = true, length = 20)
    var umcn: String? = null

    @Column(name = "email", unique = true, length = 50)
    var email: String? = null

    @Column(name = "password_hash")
    lateinit var passwordHash: String

    @Column(name = "display_name", length = 50)
    var displayName: String? = null

    var bio: String? = null

    @Column(name = "profile_picture_url")
    var profilePictureUrl: String? = null

    @Column(name = "created_at", nullable = false)
    var createdAt: Instant? = null

    @Column(name = "updated_at", nullable = false)
    var updatedAt: Instant? = null

    @Column(name = "is_active", nullable = false)
    var isActive: Boolean = true

    @Column(name = "is_banned", nullable = false)
    var isBanned: Boolean = false

    @Column(name = "is_online", nullable = false)
    var isOnline: Boolean = false

    @Column(name = "is_email_verified", nullable = false)
    var isEmailVerified: Boolean = false

    @Column(name = "is_phone_verified", nullable = false)
    var isPhoneVerified: Boolean = false

    @Column(name = "is_identity_verified", nullable = false)
    var isIdentityVerified: Boolean = false

    @Column(name = "email_verified_at")
    var emailVerifiedAt: Instant? = null

    @Column(name = "phone_verified_at")
    var phoneVerifiedAt: Instant? = null

    @Column(name = "identity_verified_at")
    var identityVerifiedAt: Instant? = null

    @Column(name = "last_seen_at")
    var lastSeenAt: Instant? = null

    @Column(length = 20)
    lateinit var role: String

    // Relationships

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "receiver")
    var appreciations: MutableSet<Appreciations> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sender")
    var appreciatedUsers: MutableSet<Appreciations> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "owner")
    var ideasOwned: MutableSet<Ideas> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "author")
    var posts: MutableSet<Posts> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "sender")
    var messagesSent: MutableSet<Messages> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "receiver")
    var messagesReceived: MutableSet<Messages> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "owner")
    var ideasOwnedPreviously: MutableSet<IdeaOwnershipHistory> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "user")
    var votedOnPosts: MutableSet<PostVotes> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "seller")
    var ideaListings: MutableSet<IdeaListings> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "bidder")
    var bidsOnIdeas: MutableSet<IdeaBids> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "user")
    var userPartOfTeams: MutableSet<IdeaMembers> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "user")
    var globalChatMessages: MutableSet<GlobalChatMessages> = mutableSetOf()

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "user")
    var userTags: MutableSet<UserTags> = mutableSetOf()
}
