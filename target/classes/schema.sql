CREATE TABLE IF NOT EXISTS category (
                                        id SERIAL PRIMARY KEY,
                                        name VARCHAR(255) NOT NULL UNIQUE,
    description TEXT
    );

CREATE TABLE IF NOT EXISTS product (
                                       id SERIAL PRIMARY KEY,
                                       name VARCHAR(255) NOT NULL,
    sku VARCHAR(100) UNIQUE,
    description TEXT,
    species VARCHAR(100),
    batch VARCHAR(100),
    expiry_date TIMESTAMP,
    price DOUBLE PRECISION,
    stock INTEGER,
    category_id INTEGER REFERENCES category(id)
    );