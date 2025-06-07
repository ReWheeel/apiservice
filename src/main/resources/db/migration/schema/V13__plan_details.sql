-- Texts of each plan, shown by the app
ALTER TABLE suscriptions
    ADD COLUMN name VARCHAR(50),
    ADD COLUMN period VARCHAR(50),
    ADD COLUMN benefits TEXT[] NOT NULL DEFAULT '{}';

UPDATE suscriptions SET name = 'Gratis', period = 'por siempre' WHERE plan = 'BASIC';
UPDATE suscriptions SET name = 'Mensual', period = 'cada mes' WHERE plan = 'PREMIUM';
UPDATE suscriptions SET name = 'Anual', period = 'cada año' WHERE plan = 'PREMIUM_PLUS';
UPDATE suscriptions SET benefits = ARRAY['Eventos ilimitados', 'Libre de anuncios', 'Puntajes dobles']
WHERE plan IN ('PREMIUM', 'PREMIUM_PLUS');

ALTER TABLE suscriptions
    ALTER COLUMN name SET NOT NULL,
    ALTER COLUMN period SET NOT NULL;
