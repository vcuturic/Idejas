package rs.idejas.dal.entities

import jakarta.persistence.*
import java.time.OffsetDateTime

@Entity
@Table(name = "users")
class User(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false, unique = true, length = 50)
    var username: String,

    @Column(unique = true, length = 20)
    var umcn: String? = null,

    @Column(nullable = false, unique = true, length = 50)
    var email: String,

    @Column(name = "password_hash", nullable = false)
    var passwordHash: String,

    @Column(name = "display_name", length = 50)
    var displayName: String? = null,

    var bio: String? = null,

    @Column(name = "profile_picture_url")
    var profilePictureUrl: String? = null,

    @Column(name = "created_at", nullable = false)
    var createdAt: OffsetDateTime? = null,

    @Column(name = "updated_at", nullable = false)
    var updatedAt: OffsetDateTime? = null,

    @Column(name = "is_active", nullable = false)
    var isActive: Boolean = true,

    @Column(name = "is_banned", nullable = false)
    var isBanned: Boolean = false,

    @Column(name = "is_online", nullable = false)
    var isOnline: Boolean = false,

    @Column(name = "is_email_verified", nullable = false)
    var isEmailVerified: Boolean = false,

    @Column(name = "is_phone_verified", nullable = false)
    var isPhoneVerified: Boolean = false,

    @Column(name = "is_identity_verified", nullable = false)
    var isIdentityVerified: Boolean = false,

    @Column(name = "email_verified_at")
    var emailVerifiedAt: OffsetDateTime? = null,

    @Column(name = "phone_verified_at")
    var phoneVerifiedAt: OffsetDateTime? = null,

    @Column(name = "identity_verified_at")
    var identityVerifiedAt: OffsetDateTime? = null,

    @Column(name = "last_seen_at")
    var lastSeenAt: OffsetDateTime? = null,

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    var role: UserRole = UserRole.USER
)

enum class UserRole {
    USER,
    MODERATOR,
    ADMIN
}
