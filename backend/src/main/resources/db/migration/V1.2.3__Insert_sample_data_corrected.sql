-- Insert sample data (corrected)
-- Version: V1.2.3
-- Description: Add sample companies, users, and products for testing

-- Insert root categories
INSERT INTO categories (name, description, slug, sort_order) VALUES 
('Electronics', 'Electronic devices and components', 'electronics', 1),
('Office Supplies', 'Office furniture and supplies', 'office-supplies', 2),
('Industrial Equipment', 'Manufacturing and industrial machinery', 'industrial-equipment', 3);

-- Insert subcategories for Electronics
INSERT INTO categories (name, description, slug, parent_id, sort_order) VALUES 
('Computers & Laptops', 'Desktop computers and laptops', 'computers-laptops', (SELECT id FROM categories WHERE slug = 'electronics'), 1),
('Networking Equipment', 'Routers, switches, and network devices', 'networking-equipment', (SELECT id FROM categories WHERE slug = 'electronics'), 2);

-- Insert subcategories for Office Supplies
INSERT INTO categories (name, description, slug, parent_id, sort_order) VALUES 
('Furniture', 'Office desks, chairs, and furniture', 'furniture', (SELECT id FROM categories WHERE slug = 'office-supplies'), 1),
('Printing & Paper', 'Printers, ink, and paper supplies', 'printing-paper', (SELECT id FROM categories WHERE slug = 'office-supplies'), 2);

-- Create sample vendor companies
INSERT INTO companies (name, description, industry, status, commission_rate, website, phone) VALUES 
('TechSource Solutions', 'Leading supplier of business technology solutions', 'Technology', 'ACTIVE', 0.05, 'https://techsource.com', '+1-555-0101'),
('Office Pro Supply', 'Professional office furniture and supplies', 'Office Equipment', 'ACTIVE', 0.04, 'https://officeprosupply.com', '+1-555-0102');

-- Create sample vendor users
INSERT INTO users (email, password, first_name, last_name, status, email_verified, company_id) VALUES 
('vendor1@techsource.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'John', 'Smith', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'TechSource Solutions')),
('vendor2@officepro.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'Sarah', 'Johnson', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'Office Pro Supply'));

-- Assign VENDOR role to vendor users
INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email LIKE '%@techsource.com' AND r.name = 'VENDOR';

INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email LIKE '%@officepro.com' AND r.name = 'VENDOR';

-- Create sample buyer companies
INSERT INTO companies (name, description, industry, status) VALUES 
('ABC Manufacturing', 'Mid-size manufacturing company', 'Manufacturing', 'ACTIVE'),
('XYZ Retail Chain', 'Regional retail chain', 'Retail', 'ACTIVE');

-- Create sample buyer users
INSERT INTO users (email, password, first_name, last_name, status, email_verified, company_id) VALUES 
('buyer1@abcmfg.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'David', 'Lee', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'ABC Manufacturing')),
('buyer2@xyzretail.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'Emma', 'Davis', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'XYZ Retail Chain'));

-- Assign BUYER role to buyer users
INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email LIKE '%@abcmfg.com' AND r.name = 'BUYER';

INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email LIKE '%@xyzretail.com' AND r.name = 'BUYER';

-- Insert sample products from TechSource Solutions
INSERT INTO products (name, description, short_description, sku, slug, brand, minimum_order_quantity, company_id, category_id, is_active, is_featured) VALUES 
('Dell OptiPlex 7090', 'High-performance business desktop computer with Intel i7 processor, 16GB RAM, 512GB SSD', 'Professional desktop for business use', 'DELL-OPT-7090', 'dell-optiplex-7090', 'Dell', 1, (SELECT id FROM companies WHERE name = 'TechSource Solutions'), (SELECT id FROM categories WHERE slug = 'computers-laptops'), true, true),
('HP EliteBook 840 G8', 'Premium business laptop with 14-inch display, Intel i5 processor, 8GB RAM, 256GB SSD', 'Lightweight business laptop', 'HP-EB-840-G8', 'hp-elitebook-840-g8', 'HP', 1, (SELECT id FROM companies WHERE name = 'TechSource Solutions'), (SELECT id FROM categories WHERE slug = 'computers-laptops'), true, true);

-- Insert sample products from Office Pro Supply  
INSERT INTO products (name, description, short_description, sku, slug, brand, minimum_order_quantity, company_id, category_id, is_active, is_featured) VALUES 
('Herman Miller Aeron Chair', 'Ergonomic office chair with lumbar support and mesh back', 'Premium ergonomic office chair', 'HM-AERON-B', 'herman-miller-aeron', 'Herman Miller', 1, (SELECT id FROM companies WHERE name = 'Office Pro Supply'), (SELECT id FROM categories WHERE slug = 'furniture'), true, true),
('Canon PIXMA TR8620', 'All-in-one wireless printer with scanning and copying', 'Wireless all-in-one printer', 'CANON-TR8620', 'canon-pixma-tr8620', 'Canon', 1, (SELECT id FROM companies WHERE name = 'Office Pro Supply'), (SELECT id FROM categories WHERE slug = 'printing-paper'), true, true);

-- Insert product variations for Dell OptiPlex (different configurations)
INSERT INTO product_variations (product_id, variation_name, variation_value, sku, price, stock_quantity) VALUES 
((SELECT id FROM products WHERE sku = 'DELL-OPT-7090'), 'Configuration', 'i5/8GB/256GB SSD', 'DELL-OPT-7090-B', 899.00, 25),
((SELECT id FROM products WHERE sku = 'DELL-OPT-7090'), 'Configuration', 'i7/16GB/512GB SSD', 'DELL-OPT-7090-P', 1299.00, 15);

-- Insert product variations for HP EliteBook (different memory configurations)
INSERT INTO product_variations (product_id, variation_name, variation_value, sku, price, stock_quantity) VALUES 
((SELECT id FROM products WHERE sku = 'HP-EB-840-G8'), 'Memory', '8GB RAM/256GB SSD', 'HP-EB-840-G8-8', 1199.00, 20),
((SELECT id FROM products WHERE sku = 'HP-EB-840-G8'), 'Memory', '16GB RAM/512GB SSD', 'HP-EB-840-G8-16', 1499.00, 12);

-- Insert product variations for Herman Miller Aeron (different sizes)
INSERT INTO product_variations (product_id, variation_name, variation_value, sku, price, stock_quantity) VALUES 
((SELECT id FROM products WHERE sku = 'HM-AERON-B'), 'Size', 'Size B (Medium)', 'HM-AERON-B-M', 1395.00, 15),
((SELECT id FROM products WHERE sku = 'HM-AERON-B'), 'Size', 'Size C (Large)', 'HM-AERON-C', 1395.00, 6);

-- Insert single variations for products without variants
INSERT INTO product_variations (product_id, variation_name, variation_value, sku, price, stock_quantity) VALUES 
((SELECT id FROM products WHERE sku = 'CANON-TR8620'), 'Standard', 'Black', 'CANON-TR8620-BK', 199.99, 20);
