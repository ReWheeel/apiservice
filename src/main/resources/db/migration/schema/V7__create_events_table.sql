CREATE TABLE events (
    uuid UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    description TEXT,
    location VARCHAR(255),
    points BIGINT,
    start_date TIMESTAMP,
    end_date TIMESTAMP,
    image_url VARCHAR(255),
    suscription_uuid UUID,
    place_name VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (suscription_uuid) REFERENCES suscriptions(uuid) ON DELETE SET NULL
);