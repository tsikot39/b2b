-- Insert sample categories and products
-- Version: V1.2.1
-- Description: Add sample data for testing and demonstration

-- Insert root categories
INSERT INTO users (email, password, first_name, last_name, status, email_verified, company_id) VALUES 
('buyer1@abcmfg.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'David', 'Lee', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'ABC Manufacturing')),
('buyer2@xyzretail.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'Emma', 'Davis', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'XYZ Retail Chain')),
('buyer3@startuptech.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'Alex', 'Chen', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'StartupTech Inc'));TO users (email, password, first_name, last_name, status, email_verified, company_id) VALUES 
('vendor1@techsource.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'John', 'Smith', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'TechSource Solutions')),
('vendor2@officepro.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'Sarah', 'Johnson', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'Office Pro Supply')),
('vendor3@industrialmax.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'Mike', 'Wilson', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'IndustrialMax')),
('vendor4@safetyfirst.com', '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', 'Lisa', 'Brown', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'SafetyFirst Corp'));ts
-- Version: V1.2.1
-- Description: Add sample data for testing and demonstration

-- Insert root categories
INSERT INTO categories (name, description, slug, sort_order) VALUES 
('Electronics', 'Electronic devices and components', 'electronics', 1),
('Office Supplies', 'Office furniture and supplies', 'office-supplies', 2),
('Industrial Equipment', 'Manufacturing and industrial machinery', 'industrial-equipment', 3),
('Safety & Security', 'Safety equipment and security systems', 'safety-security', 4),
('Raw Materials', 'Raw materials and components', 'raw-materials', 5);

-- Insert subcategories for Electronics
INSERT INTO categories (name, description, slug, parent_id, sort_order) VALUES 
('Computers & Laptops', 'Desktop computers and laptops', 'computers-laptops', (SELECT id FROM categories WHERE slug = 'electronics'), 1),
('Networking Equipment', 'Routers, switches, and network devices', 'networking-equipment', (SELECT id FROM categories WHERE slug = 'electronics'), 2),
('Mobile Devices', 'Smartphones and tablets', 'mobile-devices', (SELECT id FROM categories WHERE slug = 'electronics'), 3),
('Audio Visual', 'Monitors, projectors, and AV equipment', 'audio-visual', (SELECT id FROM categories WHERE slug = 'electronics'), 4);

-- Insert subcategories for Office Supplies
INSERT INTO categories (name, description, slug, parent_id, sort_order) VALUES 
('Furniture', 'Office desks, chairs, and furniture', 'furniture', (SELECT id FROM categories WHERE slug = 'office-supplies'), 1),
('Stationery', 'Pens, paper, and office stationery', 'stationery', (SELECT id FROM categories WHERE slug = 'office-supplies'), 2),
('Printing & Paper', 'Printers, ink, and paper supplies', 'printing-paper', (SELECT id FROM categories WHERE slug = 'office-supplies'), 3);

-- Create sample vendor companies
INSERT INTO companies (name, description, industry, status, commission_rate, website, phone) VALUES 
('TechSource Solutions', 'Leading supplier of business technology solutions', 'Technology', 'ACTIVE', 0.05, 'https://techsource.com', '+1-555-0101'),
('Office Pro Supply', 'Professional office furniture and supplies', 'Office Equipment', 'ACTIVE', 0.04, 'https://officeprosupply.com', '+1-555-0102'),
('IndustrialMax', 'Heavy machinery and industrial equipment', 'Manufacturing', 'ACTIVE', 0.06, 'https://industrialmax.com', '+1-555-0103'),
('SafetyFirst Corp', 'Workplace safety and security solutions', 'Safety', 'ACTIVE', 0.045, 'https://safetyfirst.com', '+1-555-0104');

-- Create sample vendor users
INSERT INTO users (email, password, first_name, last_name, status, email_verified, company_id) VALUES 
('vendor1@techsource.com', '$2a$10$7Q2ZmB5gV8gK4.ZN4wF0E.4wGFGwGFGwGFGwGFGwGFGwGFGwGFGw2', 'John', 'Smith', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'TechSource Solutions')),
('vendor2@officepro.com', '$2a$10$7Q2ZmB5gV8gK4.ZN4wF0E.4wGFGwGFGwGFGwGFGwGFGwGFGwGFGw2', 'Sarah', 'Johnson', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'Office Pro Supply')),
('vendor3@industrialmax.com', '$2a$10$7Q2ZmB5gV8gK4.ZN4wF0E.4wGFGwGFGwGFGwGFGwGFGwGFGwGFGw2', 'Mike', 'Wilson', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'IndustrialMax')),
('vendor4@safetyfirst.com', '$2a$10$7Q2ZmB5gV8gK4.ZN4wF0E.4wGFGwGFGwGFGwGFGwGFGwGFGwGFGw2', 'Lisa', 'Brown', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'SafetyFirst Corp'));

-- Assign VENDOR role to vendor users
INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email LIKE '%@techsource.com' AND r.name = 'VENDOR';

INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email LIKE '%@officepro.com' AND r.name = 'VENDOR';

INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email LIKE '%@industrialmax.com' AND r.name = 'VENDOR';

INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email LIKE '%@safetyfirst.com' AND r.name = 'VENDOR';

-- Create sample buyer companies
INSERT INTO companies (name, description, industry, status) VALUES 
('ABC Manufacturing', 'Mid-size manufacturing company', 'Manufacturing', 'ACTIVE'),
('XYZ Retail Chain', 'Regional retail chain', 'Retail', 'ACTIVE'),
('StartupTech Inc', 'Technology startup', 'Technology', 'ACTIVE');

-- Create sample buyer users
INSERT INTO users (email, password, first_name, last_name, status, email_verified, company_id) VALUES 
('buyer1@abcmfg.com', '$2a$10$7Q2ZmB5gV8gK4.ZN4wF0E.4wGFGwGFGwGFGwGFGwGFGwGFGwGFGw2', 'David', 'Lee', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'ABC Manufacturing')),
('buyer2@xyzretail.com', '$2a$10$7Q2ZmB5gV8gK4.ZN4wF0E.4wGFGwGFGwGFGwGFGwGFGwGFGwGFGw2', 'Emma', 'Davis', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'XYZ Retail Chain')),
('buyer3@startuptech.com', '$2a$10$7Q2ZmB5gV8gK4.ZN4wF0E.4wGFGwGFGwGFGwGFGwGFGwGFGw2', 'Alex', 'Chen', 'ACTIVE', true, (SELECT id FROM companies WHERE name = 'StartupTech Inc'));

