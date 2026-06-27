# Snake Game Application

## Overview
A classic Snake game implementation in Java using Swing graphics library.

## Features
- **Classic Gameplay**: Move the snake to eat food and grow longer
- **Score Tracking**: Earn 10 points for each food eaten
- **Grid-Based Movement**: 20x20 grid with 25-pixel tiles
- **Collision Detection**:
  - Wall collision (game over when hitting borders)
  - Self collision (game over when hitting own body)
- **Food Spawning**: Food appears at random valid positions
- **Smooth Controls**: Arrow keys for direction control
- **Game Over Screen**: Shows final score with restart option

## How to Play

### Controls
- **Arrow Keys**: Move the snake (Up, Down, Left, Right)
- **Space Bar**: Restart the game after Game Over

### Objective
1. Eat the red food dots
2. Grow longer with each food consumed
3. Avoid hitting walls
4. Avoid hitting yourself
5. Beat your high score!

## Game Files
- `SnakeGame.java` - Main entry point and window setup
- `GamePanel.java` - Game logic, rendering, and controls

## Running the Game
1. Compile: `javac src/*.java`
2. Run: `java -cp src SnakeGame`
3. Or use your IDE's Run button

## Game Mechanics

### Scoring
- Each food eaten: **+10 points**

### Difficulty
- Game speed increases slightly with each food eaten (timer adjusted)
- Default speed: 100ms per move

### Snake Behavior
- Starts with 3 segments
- Grows 1 segment per food eaten
- Cannot reverse into itself (prevents instant death)
- Wraps around at boundaries (game over instead)

## Customization Options
You can modify `GamePanel.java` constants:
- `TILE_SIZE`: Change grid square size (default: 25)
- `GRID_WIDTH`/`GRID_HEIGHT`: Change board dimensions (default: 20x20)
- `DELAY`: Change game speed in milliseconds (default: 100)
- Colors for snake, food, and background

## Future Enhancements
- [ ] Speed increase per level
- [ ] Obstacles on the board
- [ ] Multiple food types with different values
- [ ] High score file persistence
- [ ] Sound effects
- [ ] Difficulty levels
- [ ] Pause functionality

