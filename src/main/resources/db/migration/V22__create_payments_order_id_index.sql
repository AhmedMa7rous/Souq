-- INDEX for `order_id` (FK).
CREATE INDEX idx_payments_order_id 
    ON payments (order_id);