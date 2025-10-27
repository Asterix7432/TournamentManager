#!/bin/bash
cd /home/abhishek/Projects/College/TournamentManager
# Tournament Manager GUI Launcher
echo "Starting Tournament Manager GUI..."

# Check if Java is installed
if ! command -v java &> /dev/null; then
    echo "Error: Java is not installed or not in PATH"
    exit 1
fi

# Compile the project if needed
echo "Compiling project..."
javac -cp "lib/*" -d bin src/*.java

if [ $? -eq 0 ]; then
    echo "Compilation successful!"
    echo "Starting GUI application..."
    java -cp "bin:lib/*" TournamentGUI
else
    echo "Compilation failed!"
    exit 1
fi
