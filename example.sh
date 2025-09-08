#!/bin/bash

# Example script demonstrating the Simple Compiler
# This script compiles a simple program and generates MIPS assembly

echo "Simple Compiler Example"
echo "======================"

# Build the project first
echo "Building the compiler..."
./build.sh

if [ $? -ne 0 ]; then
    echo "Build failed! Exiting."
    exit 1
fi

# Create a simple test program
echo "Creating example program..."
cat > example_program.txt << 'EOF'
VAR x, y;
BEGIN
    x := 5;
    y := x + 3;
    WRITELN(y);
    IF y > 7 THEN
        WRITELN(10);
END;
.
EOF

echo "Example program created: example_program.txt"
echo ""
echo "Program content:"
cat example_program.txt
echo ""

# Compile the program
echo "Compiling program to MIPS assembly..."
java -cp build parser.ParserTester example_program.txt example_output.asm

if [ $? -eq 0 ]; then
    echo ""
    echo "Compilation successful! Generated: example_output.asm"
    echo ""
    echo "To run the generated MIPS code:"
    echo "1. Open Mars4_5.jar"
    echo "2. Load example_output.asm"
    echo "3. Assemble and run"
else
    echo "Compilation failed!"
    exit 1
fi
