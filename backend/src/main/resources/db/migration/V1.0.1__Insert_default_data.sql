-- Insert default roles and permissions
-- Version: V1.0.1
-- Description: Setup default roles, permissions, and admin user

-- Insert default roles
INSERT INTO roles (name, description) VALUES 
('ADMIN', 'System administrator with full access'),
('VENDOR', 'Vendor/Supplier with product management capabilities'),
('BUYER', 'Buyer/Customer with purchasing capabilities'),
('COMPANY_ADMIN', 'Company administrator with user management within company'),
('SALES_REP', 'Sales representative with order management capabilities');

-- Insert default permissions
INSERT INTO permissions (name, description, resource, action) VALUES 
-- User management
('USER_READ', 'Read user information', 'USER', 'READ'),
('USER_CREATE', 'Create new users', 'USER', 'CREATE'),
('USER_UPDATE', 'Update user information', 'USER', 'UPDATE'),
('USER_DELETE', 'Delete users', 'USER', 'DELETE'),

-- Company management
('COMPANY_READ', 'Read company information', 'COMPANY', 'READ'),
('COMPANY_CREATE', 'Create new companies', 'COMPANY', 'CREATE'),
('COMPANY_UPDATE', 'Update company information', 'COMPANY', 'UPDATE'),
('COMPANY_DELETE', 'Delete companies', 'COMPANY', 'DELETE'),

-- Product management
('PRODUCT_READ', 'Read product information', 'PRODUCT', 'READ'),
('PRODUCT_CREATE', 'Create new products', 'PRODUCT', 'CREATE'),
('PRODUCT_UPDATE', 'Update product information', 'PRODUCT', 'UPDATE'),
('PRODUCT_DELETE', 'Delete products', 'PRODUCT', 'DELETE'),

-- Order management
('ORDER_READ', 'Read order information', 'ORDER', 'READ'),
('ORDER_CREATE', 'Create new orders', 'ORDER', 'CREATE'),
('ORDER_UPDATE', 'Update order information', 'ORDER', 'UPDATE'),
('ORDER_DELETE', 'Delete orders', 'ORDER', 'DELETE'),

-- Category management
('CATEGORY_READ', 'Read category information', 'CATEGORY', 'READ'),
('CATEGORY_CREATE', 'Create new categories', 'CATEGORY', 'CREATE'),
('CATEGORY_UPDATE', 'Update category information', 'CATEGORY', 'UPDATE'),
('CATEGORY_DELETE', 'Delete categories', 'CATEGORY', 'DELETE'),

-- Report access
('REPORT_READ', 'Access reports', 'REPORT', 'READ'),
('REPORT_CREATE', 'Generate reports', 'REPORT', 'CREATE'),

-- System administration
('SYSTEM_CONFIG', 'System configuration access', 'SYSTEM', 'CONFIG'),
('AUDIT_READ', 'Read audit logs', 'AUDIT', 'READ');

-- Assign permissions to roles
-- ADMIN role gets all permissions
INSERT INTO role_permissions (role_id, permission_id) 
SELECT r.id, p.id FROM roles r CROSS JOIN permissions p WHERE r.name = 'ADMIN';

-- VENDOR role permissions
INSERT INTO role_permissions (role_id, permission_id) 
SELECT r.id, p.id FROM roles r, permissions p 
WHERE r.name = 'VENDOR' AND p.name IN (
    'PRODUCT_READ', 'PRODUCT_CREATE', 'PRODUCT_UPDATE', 'PRODUCT_DELETE',
    'ORDER_READ', 'ORDER_UPDATE',
    'CATEGORY_READ',
    'COMPANY_READ', 'COMPANY_UPDATE',
    'USER_READ'
);

-- BUYER role permissions
INSERT INTO role_permissions (role_id, permission_id) 
SELECT r.id, p.id FROM roles r, permissions p 
WHERE r.name = 'BUYER' AND p.name IN (
    'PRODUCT_READ',
    'ORDER_READ', 'ORDER_CREATE', 'ORDER_UPDATE',
    'CATEGORY_READ',
    'COMPANY_READ',
    'USER_READ'
);

-- COMPANY_ADMIN role permissions
INSERT INTO role_permissions (role_id, permission_id) 
SELECT r.id, p.id FROM roles r, permissions p 
WHERE r.name = 'COMPANY_ADMIN' AND p.name IN (
    'USER_READ', 'USER_CREATE', 'USER_UPDATE',
    'PRODUCT_READ', 'PRODUCT_CREATE', 'PRODUCT_UPDATE', 'PRODUCT_DELETE',
    'ORDER_READ', 'ORDER_UPDATE',
    'CATEGORY_READ',
    'COMPANY_READ', 'COMPANY_UPDATE',
    'REPORT_READ', 'REPORT_CREATE'
);

-- SALES_REP role permissions
INSERT INTO role_permissions (role_id, permission_id) 
SELECT r.id, p.id FROM roles r, permissions p 
WHERE r.name = 'SALES_REP' AND p.name IN (
    'ORDER_READ', 'ORDER_CREATE', 'ORDER_UPDATE',
    'PRODUCT_READ',
    'COMPANY_READ',
    'USER_READ',
    'REPORT_READ'
);

-- Create default admin company
INSERT INTO companies (name, description, status, industry) VALUES 
('System Administration', 'Default company for system administrators', 'ACTIVE', 'Technology');

-- Create default admin user (password: admin123)
-- Note: This should be changed immediately after first login
INSERT INTO users (
    email, 
    password, 
    first_name, 
    last_name, 
    status, 
    email_verified, 
    company_id
) VALUES (
    'admin@b2bmarketplace.com',
    '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2uheWG/igi.', -- password: admin123
    'System',
    'Administrator',
    'ACTIVE',
    true,
    (SELECT id FROM companies WHERE name = 'System Administration')
);

-- Assign ADMIN role to default admin user
INSERT INTO user_roles (user_id, role_id) 
SELECT u.id, r.id FROM users u, roles r 
WHERE u.email = 'admin@b2bmarketplace.com' AND r.name = 'ADMIN';
