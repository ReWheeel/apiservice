CREATE TABLE suscriptions (
    uuid UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    plan VARCHAR(50) NOT NULL DEFAULT 'BASIC',
    payment_method VARCHAR(50),
    description TEXT,
    price VARCHAR(50),
    start_date VARCHAR(50),
    end_date VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);