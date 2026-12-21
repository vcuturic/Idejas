import { useState } from 'react'
import type { SubmitEvent } from 'react'
import { useEditor, EditorContent } from '@tiptap/react'
import StarterKit from '@tiptap/starter-kit'
import { createPost } from '../../../services/PostService'

export default function PostEditor() {
    const [title, setTitle] = useState('')
    const [isSubmitting, setIsSubmitting] = useState(false)
    const [error, setError] = useState<string | null>(null)
    const [success, setSuccess] = useState(false)

    const editor = useEditor({
        extensions: [StarterKit],
        content: '<p></p>',
    })

    async function handleSubmit(event: SubmitEvent<HTMLFormElement>) {
        event.preventDefault()

        if (!editor || isSubmitting) {
            return
        }

        setIsSubmitting(true)
        setError(null)
        setSuccess(false)

        try {
            await createPost({
                title: title.trim() || null,
                content: JSON.stringify(editor.getJSON()),
            })

            setTitle('')
            editor.commands.clearContent()
            setSuccess(true)
        } catch (err) {
            setError(
                err instanceof Error ? err.message : 'Failed to create post'
            )
        } finally {
            setIsSubmitting(false)
        }
    }

    if (!editor) {
        return null
    }

    return (
        <form onSubmit={handleSubmit}>
            <input
                type="text"
                placeholder="Post title"
                value={title}
                onChange={(event) => setTitle(event.target.value)}
            />

            <div>
                <button type="button" onClick={() => editor.chain().focus().toggleBold().run()}>
                    Bold
                </button>

                <button type="button" onClick={() => editor.chain().focus().toggleItalic().run()}>
                    Italic
                </button>

                <button type="button" onClick={() => editor.chain().focus().toggleBulletList().run()}>
                    Bullet list
                </button>

                <button type="button" onClick={() => editor.chain().focus().toggleOrderedList().run()}>
                    Numbered list
                </button>

                <button type="button" onClick={() => editor.chain().focus().undo().run()}>
                    Undo
                </button>

                <button type="button" onClick={() => editor.chain().focus().redo().run()}>
                    Redo
                </button>
            </div>

            <EditorContent editor={editor} />

            <button type="submit" disabled={isSubmitting}>
                {isSubmitting ? 'Publishing...' : 'Publish'}
            </button>

            {error && <p>{error}</p>}
            {success && <p>Post published successfully!</p>}
        </form>
    )
}