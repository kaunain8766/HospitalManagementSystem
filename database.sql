CREATE DATABASE hospital_db;
USE hospital_db;

CREATE TABLE patient (
    pid INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    disease VARCHAR(100)
);

CREATE TABLE doctor (
    did INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    specialization VARCHAR(100)
);

CREATE TABLE appointment (
    aid INT AUTO_INCREMENT PRIMARY KEY,
    pid INT,
    did INT,
    date VARCHAR(20),
    FOREIGN KEY (pid) REFERENCES patient(pid),
    FOREIGN KEY (did) REFERENCES doctor(did)
);
