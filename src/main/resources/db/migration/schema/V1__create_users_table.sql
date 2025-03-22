CREATE TABLE users (
    uuid UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    nickname VARCHAR(255) UNIQUE  NULL,
    name VARCHAR(255),
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255),
    phone VARCHAR(11) NULL,
    points BIGINT DEFAULT 0,
    role VARCHAR(50),
    suscription_uuid UUID,
    photo VARCHAR(255) NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (suscription_uuid) REFERENCES suscriptions(uuid),
    CHECK (LENGTH(phone) = 11)
);