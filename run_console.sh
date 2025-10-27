#!/bin/bash

# Tournament Manager Console Launcher
echo "Starting Tournament Manager Console..."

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
    echo "Starting console application..."
    java -cp "bin:lib/*" Main
else
    echo "Compilation failed!"
    exit 1
fi


