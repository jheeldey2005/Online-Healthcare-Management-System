CREATE DATABASE IF NOT EXISTS healthcare;
USE healthcare;

CREATE TABLE IF NOT EXISTS patient (
    patient_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    dob DATE,
    contact VARCHAR(20),
    address TEXT
);