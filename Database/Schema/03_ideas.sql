CREATE TABLE IF NOT EXISTS ideas (
	id BIGINT PRIMARY KEY REFERENCES posts(id),
	owner_id BIGINT NOT NULL REFERENCES users(id),
	
    min_verification_level SMALLINT NOT NULL DEFAULT 1
	CHECK (min_verification_level BETWEEN 1 AND 3)
);