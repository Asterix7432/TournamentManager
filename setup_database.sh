#!/bin/bash

echo "=== Tournament Manager Database Setup ==="
echo ""

# Check if MySQL is installed
if ! command -v mysql &> /dev/null; then
    echo "❌ MySQL is not installed. Please install MySQL first."
    echo "   On Ubuntu/Debian: sudo apt-get install mysql-server"
    echo "   On CentOS/RHEL: sudo yum install mysql-server"
    echo "   On macOS: brew install mysql"
    exit 1
fi

echo "✅ MySQL is installed"

# Check if MySQL service is running
if ! systemctl is-active --quiet mysql 2>/dev/null && ! systemctl is-active --quiet mysqld 2>/dev/null; then
    echo "⚠️  MySQL service is not running. Attempting to start it..."
    sudo systemctl start mysql 2>/dev/null || sudo systemctl start mysqld 2>/dev/null || {
        echo "❌ Could not start MySQL service. Please start it manually:"
        echo "   sudo systemctl start mysql"
        echo "   or"
        echo "   sudo systemctl start mysqld"
        exit 1
    }
fi

echo "✅ MySQL service is running"

# Create database and tables
echo ""
echo "Setting up database and tables..."
echo "You will be prompted for your MySQL root password."

mysql -u root -p << 'EOF'
CREATE DATABASE IF NOT EXISTS sportsdb;
USE sportsdb;

CREATE TABLE IF NOT EXISTS tournaments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    sport VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS teams (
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

SHOW TABLES;
EOF

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Database setup completed successfully!"
    echo ""
    echo "Next steps:"
    echo "1. Update database credentials in src/DBConnection.java"
    echo "2. Run the application: ./run_gui.sh"
else
    echo ""
    echo "❌ Database setup failed. Please check your MySQL credentials."
    echo "You may need to:"
    echo "1. Reset MySQL root password"
    echo "2. Create a new MySQL user with appropriate permissions"
fi

