import { Avatar } from '@primereact/ui/avatar'
import type { UserSummary } from '../../../models/UserSummary'

interface Props {
    user: UserSummary
    size?: 'normal' | 'large' | 'xlarge'
}

export default function UserAvatar({ user, size = 'normal' }: Props) {
    return (
        <Avatar.Root shape="circle" size={size} title={user.username}>
            {user.profilePictureUrl && <Avatar.Image src={user.profilePictureUrl} alt={user.username} />}
            <Avatar.Fallback>{user.username.charAt(0).toUpperCase()}</Avatar.Fallback>
        </Avatar.Root>
    )
}
