-- Performance Index for product-centric lookups

CREATE INDEX idx_cart_items_product_id 
    ON cart_items(product_id);