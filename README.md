# Minesweeper Game

A Minesweeper game implemented in Kotlin using known design principles

## Building and Running

### Windows

```bash
# Navigate to project directory
cd C:\path\to\untitled

# Build the project
gradlew.bat build

# Run the game
gradlew.bat run
```

### Linux/macOS

```bash
# Navigate to project directory
cd /path/to/untitled

# Make gradlew executable (first time only)
chmod +x gradlew

# Build the project
./gradlew build

# Run the game
./gradlew run
```

### Run All Tests

```bash
# Windows
gradlew.bat test

# Linux/macOS
./gradlew test
```

## Game Rules

- **Select a cell**: Enter position like "A1", "B3", etc.
  - Row: Letter (A-Z)
  - Column: Number (1-N)