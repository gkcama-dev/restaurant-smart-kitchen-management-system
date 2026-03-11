INSERT INTO waiters (name,status) VALUES
    ('Nimal','ACTIVE'),
    ('Kasun','ACTIVE'),
    ('Saman','INACTIVE');

INSERT INTO orders
(table_id,customer_id,order_number,status,total_amount,tax,payment_status)
VALUES
    (1,1,'ORD-001','RECEIVED',2500.00,0.00,'PENDING'),
    (2,2,'ORD-002','RECEIVED',1800.00,0.00,'PENDING'),
    (3,1,'ORD-003','PREPARING',3200.00,0.00,'PENDING');