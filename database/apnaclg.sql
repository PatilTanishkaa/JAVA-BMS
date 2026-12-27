CREATE DATABASE insta_db;
USE insta_db;
CREATE TABLE user(
id INT PRIMARY KEY,
age INT,
name VARCHAR(30) NOT NULL,
email VARCHAR(50) UNIQUE,
followers INT DEFAULT 0,
following INT,
constraint CHECK (age>=13)
);

INSERT INTO user (id, age, name, email, following)
VALUES (1, 20, 'Tanishka', 'tanishka@example.com', 150);

SELECT * FROM user;

INSERT INTO user (id, age, name, email, following)
VALUES (2, 24, 'Rahul', 'r@example.com', 290);