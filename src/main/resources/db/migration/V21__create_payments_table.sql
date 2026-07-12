-- customer-side payment attempts against an order.
CREATE TABLE payments (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    order_id BIGINT NOT NULL REFERENCES orders(id),
    amount_cents INTEGER NOT NULL CHECK (amount_cents >= 0),
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING' CHECK (status IN ('PENDING','AUTHORIZED','CAPTURED','FAILED','REFUNDED')),
    provider VARCHAR(50) NOT NULL,
    provider_ref VARCHAR(255), -- external transaction id
    created_at TIMESTAMPTZ NOT NULL DEFAULT now()
);