-- Assign BUYER role to buyer users
INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email LIKE '%@abcmfg.com' AND r.name = 'BUYER';

INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email LIKE '%@xyzretail.com' AND r.name = 'BUYER';

INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email LIKE '%@startuptech.com' AND r.name = 'BUYER';

-- Insert sample products from TechSource Solutions
INSERT INTO products (name, description, short_description, sku, slug, brand, minimum_order_quantity, company_id, category_id, is_active, is_featured) VALUES 
('Dell OptiPlex 7090', 'High-performance business desktop computer with Intel i7 processor, 16GB RAM, 512GB SSD', 'Professional desktop for business use', 'DELL-OPT-7090', 'dell-optiplex-7090', 'Dell', 1, (SELECT id FROM companies WHERE name = 'TechSource Solutions'), (SELECT id FROM categories WHERE slug = 'computers-laptops'), true, true),
('HP EliteBook 840 G8', 'Premium business laptop with 14-inch display, Intel i5 processor, 8GB RAM, 256GB SSD', 'Lightweight business laptop', 'HP-EB-840-G8', 'hp-elitebook-840-g8', 'HP', 1, (SELECT id FROM companies WHERE name = 'TechSource Solutions'), (SELECT id FROM categories WHERE slug = 'computers-laptops'), true, true),
('Cisco Catalyst 2960-X', '24-port Gigabit Ethernet switch for enterprise networking', 'Enterprise-grade network switch', 'CISCO-2960X-24', 'cisco-catalyst-2960x', 'Cisco', 1, (SELECT id FROM companies WHERE name = 'TechSource Solutions'), (SELECT id FROM categories WHERE slug = 'networking-equipment'), true, false),
('Samsung Galaxy Tab A8', '10.5-inch Android tablet for business presentations', 'Business tablet for presentations', 'SAMSUNG-TAB-A8', 'samsung-galaxy-tab-a8', 'Samsung', 5, (SELECT id FROM companies WHERE name = 'TechSource Solutions'), (SELECT id FROM categories WHERE slug = 'mobile-devices'), true, false);

