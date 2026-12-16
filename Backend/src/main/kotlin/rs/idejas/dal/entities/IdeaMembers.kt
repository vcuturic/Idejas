package rs.idejas.dal.entities

import jakarta.persistence.*
import java.sql.Timestamp
import java.time.Instant

@Entity
@Table(name = "idea_members")
class IdeaMembers  {

    @field:Id
    @field:GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "user_id")
    lateinit var user: Users

    @field:ManyToOne(fetch = FetchType.LAZY)
    @field:JoinColumn(name = "idea_id")
    lateinit var idea: Ideas

    @field:Column(name = "team_role", length = 30)
    lateinit var teamRole: String

    @field:Column(name = "joined_at", nullable = false, length = 35)
    var joinedAt: Instant? = null
}
