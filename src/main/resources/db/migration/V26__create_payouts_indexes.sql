-- Composite index for a seller's payout history.
CREATE INDEX idx_payouts_seller_history 
    ON payouts(seller_id, period_start);