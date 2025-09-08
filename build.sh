#!/bin/bash

# Simple Compiler Build Script
# Compiles all Java source files

echo "Building Simple Compiler..."

# Create output directory if it doesn't exist
mkdir -p build

# Compile all Java files
echo "Compiling Java source files..."
javac -cp . -d build scanner/*.java ast/*.java environment/*.java emitter/emitter/*.java parser/*.java

if [ $? -eq 0 ]; then
    echo "Build successful! Compiled classes are in the 'build' directory."
    echo ""
    echo "To run the parser tester:"
    echo "java -cp build parser.ParserTester"
    echo ""
    echo "To run the scanner tester:"
    echo "java -cp build scanner.ScannerTester"
else
    echo "Build failed! Please check for compilation errors."
    exit 1
fi
