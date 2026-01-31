CREATE DATABASE project;
USE project;

CREATE TABLE hotel (
    r_id INT AUTO_INCREMENT PRIMARY KEY,
    g_name VARCHAR(50),
    cont_no VARCHAR(15),
    address VARCHAR(100),
    room_no INT UNIQUE,
    checkin_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
