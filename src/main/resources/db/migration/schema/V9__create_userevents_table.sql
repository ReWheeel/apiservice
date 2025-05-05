CREATE TABLE user_events (
    uuid UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_uuid UUID NOT NULL,
    event_uuid UUID NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_user FOREIGN KEY (user_uuid) REFERENCES users (uuid) ON DELETE CASCADE,
    CONSTRAINT fk_event FOREIGN KEY (event_uuid) REFERENCES events (uuid) ON DELETE CASCADE,
    CONSTRAINT unique_user_event UNIQUE (user_uuid, event_uuid)
);
