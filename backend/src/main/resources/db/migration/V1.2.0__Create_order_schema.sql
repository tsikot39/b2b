-- Order and Shopping Cart Schema
-- Version: V1.2.0
-- Description: Create tables for orders, shopping cart, and related entities

-- Shopping cart table
CREATE TABLE shopping_carts (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    session_id VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create indexes for shopping carts
CREATE INDEX idx_cart_user ON shopping_carts(user_id);
CREATE INDEX idx_cart_session ON shopping_carts(session_id);

-- Shopping cart items table
CREATE TABLE shopping_cart_items (
    id BIGSERIAL PRIMARY KEY,
    cart_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    product_variation_id BIGINT,
    quantity INTEGER NOT NULL,
    unit_price DECIMAL(12,2) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    
    CONSTRAINT chk_cart_quantity CHECK (quantity > 0),
    CONSTRAINT chk_cart_price CHECK (unit_price > 0),
    FOREIGN KEY (cart_id) REFERENCES shopping_carts(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE,
    FOREIGN KEY (product_variation_id) REFERENCES product_variations(id) ON DELETE CASCADE,
    UNIQUE(cart_id, product_id, product_variation_id)
);

-- Create indexes for cart items
CREATE INDEX idx_cart_item_cart ON shopping_cart_items(cart_id);
CREATE INDEX idx_cart_item_product ON shopping_cart_items(product_id);
CREATE INDEX idx_cart_item_variation ON shopping_cart_items(product_variation_id);

-- Orders table
CREATE TABLE orders (
    id BIGSERIAL PRIMARY KEY,
    order_number VARCHAR(50) NOT NULL UNIQUE,
    buyer_user_id BIGINT NOT NULL,
    buyer_company_id BIGINT NOT NULL,
    vendor_company_id BIGINT NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    payment_status VARCHAR(30) NOT NULL DEFAULT 'PENDING',
    payment_method VARCHAR(50),
    currency VARCHAR(3) NOT NULL DEFAULT 'USD',
    
    -- Pricing
    subtotal DECIMAL(12,2) NOT NULL,
    tax_amount DECIMAL(12,2) NOT NULL DEFAULT 0,
    shipping_amount DECIMAL(12,2) NOT NULL DEFAULT 0,
    discount_amount DECIMAL(12,2) NOT NULL DEFAULT 0,
    total_amount DECIMAL(12,2) NOT NULL,
    
    -- Billing address
    billing_first_name VARCHAR(50),
    billing_last_name VARCHAR(50),
    billing_company VARCHAR(200),
    billing_address_line1 VARCHAR(200),
    billing_address_line2 VARCHAR(200),
    billing_city VARCHAR(100),
    billing_state VARCHAR(100),
    billing_postal_code VARCHAR(20),
    billing_country VARCHAR(100),
    billing_phone VARCHAR(20),
    
    -- Shipping address
    shipping_first_name VARCHAR(50),
    shipping_last_name VARCHAR(50),
    shipping_company VARCHAR(200),
    shipping_address_line1 VARCHAR(200),
    shipping_address_line2 VARCHAR(200),
    shipping_city VARCHAR(100),
    shipping_state VARCHAR(100),
    shipping_postal_code VARCHAR(20),
    shipping_country VARCHAR(100),
    shipping_phone VARCHAR(20),
    
    -- Dates
    order_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    requested_delivery_date DATE,
    shipped_date TIMESTAMP,
    delivered_date TIMESTAMP,
    cancelled_date TIMESTAMP,
    
    -- Additional info
    notes TEXT,
    internal_notes TEXT,
    tracking_number VARCHAR(100),
    shipping_carrier VARCHAR(100),
    
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    version BIGINT DEFAULT 0,
    
    CONSTRAINT chk_order_status CHECK (status IN ('PENDING', 'CONFIRMED', 'PROCESSING', 'SHIPPED', 'DELIVERED', 'CANCELLED', 'RETURNED')),
    CONSTRAINT chk_payment_status CHECK (payment_status IN ('PENDING', 'AUTHORIZED', 'PAID', 'FAILED', 'REFUNDED', 'PARTIALLY_REFUNDED')),
    CONSTRAINT chk_subtotal CHECK (subtotal >= 0),
    CONSTRAINT chk_tax_amount CHECK (tax_amount >= 0),
    CONSTRAINT chk_shipping_amount CHECK (shipping_amount >= 0),
    CONSTRAINT chk_discount_amount CHECK (discount_amount >= 0),
    CONSTRAINT chk_total_amount CHECK (total_amount >= 0),
    FOREIGN KEY (buyer_user_id) REFERENCES users(id) ON DELETE RESTRICT,
    FOREIGN KEY (buyer_company_id) REFERENCES companies(id) ON DELETE RESTRICT,
    FOREIGN KEY (vendor_company_id) REFERENCES companies(id) ON DELETE RESTRICT
);

-- Create indexes for orders
CREATE INDEX idx_order_number ON orders(order_number);
CREATE INDEX idx_order_buyer_user ON orders(buyer_user_id);
CREATE INDEX idx_order_buyer_company ON orders(buyer_company_id);
CREATE INDEX idx_order_vendor_company ON orders(vendor_company_id);
CREATE INDEX idx_order_status ON orders(status);
CREATE INDEX idx_order_payment_status ON orders(payment_status);
CREATE INDEX idx_order_date ON orders(order_date);
CREATE INDEX idx_order_created ON orders(created_at);
CREATE INDEX idx_order_tracking ON orders(tracking_number);

-- Order items table
CREATE TABLE order_items (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    product_variation_id BIGINT,
    product_name VARCHAR(200) NOT NULL,
    product_sku VARCHAR(100) NOT NULL,
    variation_details VARCHAR(500),
    quantity INTEGER NOT NULL,
    unit_price DECIMAL(12,2) NOT NULL,
    total_price DECIMAL(12,2) NOT NULL,
    tax_rate DECIMAL(5,4),
    tax_amount DECIMAL(12,2) DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT chk_item_quantity CHECK (quantity > 0),
    CONSTRAINT chk_item_unit_price CHECK (unit_price > 0),
    CONSTRAINT chk_item_total_price CHECK (total_price > 0),
    CONSTRAINT chk_item_tax_rate CHECK (tax_rate IS NULL OR (tax_rate >= 0 AND tax_rate <= 1)),
    CONSTRAINT chk_item_tax_amount CHECK (tax_amount >= 0),
    FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE RESTRICT,
    FOREIGN KEY (product_variation_id) REFERENCES product_variations(id) ON DELETE RESTRICT
);

-- Create indexes for order items
CREATE INDEX idx_order_item_order ON order_items(order_id);
CREATE INDEX idx_order_item_product ON order_items(product_id);
CREATE INDEX idx_order_item_variation ON order_items(product_variation_id);

-- Order status history table
CREATE TABLE order_status_history (
    id BIGSERIAL PRIMARY KEY,
    order_id BIGINT NOT NULL,
    old_status VARCHAR(30),
    new_status VARCHAR(30) NOT NULL,
    changed_by_user_id BIGINT,
    change_reason VARCHAR(500),
    notes TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
    FOREIGN KEY (changed_by_user_id) REFERENCES users(id) ON DELETE SET NULL
);

-- Create indexes for order status history
CREATE INDEX idx_status_history_order ON order_status_history(order_id);
CREATE INDEX idx_status_history_user ON order_status_history(changed_by_user_id);
CREATE INDEX idx_status_history_created ON order_status_history(created_at);

-- Quotations table (for B2B price negotiations)
CREATE TABLE quotations (
    id BIGSERIAL PRIMARY KEY,
    quotation_number VARCHAR(50) NOT NULL UNIQUE,
    buyer_user_id BIGINT NOT NULL,
    buyer_company_id BIGINT NOT NULL,
    vendor_company_id BIGINT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
    currency VARCHAR(3) NOT NULL DEFAULT 'USD',
    
    -- Pricing
    subtotal DECIMAL(12,2) NOT NULL,
    tax_amount DECIMAL(12,2) NOT NULL DEFAULT 0,
    shipping_amount DECIMAL(12,2) NOT NULL DEFAULT 0,
    discount_amount DECIMAL(12,2) NOT NULL DEFAULT 0,
    total_amount DECIMAL(12,2) NOT NULL,
    
    valid_until DATE,
    terms_and_conditions TEXT,
    notes TEXT,
    internal_notes TEXT,
    
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    version BIGINT DEFAULT 0,
    
    CONSTRAINT chk_quotation_status CHECK (status IN ('DRAFT', 'SENT', 'VIEWED', 'ACCEPTED', 'REJECTED', 'EXPIRED', 'CONVERTED')),
    CONSTRAINT chk_quotation_subtotal CHECK (subtotal >= 0),
    CONSTRAINT chk_quotation_tax CHECK (tax_amount >= 0),
    CONSTRAINT chk_quotation_shipping CHECK (shipping_amount >= 0),
    CONSTRAINT chk_quotation_discount CHECK (discount_amount >= 0),
    CONSTRAINT chk_quotation_total CHECK (total_amount >= 0),
    FOREIGN KEY (buyer_user_id) REFERENCES users(id) ON DELETE RESTRICT,
    FOREIGN KEY (buyer_company_id) REFERENCES companies(id) ON DELETE RESTRICT,
    FOREIGN KEY (vendor_company_id) REFERENCES companies(id) ON DELETE RESTRICT
);

-- Create indexes for quotations
CREATE INDEX idx_quotation_number ON quotations(quotation_number);
CREATE INDEX idx_quotation_buyer_user ON quotations(buyer_user_id);
CREATE INDEX idx_quotation_buyer_company ON quotations(buyer_company_id);
CREATE INDEX idx_quotation_vendor_company ON quotations(vendor_company_id);
CREATE INDEX idx_quotation_status ON quotations(status);
CREATE INDEX idx_quotation_valid_until ON quotations(valid_until);
CREATE INDEX idx_quotation_created ON quotations(created_at);

-- Quotation items table
CREATE TABLE quotation_items (
    id BIGSERIAL PRIMARY KEY,
    quotation_id BIGINT NOT NULL,
    product_id BIGINT NOT NULL,
    product_variation_id BIGINT,
    product_name VARCHAR(200) NOT NULL,
    product_sku VARCHAR(100) NOT NULL,
    variation_details VARCHAR(500),
    quantity INTEGER NOT NULL,
    unit_price DECIMAL(12,2) NOT NULL,
    total_price DECIMAL(12,2) NOT NULL,
    notes TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT chk_quote_item_quantity CHECK (quantity > 0),
    CONSTRAINT chk_quote_item_unit_price CHECK (unit_price > 0),
    CONSTRAINT chk_quote_item_total_price CHECK (total_price > 0),
    FOREIGN KEY (quotation_id) REFERENCES quotations(id) ON DELETE CASCADE,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE RESTRICT,
    FOREIGN KEY (product_variation_id) REFERENCES product_variations(id) ON DELETE RESTRICT
);

-- Create indexes for quotation items
CREATE INDEX idx_quotation_item_quotation ON quotation_items(quotation_id);
CREATE INDEX idx_quotation_item_product ON quotation_items(product_id);
CREATE INDEX idx_quotation_item_variation ON quotation_items(product_variation_id);

-- Comments for documentation
COMMENT ON TABLE shopping_carts IS 'User shopping carts for temporary item storage';
COMMENT ON TABLE shopping_cart_items IS 'Individual items in shopping carts';
COMMENT ON TABLE orders IS 'Customer orders with billing, shipping, and payment information';
COMMENT ON TABLE order_items IS 'Individual line items within orders';
COMMENT ON TABLE order_status_history IS 'Audit trail for order status changes';
COMMENT ON TABLE quotations IS 'Price quotations for B2B negotiations';
COMMENT ON TABLE quotation_items IS 'Individual line items within quotations';

COMMENT ON COLUMN orders.order_number IS 'Human-readable order number for customer reference';
COMMENT ON COLUMN orders.requested_delivery_date IS 'Customer requested delivery date';
COMMENT ON COLUMN order_items.variation_details IS 'Snapshot of variation details at time of order';
COMMENT ON COLUMN quotations.valid_until IS 'Expiration date for the quotation';
COMMENT ON COLUMN quotations.terms_and_conditions IS 'Specific terms for this quotation';
