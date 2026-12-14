-- Sheed's Cafe database schema reconstructed from the Java DAOs.
-- Creates empty tables. Existing tables and records are preserved.
CREATE DATABASE IF NOT EXISTS s76149_sheeds_db
    CHARACTER SET utf8mb4;
USE s76149_sheeds_db;

CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(100) PRIMARY KEY,
    email VARCHAR(254) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'customer'
);

CREATE TABLE IF NOT EXISTS menu (
    item_id VARCHAR(32) PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    category VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'Available'
);

CREATE TABLE IF NOT EXISTS orders (
    order_id INT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    item_name VARCHAR(150) NOT NULL,
    quantity INT NOT NULL,
    order_type VARCHAR(30) NOT NULL,
    total_amount DECIMAL(12, 2) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'Pending'
);

CREATE TABLE IF NOT EXISTS reviews (
    review_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    rating INT NOT NULL,
    comments TEXT NOT NULL,
    customer_name VARCHAR(100) NOT NULL
);

-- MessageDAO inserts values without a column list. Preserve this order.
CREATE TABLE IF NOT EXISTS messages (
    message_id VARCHAR(32) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(254) NOT NULL,
    content TEXT NOT NULL
);

SHOW TABLES;

-- After registering in the app, replace the username and run this separately.
-- UPDATE s76149_sheeds_db.users SET role = 'admin'
-- WHERE username = 'your_registered_username';
