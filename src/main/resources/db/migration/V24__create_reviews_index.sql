-- Unique index enforces "one review per customer per product" 
-- and accelerates product detail page lookups (leftmost prefix)
CREATE UNIQUE INDEX uidx_reviews_product_customer_ids 
    ON reviews(product_id, customer_id);