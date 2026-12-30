package rs.idejas.bl.services

import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException
import rs.idejas.api.dto.ideas.CreateIdeaRequest
import rs.idejas.api.dto.ideas.IdeaDetailsDTO
import rs.idejas.api.dto.posts.CreatePostRequest
import rs.idejas.api.dto.posts.PostDTO
import rs.idejas.bl.mappers.IdeaMapper
import rs.idejas.bl.mappers.PostMapper
import rs.idejas.dal.entities.Idea
import rs.idejas.dal.entities.IdeaMember
import rs.idejas.dal.entities.IdeaRequiredTag
import rs.idejas.dal.entities.IdeaRequiredTagId
import rs.idejas.dal.entities.Tag
import rs.idejas.dal.entities.User
import rs.idejas.dal.repositories.IdeaMemberRepository
import rs.idejas.dal.repositories.IdeaRepository
import rs.idejas.dal.repositories.IdeaRequiredTagRepository
import rs.idejas.dal.repositories.PostRepository
import rs.idejas.dal.repositories.TagRepository
import rs.idejas.dal.repositories.UserRepository
import java.time.Instant

@Service
class IdeaService(
    private val ideaRepository: IdeaRepository,
    private val ideaMemberRepository: IdeaMemberRepository,
    private val ideaRequiredTagRepository: IdeaRequiredTagRepository,
    private val postRepository: PostRepository,
    private val tagRepository: TagRepository,
    private val userRepository: UserRepository,
    private val ideaMapper: IdeaMapper,
    private val postMapper: PostMapper
) {
    /** Creates the post, the idea that extends it, its required tags and its team in one transaction. */
    @Transactional
    fun createIdea(request: CreateIdeaRequest, authorId: Long): PostDTO {
        val author = userRepository.findById(authorId)
            .orElseThrow { RuntimeException("User not found") }
        val tags = findTags(request.requiredTagIds)
        // The author joins as the owner, so ignore them if they are also listed as a member.
        val contributors = findUsers(request.memberIds - authorId)

        val post = postRepository.save(
            postMapper.toEntity(CreatePostRequest(request.title, request.content), author, null)
        )
        val idea = ideaRepository.save(Idea().apply {
            this.post = post
            owner = author
            minVerificationLevel = 1
        })

        ideaRequiredTagRepository.saveAll(tags.map { requiredTag(idea, it) })
        val members = ideaMemberRepository.saveAll(
            listOf(member(idea, author, "OWNER")) + contributors.map { member(idea, it, "CONTRIBUTOR") }
        )

        return postMapper.toDTO(post, ideaMapper.toDetailsDTO(tags, members))
    }

    /** Returns details by post id. Posts that are not ideas are left out. */
    @Transactional(readOnly = true)
    fun getDetails(postIds: Collection<Long>): Map<Long, IdeaDetailsDTO> {
        if (postIds.isEmpty()) {
            return emptyMap()
        }

        val ideaIds = ideaRepository.findIdsIn(postIds)
        val tags = ideaRequiredTagRepository.findAllWithTagByIdeaIds(ideaIds).groupBy { it.id!!.ideaId }
        val members = ideaMemberRepository.findAllWithUserByIdeaIds(ideaIds).groupBy { it.idea.id!! }

        return ideaIds.associateWith { id ->
            ideaMapper.toDetailsDTO(tags[id].orEmpty().map { it.tag }, members[id].orEmpty())
        }
    }

    private fun findTags(ids: Set<Long>): List<Tag> =
        tagRepository.findAllById(ids).also { requireAllFound(it.size, ids, "tag") }.sortedBy { it.name }

    private fun findUsers(ids: Set<Long>): List<User> =
        userRepository.findAllById(ids).also { requireAllFound(it.size, ids, "member") }

    private fun requireAllFound(found: Int, ids: Set<Long>, name: String) {
        if (found != ids.size) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "At least one $name does not exist")
        }
    }

    private fun requiredTag(idea: Idea, tag: Tag) = IdeaRequiredTag().apply {
        id = IdeaRequiredTagId(idea.id!!, tag.id!!)
        this.idea = idea
        this.tag = tag
        minVerification = "SELF_DECLARED"
        minQualification = "OTHER"
    }

    private fun member(idea: Idea, user: User, role: String) = IdeaMember().apply {
        this.idea = idea
        this.user = user
        teamRole = role
        joinedAt = Instant.now()
    }
}
