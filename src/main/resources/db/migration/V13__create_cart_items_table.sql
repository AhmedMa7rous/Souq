-- Junction: which products are in which cart.

CREATE TABLE cart_items (
    cart_id BIGINT NOT NULL REFERENCES carts (id) ON DELETE CASCADE,
    product_id BIGINT NOT NULL REFERENCES products (id),
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    added_at TIMESTAMPTZ DEFAULT now(),

    -- Composite Primary Key (Handles lookups and prevents duplicate lines)
    PRIMARY KEY (cart_id, product_id)
);