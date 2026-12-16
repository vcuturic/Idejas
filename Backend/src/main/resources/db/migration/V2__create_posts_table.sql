CREATE TABLE IF NOT EXISTS posts (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    author_id BIGINT NOT NULL REFERENCES users(id),
    title VARCHAR(50),
    content TEXT NOT NULL,
	root_post_id BIGINT NOT NULL REFERENCES posts(id),
    parent_post_id BIGINT REFERENCES posts(id),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    deleted_at TIMESTAMPTZ,
		
    status VARCHAR(20) NOT NULL DEFAULT 'PUBLISHED'
	CHECK (status IN ('DRAFT', 'PUBLISHED', 'ARCHIVED'))
);

COMMENT ON COLUMN posts.root_post_id IS 'Original post that the discussion belongs to.';
COMMENT ON COLUMN posts.parent_post_id IS 'Post this reply directly responds to.';
COMMENT ON COLUMN posts.title IS 'Title of a discussion post, comments do not need this.';