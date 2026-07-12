-- Index for `order_id` (FK). 
CREATE INDEX idx_order_status_history_order_id 
    ON order_status_history (order_id)