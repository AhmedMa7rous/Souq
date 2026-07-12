-- This single index handles both FK lookups and enforces uniqueness
-- Unique index to prevent duplicate positions per product
CREATE UNIQUE INDEX uidx_product_images_product_id_position 
    ON product_images(product_id, position);