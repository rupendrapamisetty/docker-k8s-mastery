-- database/init.sql

CREATE DATABASE IF NOT EXISTS employee_db;
USE employee_db;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    role VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Seed some dummy data so we have something to show on the Frontend later
INSERT INTO users (name, role) VALUES ('Alice', 'Developer');
INSERT INTO users (name, role) VALUES ('Bob', 'Manager');
INSERT INTO users (name, role) VALUES ('Charlie', 'DevOps Engineer');