INSERT INTO suscriptions (uuid, plan, payment, description, price, start_date, end_date)
VALUES
    ('f1b3b3b4-1b1b-4b1b-8b1b-1b1b1b1b1b1b', 'PREMIUM_PLUS', 'PAYPAL', 'PREMIUM_PLUS plan subscription', '9.99', '2023-01-01', '2023-12-31'),
    ('d663984c-dd63-42db-bb59-f75c03afd8b1' , 'PREMIUM_PLUS', 'MERCADOPAGO', 'Basic plan subscription', '9.99', '2023-01-01', '2023-12-31'),
    ('1fc2143b-3f70-46f7-a37c-8b07010403ed', 'PREMIUM', 'PAYPAL', 'Premium plan subscription', '19.99', '2023-01-01', '2023-12-31'),
    ('b2d68a5b-8d9f-4b24-8c75-3f620aa76029', 'BASIC', 'NOPAYMENT', 'Basic plan subscription', '0.00', CURRENT_DATE, CURRENT_DATE + INTERVAL '99 year');
