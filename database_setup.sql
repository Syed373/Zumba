-- ============================================================
-- Zumba App - Database Setup Script
-- Run this in MySQL Workbench or MySQL CLI before starting app
-- ============================================================

CREATE DATABASE IF NOT EXISTS zumba_db;
USE zumba_db;

-- -----------------------------------------------
-- Table: batches
-- -----------------------------------------------
CREATE TABLE IF NOT EXISTS batches (
    bid        INT AUTO_INCREMENT PRIMARY KEY,
    batch_name VARCHAR(100)  NOT NULL,
    timing     VARCHAR(50)   NOT NULL,   -- e.g. "Morning 6AM" / "Evening 6PM"
    capacity   INT           NOT NULL DEFAULT 20
);

-- -----------------------------------------------
-- Table: participants
-- -----------------------------------------------
CREATE TABLE IF NOT EXISTS participants (
    pid   INT AUTO_INCREMENT PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    phone VARCHAR(20)  NOT NULL,
    email VARCHAR(100) NOT NULL,
    bid   INT          NOT NULL,
    FOREIGN KEY (bid) REFERENCES batches(bid) ON DELETE CASCADE
);

-- -----------------------------------------------
-- Sample seed data (optional - for testing)
-- -----------------------------------------------
INSERT INTO batches (batch_name, timing, capacity) VALUES
    ('Batch A', 'Morning 6:00 AM',  20),
    ('Batch B', 'Morning 8:00 AM',  20),
    ('Batch C', 'Evening 5:00 PM',  20),
    ('Batch D', 'Evening 7:00 PM',  20);

INSERT INTO participants (name, phone, email, bid) VALUES
    ('Alice Johnson', '+91 98765 43210', 'alice@example.com', 1),
    ('Bob Smith',     '+91 91234 56789', 'bob@example.com',   1),
    ('Carol White',   '+91 99999 11111', 'carol@example.com', 3);
