/* 
Junction with **price and seller snapshots** 
— both are historical facts fixed at purchase time.
*/

CREATE TABLE order_items (
    order_id BIGINT NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
    product_id BIGINT NOT NULL REFERENCES products(id),
    seller_id BIGINT NOT NULL REFERENCES sellers(id), -- snapshot
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    unit_price_cents INTEGER NOT NULL CHECK (unit_price_cents >= 0), -- snapshot

    -- Composite Primary Key (Handles order detail lookups & avoids duplicates)
    PRIMARY KEY (order_id, product_id)
);