-- Insert sample products from Office Pro Supply
INSERT INTO products (name, description, short_description, sku, slug, brand, minimum_order_quantity, company_id, category_id, is_active, is_featured) VALUES 
('Herman Miller Aeron Chair', 'Ergonomic office chair with lumbar support and mesh back', 'Premium ergonomic office chair', 'HM-AERON-B', 'herman-miller-aeron', 'Herman Miller', 1, (SELECT id FROM companies WHERE name = 'Office Pro Supply'), (SELECT id FROM categories WHERE slug = 'furniture'), true, true),
('IKEA BEKANT Desk', 'Modern office desk with cable management, 160x80cm', 'Modern office desk with storage', 'IKEA-BEKANT-160', 'ikea-bekant-desk', 'IKEA', 2, (SELECT id FROM companies WHERE name = 'Office Pro Supply'), (SELECT id FROM categories WHERE slug = 'furniture'), true, false),
('Canon PIXMA TR8620', 'All-in-one wireless printer with scanning and copying', 'Wireless all-in-one printer', 'CANON-TR8620', 'canon-pixma-tr8620', 'Canon', 1, (SELECT id FROM companies WHERE name = 'Office Pro Supply'), (SELECT id FROM categories WHERE slug = 'printing-paper'), true, true);

-- Insert product variations for Dell OptiPlex (different configurations)
INSERT INTO product_variations (product_id, variation_name, variation_value, sku, price, stock_quantity) VALUES 
((SELECT id FROM products WHERE sku = 'DELL-OPT-7090'), 'Configuration', 'i5/8GB/256GB SSD', 'DELL-OPT-7090-B', 899.00, 25),
((SELECT id FROM products WHERE sku = 'DELL-OPT-7090'), 'Configuration', 'i7/16GB/512GB SSD', 'DELL-OPT-7090-P', 1299.00, 15),
((SELECT id FROM products WHERE sku = 'DELL-OPT-7090'), 'Configuration', 'i7/32GB/1TB SSD', 'DELL-OPT-7090-U', 1799.00, 8);

-- Insert product variations for HP EliteBook (different memory configurations)
INSERT INTO product_variations (product_id, variation_name, variation_value, sku, price, stock_quantity) VALUES 
((SELECT id FROM products WHERE sku = 'HP-EB-840-G8'), 'Memory', '8GB RAM/256GB SSD', 'HP-EB-840-G8-8', 1199.00, 20),
((SELECT id FROM products WHERE sku = 'HP-EB-840-G8'), 'Memory', '16GB RAM/512GB SSD', 'HP-EB-840-G8-16', 1499.00, 12),
((SELECT id FROM products WHERE sku = 'HP-EB-840-G8'), 'Memory', '32GB RAM/1TB SSD', 'HP-EB-840-G8-32', 1899.00, 5);

-- Insert product variations for Herman Miller Aeron (different sizes)
INSERT INTO product_variations (product_id, variation_name, variation_value, sku, price, stock_quantity) VALUES 
((SELECT id FROM products WHERE sku = 'HM-AERON-B'), 'Size', 'Size A (Small)', 'HM-AERON-A', 1395.00, 8),
((SELECT id FROM products WHERE sku = 'HM-AERON-B'), 'Size', 'Size B (Medium)', 'HM-AERON-B-M', 1395.00, 15),
((SELECT id FROM products WHERE sku = 'HM-AERON-B'), 'Size', 'Size C (Large)', 'HM-AERON-C', 1395.00, 6);

