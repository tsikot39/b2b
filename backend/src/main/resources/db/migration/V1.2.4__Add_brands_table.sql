-- Add missing brands table
-- Version: V1.2.4
-- Description: Create brands table referenced by Brand entity

-- Create brands table
CREATE TABLE brands (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    logo_url VARCHAR(500),
    website_url VARCHAR(500),
    is_active BOOLEAN NOT NULL DEFAULT true,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    version BIGINT DEFAULT 0
);

-- Create indexes for brands
CREATE INDEX idx_brand_name ON brands(name);
CREATE INDEX idx_brand_active ON brands(is_active);

-- Insert sample brands
INSERT INTO brands (name, description, is_active) VALUES 
('Dell', 'Computer manufacturer', true),
('HP', 'Technology company', true),
('Herman Miller', 'Office furniture manufacturer', true),
('Canon', 'Imaging and printing solutions', true),
('Cisco', 'Networking equipment manufacturer', true),
('Samsung', 'Electronics manufacturer', true),
('IKEA', 'Furniture retailer', true);

-- Add foreign key constraint to products table if brand_id column exists
-- Note: This assumes products table has a brand_id column
-- ALTER TABLE products ADD CONSTRAINT fk_product_brand 
-- FOREIGN KEY (brand_id) REFERENCES brands(id) ON DELETE SET NULL;
