-- Local demo account: demo@rewheel.app / Demo1234
CREATE EXTENSION IF NOT EXISTS pgcrypto;

INSERT INTO users (uuid, nickname, name, email, password, phone, points, role, suscription_uuid)
VALUES ('d0000000-0000-4000-8000-000000000001', 'demo', 'Ciclista Demo', 'demo@rewheel.app',
        crypt('Demo1234', gen_salt('bf', 10)), '55500000001', 2450, 'USER', 'b2d68a5b-8d9f-4b24-8c75-3f620aa76029');

-- The seed photos point to third party sites, the app shows its default avatar instead
UPDATE users SET photo = NULL;

-- Keep the seed events in the future
UPDATE events SET
    start_date = start_date + (CURRENT_DATE - DATE '2025-06-05') * INTERVAL '1 day',
    end_date = end_date + (CURRENT_DATE - DATE '2025-06-05') * INTERVAL '1 day';

INSERT INTO friendships (status, status_detail, user_uuid, friend_uuid) VALUES
    ('ACCEPTED', 'ACCEPTED', 'd0000000-0000-4000-8000-000000000001', 'f1b3b3b4-1b1b-4b1b-8b1b-000000000001'),
    ('ACCEPTED', 'ACCEPTED', 'f1b3b3b4-1b1b-4b1b-8b1b-000000000004', 'd0000000-0000-4000-8000-000000000001'),
    ('ACCEPTED', 'ACCEPTED', 'd0000000-0000-4000-8000-000000000001', 'f1b3b3b4-1b1b-4b1b-8b1b-000000000008'),
    ('PENDING', 'PENDING-d0000000-0000-4000-8000-000000000001', 'f1b3b3b4-1b1b-4b1b-8b1b-000000000010', 'd0000000-0000-4000-8000-000000000001');

INSERT INTO routes (uuid, name, distance_kilometers, duration_minutes, points, user_uuid, created_at) VALUES
    ('a0000000-0000-4000-8000-000000000001', 'Centro Histórico', 2.1, 12, 45, 'd0000000-0000-4000-8000-000000000001', CURRENT_TIMESTAMP - INTERVAL '2 days'),
    ('a0000000-0000-4000-8000-000000000002', 'Acueducto y bosque', 3.4, 19, 72, 'd0000000-0000-4000-8000-000000000001', CURRENT_TIMESTAMP - INTERVAL '1 day');

INSERT INTO geo_points (latitude, longitude, route_uuid, created_at) VALUES
    (19.7025, -101.1948, 'a0000000-0000-4000-8000-000000000001', CURRENT_TIMESTAMP),
    (19.7027, -101.1924, 'a0000000-0000-4000-8000-000000000001', CURRENT_TIMESTAMP + INTERVAL '1 second'),
    (19.7022, -101.1895, 'a0000000-0000-4000-8000-000000000001', CURRENT_TIMESTAMP + INTERVAL '2 seconds'),
    (19.7013, -101.1866, 'a0000000-0000-4000-8000-000000000001', CURRENT_TIMESTAMP + INTERVAL '3 seconds'),
    (19.7001, -101.1828, 'a0000000-0000-4000-8000-000000000002', CURRENT_TIMESTAMP),
    (19.6985, -101.1789, 'a0000000-0000-4000-8000-000000000002', CURRENT_TIMESTAMP + INTERVAL '1 second'),
    (19.6962, -101.1775, 'a0000000-0000-4000-8000-000000000002', CURRENT_TIMESTAMP + INTERVAL '2 seconds'),
    (19.6941, -101.1790, 'a0000000-0000-4000-8000-000000000002', CURRENT_TIMESTAMP + INTERVAL '3 seconds');

INSERT INTO transactions (description, points, user_uuid, reward_uuid)
VALUES ('Cupón canjeado', 500, 'd0000000-0000-4000-8000-000000000001', '11111111-aaaa-4a48-a10f-000000000001');