-- Insert product variations for IKEA BEKANT (different colors)
INSERT INTO product_variations (product_id, variation_name, variation_value, sku, price, stock_quantity) VALUES 
((SELECT id FROM products WHERE sku = 'IKEA-BEKANT-160'), 'Color', 'White', 'IKEA-BEKANT-160-W', 249.00, 30),
((SELECT id FROM products WHERE sku = 'IKEA-BEKANT-160'), 'Color', 'Black-Brown', 'IKEA-BEKANT-160-BB', 249.00, 25),
((SELECT id FROM products WHERE sku = 'IKEA-BEKANT-160'), 'Color', 'Oak Veneer', 'IKEA-BEKANT-160-OAK', 299.00, 15);

-- Insert single variations for products without variants
INSERT INTO product_variations (product_id, variation_name, variation_value, sku, price, stock_quantity) VALUES 
((SELECT id FROM products WHERE sku = 'CISCO-2960X-24'), 'Standard', '24-Port', 'CISCO-2960X-24-STD', 1899.00, 10),
((SELECT id FROM products WHERE sku = 'SAMSUNG-TAB-A8'), 'Standard', '32GB WiFi', 'SAMSUNG-TAB-A8-32', 329.00, 50),
((SELECT id FROM products WHERE sku = 'CANON-TR8620'), 'Standard', 'Black', 'CANON-TR8620-BK', 199.99, 20);

-- Insert product attributes
INSERT INTO product_attributes (product_id, attribute_name, attribute_value, sort_order) VALUES 
((SELECT id FROM products WHERE sku = 'DELL-OPT-7090'), 'Processor', 'Intel Core i7-11700', 1),
((SELECT id FROM products WHERE sku = 'DELL-OPT-7090'), 'Operating System', 'Windows 11 Pro', 2),
((SELECT id FROM products WHERE sku = 'DELL-OPT-7090'), 'Graphics', 'Intel UHD Graphics 750', 3),
((SELECT id FROM products WHERE sku = 'DELL-OPT-7090'), 'Warranty', '3 Year ProSupport', 4),

((SELECT id FROM products WHERE sku = 'HM-AERON-B'), 'Material', 'Pellicle mesh fabric', 1),
((SELECT id FROM products WHERE sku = 'HM-AERON-B'), 'Weight Capacity', '350 lbs', 2),
((SELECT id FROM products WHERE sku = 'HM-AERON-B'), 'Warranty', '12 Year Manufacturer Warranty', 3),
((SELECT id FROM products WHERE sku = 'HM-AERON-B'), 'Adjustability', 'Height, tilt, arm adjustable', 4);

-- Insert sample product images (placeholder URLs)
INSERT INTO product_images (product_id, image_url, alt_text, is_primary, sort_order) VALUES 
((SELECT id FROM products WHERE sku = 'DELL-OPT-7090'), 'https://example.com/images/dell-optiplex-7090-1.jpg', 'Dell OptiPlex 7090 front view', true, 1),
((SELECT id FROM products WHERE sku = 'DELL-OPT-7090'), 'https://example.com/images/dell-optiplex-7090-2.jpg', 'Dell OptiPlex 7090 side view', false, 2),

((SELECT id FROM products WHERE sku = 'HM-AERON-B'), 'https://example.com/images/herman-miller-aeron-1.jpg', 'Herman Miller Aeron Chair', true, 1),
((SELECT id FROM products WHERE sku = 'HM-AERON-B'), 'https://example.com/images/herman-miller-aeron-2.jpg', 'Herman Miller Aeron Chair side view', false, 2),

((SELECT id FROM products WHERE sku = 'HP-EB-840-G8'), 'https://example.com/images/hp-elitebook-840-1.jpg', 'HP EliteBook 840 G8', true, 1),
((SELECT id FROM products WHERE sku = 'CANON-TR8620'), 'https://example.com/images/canon-tr8620-1.jpg', 'Canon PIXMA TR8620', true, 1);
