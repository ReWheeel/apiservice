CREATE TABLE friendships (
    uuid UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    status VARCHAR(50) NOT NULL,
    status_detail VARCHAR(255) null,
    user_uuid UUID NOT NULL,
    friend_uuid UUID NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_uuid) REFERENCES users(uuid),
    FOREIGN KEY (friend_uuid) REFERENCES users(uuid)
);