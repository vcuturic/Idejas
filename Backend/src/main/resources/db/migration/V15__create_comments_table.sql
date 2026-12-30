CREATE TABLE IF NOT EXISTS comments (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    post_id BIGINT NOT NULL REFERENCES posts(id),
    parent_id BIGINT REFERENCES comments(id),
    author_id BIGINT NOT NULL REFERENCES users(id),
    content TEXT NOT NULL,

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMPTZ
);

COMMENT ON COLUMN comments.post_id IS 'Post this comment belongs to.';
COMMENT ON COLUMN comments.parent_id IS 'Parent comment this comment replies to. NULL for top-level comments.';

CREATE INDEX idx_comments_post_id
    ON comments(post_id);

CREATE INDEX idx_comments_parent_id
    ON comments(parent_id);
