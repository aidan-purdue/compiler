# Simple Compiler Makefile

# Java compiler
JAVAC = javac
JAVA = java

# Source directories
SCANNER_DIR = scanner
AST_DIR = ast
ENVIRONMENT_DIR = environment
EMITTER_DIR = emitter/emitter
PARSER_DIR = parser

# Build directory
BUILD_DIR = build

# All Java source files
SOURCES = $(wildcard $(SCANNER_DIR)/*.java) \
          $(wildcard $(AST_DIR)/*.java) \
          $(wildcard $(ENVIRONMENT_DIR)/*.java) \
          $(wildcard $(EMITTER_DIR)/*.java) \
          $(wildcard $(PARSER_DIR)/*.java)

# Compiled class files
CLASSES = $(SOURCES:%.java=$(BUILD_DIR)/%.class)

# Default target
all: $(BUILD_DIR) $(CLASSES)

# Create build directory
$(BUILD_DIR):
	mkdir -p $(BUILD_DIR)

# Compile Java files
$(BUILD_DIR)/%.class: %.java
	$(JAVAC) -cp . -d $(BUILD_DIR) $<

# Build all classes
$(CLASSES): $(SOURCES)
	$(JAVAC) -cp . -d $(BUILD_DIR) $(SOURCES)

# Run parser tester
test-parser: all
	$(JAVA) -cp $(BUILD_DIR) parser.ParserTester

# Run scanner tester
test-scanner: all
	$(JAVA) -cp $(BUILD_DIR) scanner.ScannerTester

# Run example
example: all
	./example.sh

# Clean build files
clean:
	rm -rf $(BUILD_DIR)
	rm -f *.asm
	rm -f example_program.txt

# Help target
help:
	@echo "Available targets:"
	@echo "  all          - Build the compiler"
	@echo "  test-parser  - Run parser tests"
	@echo "  test-scanner - Run scanner tests"
	@echo "  example      - Run example compilation"
	@echo "  clean        - Clean build files"
	@echo "  help         - Show this help"

.PHONY: all test-parser test-scanner example clean help
