import { useEffect, useState } from 'react'
import { ChevronDown, Tags, Users } from '@primeicons/react'
import { Select } from '@primereact/ui/select'
import type { SelectValueChangeEvent } from '@primereact/ui/select'
import type { Tag } from '../../../models/Tag'
import type { User } from '../../../models/User'
import { getUsers } from '../../../services/UserService'
import { getTags } from '../../../services/TagService'

interface MultiSelectProps {
    label: string
    placeholder: string
    options: { label: string; value: number }[]
    value: number[]
    onChange: (value: number[]) => void
}

function MultiSelect({ label, placeholder, options, value, onChange }: MultiSelectProps) {
    return (
        <Select.Root
            multiple
            fluid
            options={options}
            optionLabel="label"
            optionValue="value"
            ariaLabel={label}
            value={value}
            onValueChange={(event: SelectValueChangeEvent) => onChange((event.value as number[] | null) ?? [])}
        >
            <Select.Trigger>
                <Select.Value placeholder={placeholder} />
                <Select.Indicator><ChevronDown /></Select.Indicator>
            </Select.Trigger>
            <Select.Portal>
                <Select.Positioner>
                    <Select.Popup>
                        <Select.List />
                    </Select.Popup>
                </Select.Positioner>
            </Select.Portal>
        </Select.Root>
    )
}

interface Props {
    requiredTagIds: number[]
    onRequiredTagIdsChange: (ids: number[]) => void
    memberIds: number[]
    onMemberIdsChange: (ids: number[]) => void
}

export default function IdeaFields({ requiredTagIds, onRequiredTagIdsChange, memberIds, onMemberIdsChange }: Props) {
    const [tags, setTags] = useState<Tag[]>([])
    const [tagsFailed, setTagsFailed] = useState(false)
    const [users, setUsers] = useState<User[]>([])
    const [usersFailed, setUsersFailed] = useState(false)

    useEffect(() => {
        let active = true

        getTags()
            .then(data => { if (active) setTags(data) })
            .catch(() => { if (active) setTagsFailed(true) })

        getUsers()
            .then(data => { if (active) setUsers(data) })
            .catch(() => { if (active) setUsersFailed(true) })

        return () => { active = false }
    }, [])

    return (
        <div className="idea-fields">
            <div className="post-editor-field">
                <span className="post-editor-label"><Tags /> Required skills</span>
                <MultiSelect
                    label="Required skills"
                    placeholder="Which skills does the idea need?"
                    options={tags.map(tag => ({ label: tag.name, value: tag.id }))}
                    value={requiredTagIds}
                    onChange={onRequiredTagIdsChange}
                />
                {tagsFailed && <small className="post-editor-error">Failed to load skills.</small>}
            </div>

            <div className="post-editor-field">
                <span className="post-editor-label"><Users /> Idea members</span>
                <MultiSelect
                    label="Idea members"
                    placeholder="Who is already on the team?"
                    options={users.map(user => ({ label: user.displayName ?? user.username, value: user.id }))}
                    value={memberIds}
                    onChange={onMemberIdsChange}
                />
                {usersFailed && <small className="post-editor-error">Failed to load users.</small>}
            </div>
        </div>
    )
}
