CREATE DATABASE IF NOT EXISTS INVENTORY_MANAGEMENT;
USE INVENTORY_MANAGEMENT;

CREATE TABLE Users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL,
    status VARCHAR(20) DEFAULT 'active'
);

-- Insert sample admin user
INSERT INTO Users (user_id,username, password, role)
VALUES (1,'admin28', '12345', 'admin');

-- Insert sample staff user
INSERT INTO Users (username, password, role)
VALUES ('staff28', '12345', 'staff');

-- Check the table
SELECT * FROM Users;

CREATE TABLE categories (
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL UNIQUE
);


CREATE TABLE products (
    product_id INT AUTO_INCREMENT PRIMARY KEY,
    product_name VARCHAR(150) NOT NULL,
    category_id INT,
    price DECIMAL(10,2) NOT NULL,
    stock_quantity INT DEFAULT 0,
    FOREIGN KEY (category_id) REFERENCES categories(category_id)
        ON UPDATE CASCADE ON DELETE SET NULL
);

ALTER TABLE products
ADD COLUMN low_stock_threshold INT DEFAULT 10;


-- Check the table
SELECT * FROM products;

SELECT * FROM categories;


CREATE TABLE suppliers (
    supplier_id INT AUTO_INCREMENT PRIMARY KEY,
    supplier_name VARCHAR(150) NOT NULL
);


CREATE TABLE supplier_products (
    supplier_product_id INT AUTO_INCREMENT PRIMARY KEY,
    supplier_id INT NOT NULL,
    product_id INT NOT NULL,

    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id)
        ON UPDATE CASCADE ON DELETE CASCADE,

    FOREIGN KEY (product_id) REFERENCES products(product_id)
        ON UPDATE CASCADE ON DELETE CASCADE
);

ALTER TABLE supplier_products
ADD COLUMN date_added TIMESTAMP DEFAULT CURRENT_TIMESTAMP;


CREATE TABLE reorder_requests (
    request_id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    supplier_id INT,
    requested_quantity INT NOT NULL,
    status ENUM('PENDING', 'APPROVED', 'RECEIVED') DEFAULT 'PENDING',
    request_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (product_id) REFERENCES products(product_id)
        ON UPDATE CASCADE ON DELETE CASCADE,

    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id)
        ON UPDATE CASCADE ON DELETE SET NULL
);

INSERT INTO categories (category_name)
VALUES ('Electronics'), ('Furniture'), ('Stationery');

INSERT INTO categories (category_name)
VALUES ('Medicines'),('Food');


INSERT INTO suppliers (supplier_name)
VALUES
('ABC Supplies'),
('Global Stationery');

INSERT INTO supplier_products (supplier_id, product_id)
VALUES
(1, 1),
(2, 3);


-- Create stock_inflow table
CREATE TABLE stock_inflow (
    inflow_id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    quantity_received INT NOT NULL,
    supplier_id INT,
    inflow_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,  -- Store current date and time of inflow

    FOREIGN KEY (product_id) REFERENCES products(product_id)
        ON UPDATE CASCADE ON DELETE CASCADE,

    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id)
        ON UPDATE CASCADE ON DELETE SET NULL
);


-- Create the stock_outflow table
CREATE TABLE stock_outflow (
    outflow_id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    reason ENUM('Sale', 'Damage', 'Expired') NOT NULL,
    outflow_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (product_id) REFERENCES products(product_id)
        ON UPDATE CASCADE ON DELETE CASCADE
);

SELECT * FROM stock_outflow;

INSERT INTO products (product_id,product_name, category_id, price, stock_quantity, low_stock_threshold)
VALUES 
(13,'Disperene', 1, 100.00, 50, 10)


SELECT * FROM suppliers;

DELETE FROM suppliers
WHERE supplier_id = 3;

ALTER TABLE suppliers
DROP COLUMN contact_person;



INSERT INTO categories (category_name)
VALUES ('Fruit')


ALTER TABLE suppliers
ADD COLUMN contact_person VARCHAR(100),
ADD COLUMN phone VARCHAR(50),
ADD COLUMN email VARCHAR(100),
ADD COLUMN address VARCHAR(255);
