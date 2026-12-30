import { useEditor, EditorContent } from '@tiptap/react'
import { Avatar } from '@primereact/ui/avatar'
import { AvatarGroup } from '@primereact/ui/avatargroup'
import { Card } from '@primereact/ui/card'
import { Tag } from '@primereact/ui/tag'
import type { Post } from '../../../models/Post'
import { postExtensions } from '../postExtensions'
import PostVotes from './PostVotes'
import UserAvatar from './UserAvatar'
import './PostCard.css'

const MAX_VISIBLE_MEMBERS = 5

interface Props {
    post: Post
}

export default function PostCard({ post }: Props) {
    const editor = useEditor({
        extensions: postExtensions,
        content: JSON.parse(post.content),
        editable: false,
    })

    const { author, idea } = post
    const members = idea?.members.map(member => member.user) ?? []
    const visibleMembers = members.slice(0, MAX_VISIBLE_MEMBERS)
    const hiddenMembers = members.slice(MAX_VISIBLE_MEMBERS)

    return (
        <Card.Root className="post-card">
            <Card.Body className="post-card-body">
                <aside className="post-card-author">
                    <UserAvatar user={author} size="xlarge" />
                    <strong className="post-card-username">{author.username}</strong>
                    {author.role === 'ADMIN' && <Tag severity="danger">Admin</Tag>}
                    {author.role === 'MODERATOR' && <Tag severity="info">Moderator</Tag>}
                    {/* Placeholder until users have XP. */}
                    <div className="post-card-level">Beginner</div>
                </aside>

                <div className="post-card-main">
                    <Card.Caption>
                        <Card.Title as="h3" className="post-card-title">
                            {post.title || 'Untitled post'}
                        </Card.Title>
                        <Card.Subtitle>
                            <time dateTime={post.createdAt}>
                                {new Date(post.createdAt).toLocaleString()}
                            </time>
                        </Card.Subtitle>
                    </Card.Caption>

                    <Card.Content className="post-card-content">
                        <EditorContent editor={editor} />
                    </Card.Content>

                    <Card.Footer className="post-card-footer">
                        <div className="post-card-tags">
                            {idea?.requiredTags.map(tag => (
                                <Tag key={tag.id} severity="secondary" rounded>{tag.name}</Tag>
                            ))}
                        </div>

                        {idea && (
                            <AvatarGroup>
                                {visibleMembers.map(user => (
                                    <UserAvatar key={user.id} user={user} />
                                ))}
                                {hiddenMembers.length > 0 && (
                                    <Avatar.Root
                                        shape="circle"
                                        title={hiddenMembers.map(user => user.username).join(', ')}
                                    >
                                        <Avatar.Fallback>...</Avatar.Fallback>
                                    </Avatar.Root>
                                )}
                            </AvatarGroup>
                        )}

                        <PostVotes />
                    </Card.Footer>
                </div>
            </Card.Body>
        </Card.Root>
    )
}
