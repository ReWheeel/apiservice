-- Prices in MXN, the yearly plan was cheaper than a single month
UPDATE suscriptions SET price = '172.00' WHERE plan = 'PREMIUM';
UPDATE suscriptions SET price = '1500.00' WHERE plan = 'PREMIUM_PLUS';
