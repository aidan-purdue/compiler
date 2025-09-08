# Simple Compiler

A Java-based compiler that translates a simple programming language into MIPS assembly code. This project demonstrates the fundamental concepts of compiler design including lexical analysis, parsing, abstract syntax tree construction, and code generation.

## Features

- **Lexical Analysis**: Tokenizes input source code into meaningful tokens
- **Parsing**: Constructs an Abstract Syntax Tree (AST) from tokens
- **Code Generation**: Translates AST into MIPS assembly code
- **Language Support**: Supports variables, arithmetic operations, control flow, and procedures

## Supported Language Constructs

### Variables
```pascal
VAR x, y, z;
```

### Arithmetic Operations
```pascal
x := 5 + 3 * 2;
y := (10 - 4) / 2;
```

### Control Flow
```pascal
// If statements
IF x > y THEN
    WRITELN(x);
ELSE
    WRITELN(y);

// While loops
WHILE x < 10 DO
BEGIN
    WRITELN(x);
    x := x + 1;
END;

// For loops
FOR i := 1 TO 5 DO
    WRITELN(i);
```

### Input/Output
```pascal
WRITELN(expression);  // Print expression
READLN(variable);     // Read input into variable
```

### Procedures
```pascal
PROCEDURE add(a, b);
BEGIN
    WRITELN(a + b);
END;
```

### Block Statements
```pascal
BEGIN
    x := 2;
    y := x + 1;
    WRITELN(x * y);
END;
```

## Project Structure

```
Compiler/
├── ast/                    # Abstract Syntax Tree nodes
│   ├── Assignment.java
│   ├── BinOp.java
│   ├── Block.java
│   ├── Expression.java
│   ├── For.java
│   ├── If.java
│   ├── Number.java
│   ├── ProcedureCall.java
│   ├── ProcedureDeclaration.java
│   ├── Program.java
│   ├── Readln.java
│   ├── Statement.java
│   ├── Variable.java
│   ├── While.java
│   └── Writeln.java
├── emitter/                # Code generation
│   └── emitter/
│       └── Emitter.java
├── environment/            # Runtime environment
│   └── Environment.java
├── parser/                 # Parser implementation
│   ├── Parser.java
│   └── ParserTester.java
├── scanner/                # Lexical analyzer
│   ├── Scanner.java
│   ├── ScanErrorException.java
│   └── ScannerTester.java
├── tests/                  # Test files
│   ├── parser/            # Parser test cases
│   │   └── parserTest*.txt
│   └── scanner/            # Scanner test cases
│       ├── ScannerTest.txt
│       └── scannerTestAdvanced.txt
├── Mips/                   # Sample MIPS programs
│   ├── HelloWorld.asm
│   ├── guessingGame.asm
│   └── Mars4_5.jar        # MIPS simulator
├── build.sh               # Build script
├── example.sh             # Example compilation script
├── Makefile               # Make build system
├── .gitignore             # Git ignore file
└── README.md              # This file
```

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- MARS MIPS Simulator (included as `Mars4_5.jar`)

## Building and Running

### Quick Start
```bash
# Build the project
./build.sh

# Run the parser tester
java -cp build parser.ParserTester

# Run the scanner tester
java -cp build scanner.ScannerTester

# Run example compilation
./example.sh
```

### Using Make
```bash
# Build the project
make

# Run tests
make test-parser
make test-scanner

# Run example
make example

# Clean build files
make clean
```

### Manual Compilation
```bash
# Create build directory
mkdir -p build

# Compile all Java files
javac -cp . -d build scanner/*.java ast/*.java environment/*.java emitter/emitter/*.java parser/*.java
```

### Example Usage
```java
import java.io.*;
import scanner.*;
import parser.*;

// Create input stream from file
FileInputStream inStream = new FileInputStream(new File("input.txt"));
Scanner s = new Scanner(inStream);
Parser p = new Parser(s);

if(s.hasNext()) {
    p.parseProgram().compile("output.asm");
}
```

## Testing

The project includes several test files in the `tests/` directory:

### Parser Tests (`tests/parser/`)
- `parserTest0.txt` - Simple WRITELN statement
- `parserTest1.txt` - Arithmetic expressions
- `parserTest4.txt` - Block statements with variables
- `parserTest6.txt` - Control flow (IF, WHILE)

### Scanner Tests (`tests/scanner/`)
- `ScannerTest.txt` - Basic scanner functionality
- `scannerTestAdvanced.txt` - Advanced scanner tests

### Running Tests
```bash
# Build first
./build.sh

# Test scanner
java -cp build scanner.ScannerTester

# Test parser
java -cp build parser.ParserTester
```

## Running Generated MIPS Code

1. Generate assembly code using the compiler
2. Open `Mars4_5.jar` (MARS MIPS Simulator)
3. Load the generated `.asm` file
4. Assemble and run the program

## Language Grammar

The compiler supports a simple Pascal-like language with the following grammar:

```
Program := [VAR var_list;]* [PROCEDURE proc_decl;]* Statement
Statement := WRITELN(expr); | READLN(var); | var := expr; | 
             BEGIN stmt_list END; | 
             IF expr relop expr THEN stmt [ELSE stmt] |
             WHILE expr relop expr DO stmt |
             FOR var := num TO num DO stmt
Expression := term {(+|-) term}*
Term := factor {(*|/) factor}*
Factor := num | var | (expr) | -factor | proc_call
```

## Error Handling

The compiler includes comprehensive error handling:

- **Lexical Errors**: Invalid characters, malformed tokens
- **Syntax Errors**: Unexpected tokens, missing semicolons
- **Semantic Errors**: Undefined variables, type mismatches

## Author

**Aidan Wang**  
*Compiler Design Project - March 2024*

## License

This project is for educational purposes. Feel free to use and modify for learning compiler design concepts.

## Contributing

This is an educational project. If you find bugs or want to add features:

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## Future Enhancements

- [ ] Support for arrays
- [ ] Function return values
- [ ] String data type
- [ ] More sophisticated error messages
- [ ] Optimization passes
- [ ] Support for floating-point numbers
