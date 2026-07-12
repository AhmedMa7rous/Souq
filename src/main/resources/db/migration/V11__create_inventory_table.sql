/* 
Stock per product. 1:1 with `products` — the PK *is* the FK. Isolated on its
own row because it's the hot, write-contended record. 
*/

CREATE TABLE inventory (
    product_id BIGINT NOT NULL PRIMARY KEY REFERENCES products (id) ON DELETE CASCADE,
    quantity_available INTEGER NOT NULL DEFAULT 0 CHECK (quantity_available >= 0),
    quantity_reserved INTEGER NOT NULL DEFAULT 0 CHECK (quantity_reserved >= 0),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);