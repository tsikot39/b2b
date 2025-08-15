-- Fix brands table schema
-- Version: V1.2.5
-- Description: Add missing columns to brands table to match Brand entity

-- Add missing columns to brands table
ALTER TABLE brands ADD COLUMN IF NOT EXISTS slug VARCHAR(100) NOT NULL DEFAULT '';
ALTER TABLE brands ADD COLUMN IF NOT EXISTS meta_title VARCHAR(200);
ALTER TABLE brands ADD COLUMN IF NOT EXISTS meta_description VARCHAR(500);
ALTER TABLE brands ADD COLUMN IF NOT EXISTS website VARCHAR(200);

-- Update existing records to have proper slugs
UPDATE brands SET slug = LOWER(REPLACE(name, ' ', '-')) WHERE slug = '';

-- Add unique constraint to slug
ALTER TABLE brands ADD CONSTRAINT brands_slug_unique UNIQUE (slug);

-- Create index for slug
CREATE INDEX IF NOT EXISTS idx_brand_slug ON brands(slug);

-- Update sample brands with proper data
UPDATE brands SET 
    slug = 'dell',
    meta_title = 'Dell Computers and Technology Solutions',
    meta_description = 'Leading manufacturer of computers, laptops, and enterprise technology solutions',
    website = 'https://www.dell.com'
WHERE name = 'Dell';

UPDATE brands SET 
    slug = 'hp',
    meta_title = 'HP Technology and Computing Solutions',
    meta_description = 'Innovative technology company providing computers, printers, and enterprise solutions',
    website = 'https://www.hp.com'
WHERE name = 'HP';

UPDATE brands SET 
    slug = 'herman-miller',
    meta_title = 'Herman Miller Office Furniture',
    meta_description = 'Premium ergonomic office furniture and workplace solutions',
    website = 'https://www.hermanmiller.com'
WHERE name = 'Herman Miller';

UPDATE brands SET 
    slug = 'canon',
    meta_title = 'Canon Imaging and Printing Solutions',
    meta_description = 'Leading manufacturer of cameras, printers, and imaging equipment',
    website = 'https://www.canon.com'
WHERE name = 'Canon';

UPDATE brands SET 
    slug = 'cisco',
    meta_title = 'Cisco Networking Equipment',
    meta_description = 'Enterprise networking, security, and communications technology',
    website = 'https://www.cisco.com'
WHERE name = 'Cisco';

UPDATE brands SET 
    slug = 'samsung',
    meta_title = 'Samsung Electronics',
    meta_description = 'Global technology company manufacturing electronics, appliances, and mobile devices',
    website = 'https://www.samsung.com'
WHERE name = 'Samsung';

UPDATE brands SET 
    slug = 'ikea',
    meta_title = 'IKEA Furniture and Home Solutions',
    meta_description = 'Affordable furniture, home accessories, and kitchen appliances',
    website = 'https://www.ikea.com'
WHERE name = 'IKEA';
