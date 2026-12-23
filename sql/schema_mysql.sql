-- MySQL-compatible schema (also tested with H2 MODE=MySQL)
CREATE TABLE IF NOT EXISTS lab_sensors (
    id VARCHAR(32) PRIMARY KEY,
    name VARCHAR(120) NOT NULL,
    category VARCHAR(64) NOT NULL,
    last_reading DOUBLE NOT NULL
);
