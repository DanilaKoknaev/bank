-- Тестовые данные для account_details
INSERT INTO account_details (id, passport_id, account_number, bank_details_id, money, negative_balance, profile_id)
VALUES
(1, 1, 123456789, 1, 1000.00, false, 1),
(2, 2, 123456790, 2, 2500.50, false, 2),
(3, 3, 123456791, 3, -500.00, true, 3)
ON CONFLICT (id) DO NOTHING;
