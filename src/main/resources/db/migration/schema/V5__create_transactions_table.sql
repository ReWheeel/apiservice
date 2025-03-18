CREATE TABLE transactions (
    uuid UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    description TEXT,
    points BIGINT,
    user_uuid UUID,
    reward_uuid UUID,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_uuid) REFERENCES users(uuid),
    FOREIGN KEY (reward_uuid) REFERENCES rewards(uuid)
);