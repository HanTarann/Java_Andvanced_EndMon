CREATE DATABASE cyber_center_management;
USE cyber_center_management;

-- ========================
-- USERS
-- ========================
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) UNIQUE,	
    balance DECIMAL(12,2) DEFAULT 0 CHECK(balance >= 0),
    role ENUM('ADMIN','STAFF','CUSTOMER') NOT NULL,
    status ENUM('ACTIVE','BANNED') DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_users_role ON users(role);

-- ========================
-- PC ZONES
-- ========================
CREATE TABLE pc_zones(
    zone_id INT AUTO_INCREMENT PRIMARY KEY,
    zone_name VARCHAR(50) UNIQUE NOT NULL,
    description TEXT
);

-- ========================
-- PCS
-- ========================
CREATE TABLE pcs (
    pc_id INT AUTO_INCREMENT PRIMARY KEY,
    pc_number VARCHAR(20) UNIQUE NOT NULL,
    zone_id INT NOT NULL,
    configuration TEXT,
    price_per_hour DECIMAL(10,2) NOT NULL CHECK(price_per_hour >= 0),
    status ENUM('AVAILABLE','IN_USE','MAINTENANCE') DEFAULT 'AVAILABLE',

    FOREIGN KEY (zone_id)
        REFERENCES pc_zones(zone_id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

CREATE INDEX idx_pc_zone ON pcs(zone_id);

-- ========================
-- SERVICES
-- ========================
CREATE TABLE services (
    service_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    description TEXT,
    price DECIMAL(10,2) NOT NULL CHECK(price >= 0),
    stock INT DEFAULT 0 CHECK(stock >= 0),
    status ENUM('AVAILABLE','OUT_OF_STOCK','DISABLED') DEFAULT 'AVAILABLE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- ========================
-- BOOKINGS
-- ========================
CREATE TABLE bookings (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    pc_id INT NOT NULL,
    start_time DATETIME,
    end_time DATETIME,
    total_cost DECIMAL(10,2) DEFAULT 0,

    status ENUM(
        'PENDING',
        'CONFIRMED',
        'SERVING',
        'COMPLETED',
        'CANCELLED'
    ) DEFAULT 'PENDING',

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE,

    FOREIGN KEY (pc_id)
        REFERENCES pcs(pc_id)
        ON DELETE RESTRICT
);

CREATE INDEX idx_booking_user ON bookings(user_id);
CREATE INDEX idx_booking_pc ON bookings(pc_id);

-- ========================
-- ORDERS
-- ========================
CREATE TABLE orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    booking_id INT,
    user_id INT,

    status ENUM(
        'PENDING',
        'PREPARING',
        'SERVED',
        'PAID'
    ) DEFAULT 'PENDING',

    total_amount DECIMAL(10,2) DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (booking_id)
        REFERENCES bookings(booking_id)
        ON DELETE SET NULL,

    FOREIGN KEY (user_id)
        REFERENCES users(user_id)
        ON DELETE SET NULL
);

CREATE INDEX idx_order_user ON orders(user_id);

-- ========================
-- ORDER ITEMS
-- ========================
CREATE TABLE order_items (
    order_item_id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    service_id INT NOT NULL,

    quantity INT NOT NULL CHECK(quantity > 0),
    price DECIMAL(10,2) NOT NULL,

    FOREIGN KEY (order_id)
        REFERENCES orders(order_id)
        ON DELETE CASCADE,

    FOREIGN KEY (service_id)
        REFERENCES services(service_id)
);

-- ========================
-- TRANSACTIONS
-- ========================
CREATE TABLE transactions (
    transaction_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    amount DECIMAL(12,2) NOT NULL,
    type ENUM(
        'DEPOSIT',
        'PAYMENT_BOOKING',
        'PAYMENT_FOOD',
        'REFUND'
    ),
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (user_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE
);

CREATE INDEX idx_transaction_user ON transactions(user_id);

INSERT INTO users(username,password_hash,full_name,phone,balance,role)
VALUES ('admin','123456','Admin','000',0,'ADMIN');

-- STAFF
INSERT INTO users(username,password_hash,full_name,phone,balance,role)
VALUES ('staff','123456','Staff','111',0,'STAFF');

INSERT INTO services(name, description, price, stock) VALUES
('Mi tom trung', 'Mi tom them trung ga', 15000, 50),
('Sting dau', 'Nuoc giai khat Sting dau', 12000, 100),
('Coca cola', 'Nuoc ngot Coca Cola lon', 10000, 80),
('Tra dao', 'Tra dao mat lanh', 20000, 40),
('Xuc xich ran', 'Xuc xich chien nong', 18000, 60);

INSERT INTO pc_zones(zone_name, description) VALUES
('STANDARD', 'Khu máy thường'),
('VIP', 'Khu máy cấu hình cao'),
('STREAM', 'Phòng stream / livestream');

INSERT INTO pcs(pc_number, zone_id, configuration, price_per_hour, status) VALUES
('PC01',1,'i5-12400F / RTX 3060 / 16GB RAM',10000,'AVAILABLE'),
('PC02',1,'i5-12400F / RTX 3060 / 16GB RAM',10000,'AVAILABLE'),
('PC03',1,'i5-12400F / RTX 3060 / 16GB RAM',10000,'AVAILABLE'),
('PCVIP01',2,'i7-13700K / RTX 4070 / 32GB RAM',20000,'AVAILABLE'),
('PCVIP02',2,'i7-13700K / RTX 4070 / 32GB RAM',20000,'AVAILABLE'),
('STREAM01',3,'Ryzen 9 / RTX 4080 / 32GB RAM',30000,'MAINTENANCE');

ALTER TABLE bookings ADD COLUMN hours INT DEFAULT 0;
ALTER TABLE transactions MODIFY COLUMN type VARCHAR(50);