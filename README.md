# SnakeGame

Classic Snake as a Java Swing desktop application, with a single-player mode and a local two-player (1v1) mode.

## Requirements

- JDK 8 or newer (developed with JDK 18)
- No external dependencies

## Running

**IntelliJ IDEA:** open the folder and run `Menu.main()`.

**Command line:**

```bash
javac -d out src/*.java
java -cp out Menu
```

## Controls

| Mode       | Player   | Keys       |
| ---------- | -------- | ---------- |
| Solo       | Player   | Arrow keys |
| 1v1        | Player 1 | W A S D    |
| 1v1        | Player 2 | Arrow keys |

In 1v1 mode the longer snake wins when the game ends; equal length is a draw.

## Project structure

```text
src/
  Menu.java           Entry point (main), menu window, leaderboard view
  BaseSnakeGame.java  Abstract base: board, food, collision helper, game loop, drawing skeleton
  SoloGame.java       Single-player mode
  TwoPlayerGame.java  Two-player mode (inner Snake class, winner selection)
  App.java            Alternative entry point (work in progress, see Known issues)
```

## Design

- **Inheritance:** `SoloGame` and `TwoPlayerGame` extend the abstract `BaseSnakeGame` (a `JPanel`), which holds the shared logic.
- **Template method:** `BaseSnakeGame.paintComponent()` always draws the grid, then the food, then calls the abstract `drawGame()`, which each mode implements.
- **Game loop:** a Swing `Timer` fires every 100 ms; each tick moves the snake(s), checks collisions and repaints.
- **Board:** a grid of 25 px tiles; the snake is a head `Tile` plus a list of body tiles, each following the one in front of it.
- **Menu callbacks:** `Menu` does not create games itself; the actions are injected via `setSoloGameListener` / `setTwoPlayerGameListener`.

## Known issues

- The leaderboard is read from `leaderboard.txt`, but scores are not written to it yet.
- In 1v1 mode the snakes can pass through each other's bodies (only head-to-head collision is checked).
- Pressing two direction keys within one tick can turn the snake back into itself.
- Food can spawn on top of a snake.
- `App.main()` does not show the menu; use `Menu.main()`.
