import { useState } from 'react'
import { ThumbsDown, ThumbsDownFill, ThumbsUp, ThumbsUpFill } from '@primeicons/react'
import { Button } from '@primereact/ui/button'

type Vote = 'like' | 'dislike'

// The vote is only kept in memory until the API can save it to post_votes.
export default function PostVotes() {
    const [vote, setVote] = useState<Vote | null>(null)

    const toggle = (next: Vote) => setVote(current => (current === next ? null : next))

    return (
        <div className="post-votes">
            <Button
                type="button"
                variant="text"
                severity="secondary"
                rounded
                iconOnly
                className={vote === 'like' ? 'post-vote-like' : undefined}
                aria-label="Like"
                aria-pressed={vote === 'like'}
                title="Like"
                onClick={() => toggle('like')}
            >
                {vote === 'like' ? <ThumbsUpFill /> : <ThumbsUp />}
            </Button>
            <Button
                type="button"
                variant="text"
                severity="secondary"
                rounded
                iconOnly
                className={vote === 'dislike' ? 'post-vote-dislike' : undefined}
                aria-label="Dislike"
                aria-pressed={vote === 'dislike'}
                title="Dislike"
                onClick={() => toggle('dislike')}
            >
                {vote === 'dislike' ? <ThumbsDownFill /> : <ThumbsDown />}
            </Button>
        </div>
    )
}
