package rs.idejas.dal.entities

import jakarta.persistence.*
import java.io.Serializable
import java.time.Instant

@Entity
@Table(name = "flyway_schema_history")
class FlywaySchemaHistory : Serializable {

    @field:Id
    @field:Column(name = "installed_rank", unique = true, nullable = false)
    var installedRank: Int = 0

    @field:Column(length = 50)
    var version: String? = null

    @field:Column(name = "description", nullable = false, length = 200)
    var description: String? = null

    @field:Column(name = "type", nullable = false, length = 20)
    var type: String? = null

    @field:Column(name = "script", nullable = false, length = 1000)
    var script: String? = null

    @field:Column(name = "checksum")
    var checksum: Int? = null

    @field:Column(name = "installed_by", nullable = false, length = 100)
    var installedBy: String? = null

    @field:Column(name = "installed_on", nullable = false, length = 29)
    var installedOn: Instant? = null

    @field:Column(name = "execution_time", nullable = false)
    var executionTime: Int = 0

    @field:Column(name = "success", nullable = false)
    var isSuccess: Boolean = false
}
