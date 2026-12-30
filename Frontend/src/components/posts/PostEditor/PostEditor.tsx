import { useState } from 'react'
import type { ChangeEvent, SubmitEvent } from 'react'
import { useEditor, useEditorState, EditorContent } from '@tiptap/react'
import { FileEdit, Lightbulb, Send } from '@primeicons/react'
import { Button } from '@primereact/ui/button'
import { InputText } from '@primereact/ui/inputtext'
import { Message } from '@primereact/ui/message'
import { createIdea } from '../../../services/IdeaService'
import { createPost } from '../../../services/PostService'
import { postExtensions } from '../postExtensions'
import EditorToolbar from './EditorToolbar'
import IdeaFields from './IdeaFields'
import './PostEditor.css'

// posts.title is VARCHAR(50).
const MAX_TITLE_LENGTH = 50

type PostType = 'post' | 'idea'

interface Props {
    onPublished: () => void
}

export default function PostEditor({ onPublished }: Props) {
    const [postType, setPostType] = useState<PostType>('post')
    const [title, setTitle] = useState('')
    const [requiredTagIds, setRequiredTagIds] = useState<number[]>([])
    const [memberIds, setMemberIds] = useState<number[]>([])
    const [isSubmitting, setIsSubmitting] = useState(false)
    const [error, setError] = useState<string | null>(null)
    const [success, setSuccess] = useState(false)

    const editor = useEditor({
        extensions: postExtensions,
        editorProps: { attributes: { 'aria-label': 'Post content' } },
        onUpdate: () => setSuccess(false),
    })

    const isEmpty = useEditorState({
        editor,
        selector: ({ editor }) => editor.getText().trim() === '',
    })

    const isIdea = postType === 'idea'
    const canPublish = !isEmpty && !isSubmitting

    function changePostType(type: PostType) {
        setPostType(type)
        setError(null)
        setSuccess(false)
    }

    async function handleSubmit(event: SubmitEvent<HTMLFormElement>) {
        event.preventDefault()

        if (!canPublish) {
            return
        }

        setIsSubmitting(true)
        setError(null)
        setSuccess(false)

        try {
            const post = {
                title: title.trim() || null,
                content: JSON.stringify(editor.getJSON()),
            }

            if (isIdea) {
                await createIdea({ ...post, requiredTagIds, memberIds })
                setRequiredTagIds([])
                setMemberIds([])
            } else {
                await createPost(post)
            }

            setTitle('')
            editor.commands.clearContent()
            setSuccess(true)
            onPublished()
        } catch (err) {
            setError(
                err instanceof Error ? err.message : 'Failed to publish'
            )
        } finally {
            setIsSubmitting(false)
        }
    }

    return (
        <form className="post-editor" onSubmit={handleSubmit}>
            <div className="post-editor-types" role="group" aria-label="Post type">
                <Button
                    type="button"
                    variant={isIdea ? 'outlined' : undefined}
                    aria-pressed={!isIdea}
                    onClick={() => changePostType('post')}
                >
                    <FileEdit /> Post
                </Button>
                <Button
                    type="button"
                    variant={isIdea ? undefined : 'outlined'}
                    aria-pressed={isIdea}
                    onClick={() => changePostType('idea')}
                >
                    <Lightbulb /> Idea
                </Button>
            </div>

            <div className="post-editor-field">
                <label className="post-editor-label" htmlFor="post-title">
                    Title
                    <span className="post-editor-counter">{title.length}/{MAX_TITLE_LENGTH}</span>
                </label>
                <InputText
                    id="post-title"
                    fluid
                    size="large"
                    maxLength={MAX_TITLE_LENGTH}
                    placeholder={isIdea ? 'Name your idea' : 'Post title'}
                    value={title}
                    onChange={(event: ChangeEvent<HTMLInputElement>) => setTitle(event.currentTarget.value)}
                />
            </div>

            <div className="editor-box">
                <EditorToolbar editor={editor} />
                <EditorContent editor={editor} />
            </div>

            {isIdea && (
                <IdeaFields
                    requiredTagIds={requiredTagIds}
                    onRequiredTagIdsChange={setRequiredTagIds}
                    memberIds={memberIds}
                    onMemberIdsChange={setMemberIds}
                />
            )}

            <div className="post-editor-actions">
                <div role="status">
                    {error && (
                        <Message.Root severity="error">
                            <Message.Content><Message.Text>{error}</Message.Text></Message.Content>
                        </Message.Root>
                    )}
                    {success && (
                        <Message.Root severity="success">
                            <Message.Content><Message.Text>{isIdea ? 'Idea' : 'Post'} published!</Message.Text></Message.Content>
                        </Message.Root>
                    )}
                </div>

                <Button type="submit" size="large" disabled={!canPublish}>
                    <Send /> {isSubmitting ? 'Publishing...' : isIdea ? 'Publish idea' : 'Publish post'}
                </Button>
            </div>
        </form>
    )
}
