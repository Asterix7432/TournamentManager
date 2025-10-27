MySQL Table Setup
------------------------------------
CREATE DATABASE sportsdb;
USE sportsdb;

CREATE TABLE tournaments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    sport VARCHAR(50)
);

CREATE TABLE teams (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    tournament_id INT,
    matches INT DEFAULT 0,
    wins INT DEFAULT 0,
    draws INT DEFAULT 0,
    defeats INT DEFAULT 0,
    points INT DEFAULT 0,
    FOREIGN KEY (tournament_id) REFERENCES tournaments(id)
);