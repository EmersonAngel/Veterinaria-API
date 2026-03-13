-- 1. Tabla de Categorías
CREATE TABLE IF NOT EXISTS category (
                                        id SERIAL PRIMARY KEY,
                                        name VARCHAR(255) NOT NULL,
    description TEXT
    );

-- 2. Tabla de Productos
CREATE TABLE IF NOT EXISTS product (
                                       id SERIAL PRIMARY KEY,
                                       name VARCHAR(255) NOT NULL,
    sku VARCHAR(100) UNIQUE NOT NULL,
    description TEXT,
    species VARCHAR(100),
    batch VARCHAR(100),
    expiry_date TIMESTAMP,
    price DECIMAL(10,2),
    stock INTEGER DEFAULT 0,
    category_id INTEGER REFERENCES category(id)
    );

-- 3. Tabla de Movimientos (Historial de stock)
CREATE TABLE IF NOT EXISTS movement (
                                        id SERIAL PRIMARY KEY,
                                        product_id INTEGER REFERENCES product(id),
    type VARCHAR(20) NOT NULL, -- 'ENTRY', 'EXIT', 'ADJUSTMENT'
    quantity INTEGER NOT NULL,
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    note TEXT,
    reference VARCHAR(100)
    );

-- 4. Tabla de Facturas de Entrada
CREATE TABLE IF NOT EXISTS entry_invoice (
                                             id SERIAL PRIMARY KEY,
                                             number VARCHAR(100) UNIQUE NOT NULL,
    supplier_name VARCHAR(255),
    invoice_date TIMESTAMP,
    note TEXT
    );

-- 5. Tabla de Detalle de Factura (Items)
CREATE TABLE IF NOT EXISTS entry_invoice_item (
                                                  id SERIAL PRIMARY KEY,
                                                  entry_invoice_id INTEGER REFERENCES entry_invoice(id) ON DELETE CASCADE,
    product_id INTEGER REFERENCES product(id),
    quantity INTEGER NOT NULL,
    unit_price DECIMAL(10,2)
    );