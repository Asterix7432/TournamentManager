CREATE DATABASE IF NOT EXISTS sportsdb;
USE sportsdb;

DROP TABLE IF EXISTS teams;
DROP TABLE IF EXISTS tournaments;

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

INSERT INTO tournaments (name, sport) VALUES ('Test Tournament', 'Cricket');
INSERT INTO tournaments (name, sport) VALUES ('Football League', 'Football');

SELECT 'Database setup completed!' as status;
SELECT COUNT(*) as tournament_count FROM tournaments;

