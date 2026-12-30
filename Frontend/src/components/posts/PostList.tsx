
import { useEffect, useState } from 'react'
import type { Post } from '../../models/Post'
import { getPosts } from '../../services/PostService'
import PostCard from './PostCard/PostCard'

export default function PostList() {
    const [posts, setPosts] = useState<Post[]>([])
    const [isLoading, setIsLoading] = useState(true)
    const [error, setError] = useState<string | null>(null)

    useEffect(() => {
        let active = true

        async function loadPosts() {
            try {
                const data = await getPosts()

                if (active) {
                    setPosts(data)
                }
            } catch (err) {
                if (active) {
                    setError(
                        err instanceof Error
                            ? err.message
                            : 'Failed to fetch posts'
                    )
                }
            } finally {
                if (active) {
                    setIsLoading(false)
                }
            }
        }

        loadPosts()

        return () => {
            active = false
        }
    }, [])

    if (isLoading) {
        return <p>Loading posts...</p>
    }

    if (error) {
        return <p>{error}</p>
    }

    if (posts.length === 0) {
        return <p>No posts yet.</p>
    }

    return (
        <section>
            <h2>Posts</h2>

            {posts.map(post => (
                <PostCard key={post.id} post={post} />
            ))}
        </section>
    )
}
