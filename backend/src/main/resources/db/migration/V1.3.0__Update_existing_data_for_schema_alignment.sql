-- Fix existing data to align with JPA entity requirements
-- This migration updates existing data to ensure compatibility with Hibernate entity mapping

-- First, add missing columns to products table if they don't exist
ALTER TABLE products 
ADD COLUMN IF NOT EXISTS track_inventory BOOLEAN DEFAULT true;

ALTER TABLE products 
ADD COLUMN IF NOT EXISTS vendor_id BIGINT;

ALTER TABLE products 
ADD COLUMN IF NOT EXISTS status VARCHAR(20) DEFAULT 'ACTIVE';

ALTER TABLE products 
ADD COLUMN IF NOT EXISTS approval_status VARCHAR(20) DEFAULT 'APPROVED';

-- Update existing records with default values for non-null columns
UPDATE products SET track_inventory = true WHERE track_inventory IS NULL;
UPDATE products SET status = 'ACTIVE' WHERE status IS NULL;
UPDATE products SET approval_status = 'APPROVED' WHERE approval_status IS NULL;

-- Set vendor_id to the first available company for existing products without vendor
UPDATE products 
SET vendor_id = (SELECT id FROM companies LIMIT 1) 
WHERE vendor_id IS NULL AND EXISTS (SELECT 1 FROM companies);

-- Add missing columns to companies table
ALTER TABLE companies 
ADD COLUMN IF NOT EXISTS registration_number VARCHAR(50);

ALTER TABLE companies 
ADD COLUMN IF NOT EXISTS tax_id VARCHAR(50);

ALTER TABLE companies 
ADD COLUMN IF NOT EXISTS business_type VARCHAR(50) DEFAULT 'OTHER';

ALTER TABLE companies 
ADD COLUMN IF NOT EXISTS status VARCHAR(20) DEFAULT 'ACTIVE';

-- Update existing companies with default values
UPDATE companies SET business_type = 'OTHER' WHERE business_type IS NULL;
UPDATE companies SET status = 'ACTIVE' WHERE status IS NULL;

-- Make vendor_id not null after updating existing records
ALTER TABLE products 
ALTER COLUMN vendor_id SET NOT NULL;

-- Add foreign key constraint for vendor_id
ALTER TABLE products 
ADD CONSTRAINT fk_products_vendor_id 
FOREIGN KEY (vendor_id) REFERENCES companies(id);

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_products_vendor_id ON products(vendor_id);
CREATE INDEX IF NOT EXISTS idx_products_status ON products(status);
CREATE INDEX IF NOT EXISTS idx_products_approval_status ON products(approval_status);
CREATE INDEX IF NOT EXISTS idx_companies_status ON companies(status);
CREATE INDEX IF NOT EXISTS idx_companies_business_type ON companies(business_type);

-- Update product table constraints to match entity requirements
ALTER TABLE products 
ALTER COLUMN track_inventory SET NOT NULL;

ALTER TABLE products 
ALTER COLUMN status SET NOT NULL;

ALTER TABLE products 
ALTER COLUMN approval_status SET NOT NULL;
