CREATE DATABASE IF NOT EXISTS idcard;
USE idcard;

-- Create the users table
CREATE TABLE IF NOT EXISTS users (
    username VARCHAR(255) PRIMARY KEY,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(20) NOT NULL
);
CREATE TABLE id_cards (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100),
    name VARCHAR(100),
    roll_number VARCHAR(50),
    course VARCHAR(100),
    valid_until VARCHAR(20),
    gender VARCHAR(10),
    school VARCHAR(100),
    branch VARCHAR(100),
    address TEXT,
    blood_group VARCHAR(10),
    phone VARCHAR(15),
    emergency_contact VARCHAR(15),
    photo LONGBLOB
);
SELECT * FROM users;
SELECT * FROM users WHERE username = 'swetha';

SELECT * FROM id_cards;
SELECT * FROM id_cards WHERE username = 'swetha';

SELECT u.username, u.email, i.name, i.roll_number
FROM users u
JOIN id_cards i ON u.username = i.username;



DROP DATABASE IF EXISTS idcard;
