-- Points of a ride need an explicit order to draw the path
ALTER TABLE geo_points ADD COLUMN position INTEGER;

UPDATE geo_points g SET position = o.rn
FROM (SELECT uuid, ROW_NUMBER() OVER (PARTITION BY route_uuid ORDER BY created_at) - 1 AS rn FROM geo_points) o
WHERE g.uuid = o.uuid;

ALTER TABLE geo_points ALTER COLUMN position SET NOT NULL;

-- A reward can be redeemed once per user
ALTER TABLE transactions ADD CONSTRAINT unique_user_reward UNIQUE (user_uuid, reward_uuid);
