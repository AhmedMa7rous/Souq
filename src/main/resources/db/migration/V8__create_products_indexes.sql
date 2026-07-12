-- `category_id` (FK).
CREATE INDEX idx_products_category_id ON products (category_id);

/* The `(seller_id, sku)` unique index already serves 
`WHERE seller_id = ?` via the leftmost-prefix rule */
CREATE UNIQUE INDEX uidx_products_seller_id_sku ON products (seller_id, sku);