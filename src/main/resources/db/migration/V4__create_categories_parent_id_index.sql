-- `parent_id` (FK — for "children of a category").
CREATE INDEX idx_categories_parent_id ON categories (parent_id);