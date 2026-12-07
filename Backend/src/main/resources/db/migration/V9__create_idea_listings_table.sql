CREATE TABLE IF NOT EXISTS idea_listings (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,

    idea_id BIGINT NOT NULL UNIQUE
        REFERENCES ideas(id),

    seller_id BIGINT NOT NULL
        REFERENCES users(id),

    starting_price NUMERIC(12, 2),

    fixed_price NUMERIC(12, 2),

    currency VARCHAR(3) NOT NULL DEFAULT 'EUR',

    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE'
        CHECK (status IN (
            'ACTIVE',
            'COMPLETED',
            'CANCELLED',
            'EXPIRED'
        )),

    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    expires_at TIMESTAMPTZ
);