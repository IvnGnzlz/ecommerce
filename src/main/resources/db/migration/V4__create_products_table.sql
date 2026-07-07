CREATE TABLE products (

    id UUID PRIMARY KEY,

    name VARCHAR(255) NOT NULL,

    description TEXT,

    price NUMERIC(10,2) NOT NULL,

    currency VARCHAR(10) NOT NULL,

    file_key VARCHAR(500) NOT NULL,

    active BOOLEAN NOT NULL DEFAULT TRUE,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP

);

CREATE INDEX idx_products_active
ON products(active);