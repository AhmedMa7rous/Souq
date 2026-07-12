-- Index 1: Composite index for fast, pre-sorted user order history pages
CREATE INDEX idx_orders_customer_history 
    ON orders(customer_id, placed_at DESC);


-- Index 2: Partial index optimized for backend operations dashboards
CREATE INDEX idx_orders_pending_dashboard 
    ON orders(placed_at) 
    WHERE status = 'PENDING';