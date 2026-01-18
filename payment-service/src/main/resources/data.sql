INSERT INTO payment (order_id, amount, method, status, paid_at)
VALUES (1, 500.00, 'CASH', 'PAID', CURRENT_TIMESTAMP);

INSERT INTO payment (order_id, amount, method, status)
VALUES (2, 1200.00, 'CARD', 'PENDING');
