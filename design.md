# Minesweeper Game - Design Document

## Design Overview

This is CLI Minesweeper game implemented in Kotlin following clean architecture principles and mostly functional programming patterns.

## Architecture

- **Game**: Orchestrates game flow, handles cell revelation with cascading behavior, and determines win/loss conditions
- **Grid**: Manages the NxN cell grid, handles mine placement (random distribution), and calculates adjacent mine counts
- **Cell**: Represents a single grid cell with properties: hasMine, isRevealed, adjacentMines
- **Position**: Represents grid coordinates, converts between user input (e.g., "A1") and internal 0-based indices
- **GameState**: Sealed class for game status (InProgress, Won, Lost)
- **RevealResult**: Sealed class for reveal action outcomes

User interaction and presentation:

- **GameController**: Manages game flow, validates input, and handles game state transitions
- **GridRenderer**: Converts grid state to console-friendly format with row letters (A-Z) and column numbers
- **ConsoleIO**: Abstraction over console I/O for testability

## Key Design Decisions

### Immutability
All domain objects are immutable. State changes return new instances rather than modifying existing ones, preventing side effects and making the code thread-safe.

### Cascading Reveal
When a cell with 0 adjacent mines is revealed, all adjacent cells are automatically revealed recursively until cells with adjacent mines are reached.

### Grid Constraints
- Size: 2-26 (limited by A-Z row labels)
- Mine density: Maximum 35% of total cells

### Input Format
Chess-like notation: letter (row) + number (column), case-insensitive
- Examples: A1, B3, Z26

### Win Condition
All non-mine cells must be revealed (no flagging mechanism)

## Assumptions

- Single player game
- No time limit or scoring system
- Infinite replay loop after each game
- Invalid inputs allow retry without penalty
- Already-revealed cells can be selected again (non-destructive)

## Future Enhancements

- **Flagging System**: Allow players to mark suspected mines
- **Difficulty Presets**: Easy (8x8, 10 mines), Medium (16x16, 40 mines), Hard (24x24, 99 mines)
- **Progressive Difficulty**: Adaptive mine placement based on player skill
