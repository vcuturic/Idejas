import StarterKit from '@tiptap/starter-kit'

// Shared by PostEditor and PostCard: a post must be rendered with the extensions it was written with.
export const postExtensions = [
    StarterKit.configure({
        heading: { levels: [1, 2, 3] },
        link: { openOnClick: false, defaultProtocol: 'https' },
    }),
]
