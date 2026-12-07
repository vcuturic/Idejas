CREATE TABLE IF NOT EXISTS idea_ownership_history (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    idea_id BIGINT NOT NULL REFERENCES ideas(id),
    owner_id BIGINT NOT NULL REFERENCES users(id),

    valid_from TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    valid_to TIMESTAMPTZ,

    CONSTRAINT ownership_dates_check
	CHECK (valid_to IS NULL OR valid_to > valid_from)
);

CREATE UNIQUE INDEX one_current_owner_per_idea
ON idea_ownership_history(idea_id)
WHERE valid_to IS NULL;