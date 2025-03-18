CREATE TABLE rewards (
    uuid UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    description TEXT,
    status BOOLEAN,
    points BIGINT,
    image_url VARCHAR(255),
    business_uuid UUID,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (business_uuid) REFERENCES businesses(uuid)
);