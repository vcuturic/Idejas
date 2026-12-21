
import { useEditor, EditorContent } from '@tiptap/react'
import StarterKit from '@tiptap/starter-kit'
import type { Post } from '../../models/Post'

interface Props {
    post: Post
}

export default function PostCard({ post }: Props) {
    const editor = useEditor({
        extensions: [StarterKit],
        content: JSON.parse(post.content),
        editable: false,
    })

    return (
        <article>
            <h3>{post.title || 'Untitled post'}</h3>

            <p>
                {/* By {post.author.username} ·{' '} */}
                <p>By me </p>
                {new Date(post.createdAt).toLocaleString()}
            </p>

            {editor && <EditorContent editor={editor} />}
        </article>
    )
}
