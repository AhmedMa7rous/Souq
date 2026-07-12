-- Drives seller sales panels, tax calculations, and payout aggregations
CREATE INDEX idx_order_items_seller_id ON order_items(seller_id);

-- Optional but recommended for product-specific return/sales tracking
CREATE INDEX idx_order_items_product_id ON order_items(product_id);