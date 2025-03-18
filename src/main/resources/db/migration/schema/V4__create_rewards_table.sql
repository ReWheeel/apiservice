CREATE TABLE routes (
    uuid UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(255) NOT NULL,
    distance_kilometers DOUBLE NOT NULL,
    duration_minutes DOUBLE NOT NULL,
    start_point VARCHAR(255),
    end_point VARCHAR(255),
    points BIGINT,
    user_uuid UUID NOT NULL,
    FOREIGN KEY (user_uuid) REFERENCES users(uuid)
);