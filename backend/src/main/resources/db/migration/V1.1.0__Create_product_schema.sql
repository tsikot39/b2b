-- Product and Category Schema
-- Version: V1.1.0
-- Description: Create tables for products, categories, and related entities

-- Categories table
CREATE TABLE categories (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    slug VARCHAR(150) NOT NULL UNIQUE,
    parent_id BIGINT,
    image_url VARCHAR(500),
    sort_order INTEGER DEFAULT 0,
    is_active BOOLEAN NOT NULL DEFAULT true,
    meta_title VARCHAR(200),
    meta_description VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    version BIGINT DEFAULT 0,
    
    FOREIGN KEY (parent_id) REFERENCES categories(id) ON DELETE SET NULL
);

-- Create indexes for categories
CREATE INDEX idx_category_name ON categories(name);
CREATE INDEX idx_category_slug ON categories(slug);
CREATE INDEX idx_category_parent ON categories(parent_id);
CREATE INDEX idx_category_active ON categories(is_active);
CREATE INDEX idx_category_sort ON categories(sort_order);

-- Products table
CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    description TEXT,
    short_description VARCHAR(500),
    sku VARCHAR(100) NOT NULL,
    slug VARCHAR(250) NOT NULL UNIQUE,
    brand VARCHAR(100),
    model VARCHAR(100),
    weight DECIMAL(10,3),
    dimensions VARCHAR(50),
    color VARCHAR(50),
    material VARCHAR(100),
    warranty_period VARCHAR(50),
    minimum_order_quantity INTEGER DEFAULT 1,
    maximum_order_quantity INTEGER,
    is_active BOOLEAN NOT NULL DEFAULT true,
    is_featured BOOLEAN NOT NULL DEFAULT false,
    requires_shipping BOOLEAN NOT NULL DEFAULT true,
    tax_rate DECIMAL(5,4),
    meta_title VARCHAR(200),
    meta_description VARCHAR(500),
    company_id BIGINT NOT NULL,
    category_id BIGINT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    version BIGINT DEFAULT 0,
    
    CONSTRAINT chk_min_order_qty CHECK (minimum_order_quantity > 0),
    CONSTRAINT chk_max_order_qty CHECK (maximum_order_quantity IS NULL OR maximum_order_quantity >= minimum_order_quantity),
    CONSTRAINT chk_tax_rate CHECK (tax_rate >= 0 AND tax_rate <= 1),
    FOREIGN KEY (company_id) REFERENCES companies(id) ON DELETE CASCADE,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL
);

-- Create indexes for products
CREATE INDEX idx_product_name ON products(name);
CREATE INDEX idx_product_sku ON products(sku);
CREATE INDEX idx_product_slug ON products(slug);
CREATE INDEX idx_product_company ON products(company_id);
CREATE INDEX idx_product_category ON products(category_id);
CREATE INDEX idx_product_active ON products(is_active);
CREATE INDEX idx_product_featured ON products(is_featured);
CREATE INDEX idx_product_created ON products(created_at);

-- Product variations table (for size, color, etc. variants)
CREATE TABLE product_variations (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL,
    variation_name VARCHAR(100) NOT NULL,
    variation_value VARCHAR(100) NOT NULL,
    sku VARCHAR(100),
    price DECIMAL(12,2) NOT NULL,
    compare_at_price DECIMAL(12,2),
    cost_price DECIMAL(12,2),
    stock_quantity INTEGER NOT NULL DEFAULT 0,
    reserved_quantity INTEGER NOT NULL DEFAULT 0,
    weight DECIMAL(10,3),
    is_active BOOLEAN NOT NULL DEFAULT true,
    sort_order INTEGER DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    version BIGINT DEFAULT 0,
    
    CONSTRAINT chk_price_positive CHECK (price > 0),
    CONSTRAINT chk_compare_price CHECK (compare_at_price IS NULL OR compare_at_price >= price),
    CONSTRAINT chk_cost_price CHECK (cost_price IS NULL OR cost_price >= 0),
    CONSTRAINT chk_stock_quantity CHECK (stock_quantity >= 0),
    CONSTRAINT chk_reserved_quantity CHECK (reserved_quantity >= 0 AND reserved_quantity <= stock_quantity),
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE,
    UNIQUE(product_id, variation_name, variation_value)
);

-- Create indexes for product variations
CREATE INDEX idx_variation_product ON product_variations(product_id);
CREATE INDEX idx_variation_sku ON product_variations(sku);
CREATE INDEX idx_variation_active ON product_variations(is_active);
CREATE INDEX idx_variation_price ON product_variations(price);
CREATE INDEX idx_variation_stock ON product_variations(stock_quantity);

-- Product images table
CREATE TABLE product_images (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL,
    image_url VARCHAR(500) NOT NULL,
    alt_text VARCHAR(200),
    is_primary BOOLEAN NOT NULL DEFAULT false,
    sort_order INTEGER DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

-- Create indexes for product images
CREATE INDEX idx_image_product ON product_images(product_id);
CREATE INDEX idx_image_primary ON product_images(is_primary);
CREATE INDEX idx_image_sort ON product_images(sort_order);

-- Product attributes table (for flexible product specifications)
CREATE TABLE product_attributes (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL,
    attribute_name VARCHAR(100) NOT NULL,
    attribute_value TEXT NOT NULL,
    sort_order INTEGER DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

-- Create indexes for product attributes
CREATE INDEX idx_attribute_product ON product_attributes(product_id);
CREATE INDEX idx_attribute_name ON product_attributes(attribute_name);

-- Product reviews table
CREATE TABLE product_reviews (
    id BIGSERIAL PRIMARY KEY,
    product_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    rating INTEGER NOT NULL,
    title VARCHAR(200),
    review_text TEXT,
    is_verified_purchase BOOLEAN NOT NULL DEFAULT false,
    is_approved BOOLEAN NOT NULL DEFAULT false,
    helpful_count INTEGER DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP,
    
    CONSTRAINT chk_rating_range CHECK (rating >= 1 AND rating <= 5),
    CONSTRAINT chk_helpful_count CHECK (helpful_count >= 0),
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    UNIQUE(product_id, user_id)
);

-- Create indexes for product reviews
CREATE INDEX idx_review_product ON product_reviews(product_id);
CREATE INDEX idx_review_user ON product_reviews(user_id);
CREATE INDEX idx_review_rating ON product_reviews(rating);
CREATE INDEX idx_review_approved ON product_reviews(is_approved);
CREATE INDEX idx_review_created ON product_reviews(created_at);

-- Comments for documentation
COMMENT ON TABLE categories IS 'Product categories with hierarchical structure';
COMMENT ON TABLE products IS 'Main products table with basic product information';
COMMENT ON TABLE product_variations IS 'Product variants (size, color, etc.) with individual pricing and stock';
COMMENT ON TABLE product_images IS 'Product images with ordering and primary image designation';
COMMENT ON TABLE product_attributes IS 'Flexible product specifications and attributes';
COMMENT ON TABLE product_reviews IS 'Customer reviews and ratings for products';

COMMENT ON COLUMN products.minimum_order_quantity IS 'Minimum quantity required for purchase';
COMMENT ON COLUMN products.maximum_order_quantity IS 'Maximum quantity allowed per order (NULL = unlimited)';
COMMENT ON COLUMN product_variations.reserved_quantity IS 'Quantity reserved for pending orders';
COMMENT ON COLUMN product_reviews.is_verified_purchase IS 'Whether reviewer actually purchased the product';
