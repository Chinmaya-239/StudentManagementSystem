-- ============================================================
-- Student Management System — Database Schema
-- Run this once in MySQL before starting the application:
--   mysql -u root -p < sql/schema.sql
-- ============================================================

CREATE DATABASE IF NOT EXISTS student_management_db;
USE student_management_db;

CREATE TABLE IF NOT EXISTS students (
    id      INT AUTO_INCREMENT PRIMARY KEY,
    name    VARCHAR(100)  NOT NULL,
    email   VARCHAR(150)  NOT NULL UNIQUE,
    age     INT           NOT NULL,
    course  VARCHAR(100)  NOT NULL,
    marks   DECIMAL(5,2)  NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Optional sample data for quick testing
INSERT INTO students (name, email, age, course, marks) VALUES
    ('Aarav Sharma',  'aarav.sharma@example.com',  20, 'Computer Science', 88.50),
    ('Priya Nair',    'priya.nair@example.com',    21, 'Information Tech', 92.75),
    ('Rohan Gupta',   'rohan.gupta@example.com',   19, 'Computer Science', 75.00),
    ('Sneha Reddy',   'sneha.reddy@example.com',   22, 'Electronics',      81.20);
