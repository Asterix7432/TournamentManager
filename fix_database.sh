#!/bin/bash

echo "=== Tournament Manager Database Fix ==="
echo ""

echo "This script will help you set up the database properly."
echo ""

# Check if we can connect to MySQL
echo "Testing MySQL connection..."

# Try different common password scenarios
echo "Please enter your MySQL root password when prompted:"
echo ""

# Create database and tables
mysql -u root -p << 'EOF'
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
EOF

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Database setup completed successfully!"
    echo ""
    echo "Now you need to update the password in src/DBConnection.java"
    echo "Edit the file and change:"
    echo "  private static final String PASS = \"yourpassword\";"
    echo "to your actual MySQL password"
    echo ""
    echo "Then test with:"
    echo "  java -cp \".:src:src/mysql-connector-j-9.4.0.jar\" test_connection"
else
    echo ""
    echo "❌ Database setup failed."
    echo "Please check your MySQL root password and try again."
fi

