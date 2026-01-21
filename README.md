# Tic Tac Toe (Java)

Console-based Tic Tac Toe for **two players** (X vs O). The game runs entirely in the terminal and includes input validation, win/draw detection, and a replay loop.

## Features

- **Two-player gameplay**: X starts, then players alternate turns.
- **Input validation**: prevents out-of-range and already-occupied moves.
- **Win detection**: rows, columns, and diagonals.
- **Draw detection**: identifies a full board with no winner.
- **Replay support**: play multiple rounds without restarting the program.

## Requirements

- **Java JDK 8+** (JDK 11+ recommended)

## Quick Start

From the project folder (example: `G:\Tic Tac Toe`):

### Windows (PowerShell)

```powershell
javac Main.java
java Main
```

### macOS / Linux

```bash
javac Main.java
java Main
```

## How to Play

When prompted, enter **row** and **column** as two numbers from **1 to 3**, separated by a space.

- Example: `2 3` means row 2, column 3

The game ends when:

- A player gets **3 in a row** (horizontal / vertical / diagonal), or
- The board is full (**draw**)

After the round, enter `y` to play again or `n` to exit.

## Example Session (Input)

```
Player X, enter row and column (1-3 1-3): 1 1
Player O, enter row and column (1-3 1-3): 2 2
Player X, enter row and column (1-3 1-3): 1 2
Player O, enter row and column (1-3 1-3): 3 3
Player X, enter row and column (1-3 1-3): 1 3
```

## Project Structure

```
.
├── Main.java   # Game implementation
└── README.md   # Project documentation
```

## Customization Ideas

- **AI opponent**: implement a simple bot (random moves) or minimax for optimal play.
- **Better UI**: add coordinate hints for empty cells or use ANSI colors.
- **Score tracking**: persist wins/losses across rounds in memory.

## License

This project is provided as-is for learning and personal use. Add a license file if you plan to distribute it publicly.


