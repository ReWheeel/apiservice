DROP TABLE IF EXISTS suscriptions;

CREATE TABLE suscriptions (
    uuid UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    plan VARCHAR(50) NOT NULL DEFAULT 'BASIC',
    payment VARCHAR(50),
    description TEXT,
    price VARCHAR(50),
    start_date DATE,
    end_date DATE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);