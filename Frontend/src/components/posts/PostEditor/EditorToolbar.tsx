import { useState } from 'react'
import type { ChangeEvent, KeyboardEvent, ReactNode } from 'react'
import { useEditorState } from '@tiptap/react'
import type { Editor } from '@tiptap/react'
import {
    BlockQuote, Bold, Check, Code, Eraser, Heading1, Heading2, Heading3, Italic,
    Link, List, ListOl, Minus, Strikethrough, Times, Underline, Undo,
} from '@primeicons/react'
import { Button } from '@primereact/ui/button'
import { InputText } from '@primereact/ui/inputtext'

interface ToolProps {
    label: string
    active?: boolean
    disabled?: boolean
    onClick: () => void
    children: ReactNode
}

function Tool({ label, active, disabled, onClick, children }: ToolProps) {
    return (
        <Button
            type="button"
            variant="text"
            severity="secondary"
            size="small"
            iconOnly
            className={active ? 'editor-tool editor-tool-active' : 'editor-tool'}
            aria-label={label}
            aria-pressed={active}
            title={label}
            disabled={disabled}
            onClick={onClick}
        >
            {children}
        </Button>
    )
}

export default function EditorToolbar({ editor }: { editor: Editor }) {
    // null means the link field is closed.
    const [linkUrl, setLinkUrl] = useState<string | null>(null)
    const [linkInvalid, setLinkInvalid] = useState(false)

    const state = useEditorState({
        editor,
        selector: ({ editor }) => ({
            bold: editor.isActive('bold'),
            italic: editor.isActive('italic'),
            underline: editor.isActive('underline'),
            strike: editor.isActive('strike'),
            code: editor.isActive('code'),
            h1: editor.isActive('heading', { level: 1 }),
            h2: editor.isActive('heading', { level: 2 }),
            h3: editor.isActive('heading', { level: 3 }),
            bulletList: editor.isActive('bulletList'),
            orderedList: editor.isActive('orderedList'),
            blockquote: editor.isActive('blockquote'),
            codeBlock: editor.isActive('codeBlock'),
            link: editor.isActive('link'),
            canUndo: editor.can().undo(),
            canRedo: editor.can().redo(),
        }),
    })

    const chain = () => editor.chain().focus()

    function openLink() {
        setLinkInvalid(false)
        setLinkUrl(editor.getAttributes('link').href ?? '')
    }

    function applyLink() {
        const url = linkUrl?.trim()

        if (!url) {
            chain().extendMarkRange('link').unsetLink().run()
            setLinkUrl(null)
            return
        }

        const href = /^[a-z][a-z\d+.-]*:/i.test(url) ? url : `https://${url}`

        if (!/^(https?|mailto):/i.test(href)) {
            setLinkInvalid(true)
            return
        }

        if (editor.state.selection.empty && !state.link) {
            // Nothing is selected, so insert the address itself as the link text.
            chain()
                .insertContent({ type: 'text', text: url, marks: [{ type: 'link', attrs: { href } }] })
                .run()
        } else {
            chain().extendMarkRange('link').setLink({ href }).run()
        }

        setLinkUrl(null)
    }

    function handleLinkKeyDown(event: KeyboardEvent<HTMLInputElement>) {
        if (event.key === 'Enter') {
            // Enter would otherwise publish the post.
            event.preventDefault()
            applyLink()
        } else if (event.key === 'Escape') {
            setLinkUrl(null)
            editor.commands.focus()
        }
    }

    return (
        <>
            <div className="editor-toolbar" role="group" aria-label="Text formatting">
                <div className="editor-tool-group">
                    <Tool label="Heading 1" active={state.h1} onClick={() => chain().toggleHeading({ level: 1 }).run()}><Heading1 /></Tool>
                    <Tool label="Heading 2" active={state.h2} onClick={() => chain().toggleHeading({ level: 2 }).run()}><Heading2 /></Tool>
                    <Tool label="Heading 3" active={state.h3} onClick={() => chain().toggleHeading({ level: 3 }).run()}><Heading3 /></Tool>
                </div>
                <div className="editor-tool-group">
                    <Tool label="Bold" active={state.bold} onClick={() => chain().toggleBold().run()}><Bold /></Tool>
                    <Tool label="Italic" active={state.italic} onClick={() => chain().toggleItalic().run()}><Italic /></Tool>
                    <Tool label="Underline" active={state.underline} onClick={() => chain().toggleUnderline().run()}><Underline /></Tool>
                    <Tool label="Strikethrough" active={state.strike} onClick={() => chain().toggleStrike().run()}><Strikethrough /></Tool>
                    <Tool label="Inline code" active={state.code} onClick={() => chain().toggleCode().run()}><Code /></Tool>
                    <Tool label="Link" active={state.link} onClick={openLink}><Link /></Tool>
                </div>
                <div className="editor-tool-group">
                    <Tool label="Bullet list" active={state.bulletList} onClick={() => chain().toggleBulletList().run()}><List /></Tool>
                    <Tool label="Numbered list" active={state.orderedList} onClick={() => chain().toggleOrderedList().run()}><ListOl /></Tool>
                    <Tool label="Quote" active={state.blockquote} onClick={() => chain().toggleBlockquote().run()}><BlockQuote /></Tool>
                    <Tool label="Code block" active={state.codeBlock} onClick={() => chain().toggleCodeBlock().run()}>
                        <span className="editor-code-block-icon">{'{ }'}</span>
                    </Tool>
                    <Tool label="Divider" onClick={() => chain().setHorizontalRule().run()}><Minus /></Tool>
                </div>
                <div className="editor-tool-group">
                    <Tool label="Clear formatting" onClick={() => chain().unsetAllMarks().clearNodes().run()}><Eraser /></Tool>
                    <Tool label="Undo" disabled={!state.canUndo} onClick={() => chain().undo().run()}><Undo /></Tool>
                    <Tool label="Redo" disabled={!state.canRedo} onClick={() => chain().redo().run()}><Undo className="editor-redo-icon" /></Tool>
                </div>
            </div>

            {linkUrl !== null && (
                <div className="editor-link-bar">
                    <InputText
                        autoFocus
                        fluid
                        size="small"
                        aria-label="Link address"
                        placeholder="https://example.com (leave empty to remove the link)"
                        value={linkUrl}
                        invalid={linkInvalid}
                        onChange={(event: ChangeEvent<HTMLInputElement>) => {
                            setLinkUrl(event.currentTarget.value)
                            setLinkInvalid(false)
                        }}
                        onKeyDown={handleLinkKeyDown}
                    />
                    <Tool label="Apply link" onClick={applyLink}><Check /></Tool>
                    <Tool label="Cancel" onClick={() => setLinkUrl(null)}><Times /></Tool>
                </div>
            )}
        </>
    )
}
