package rs.idejas.dal.repositories

import org.springframework.data.jpa.repository.JpaRepository
import rs.idejas.dal.entities.Users

interface UserRepository : JpaRepository<Users, Long>
