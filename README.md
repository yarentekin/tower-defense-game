# Tower Defense Game

A Java-based Tower Defense game with GUI, user authentication, and score tracking.

## Project Structure

```
cse212_project_yeni/
├── src/
│   ├── Main.java
│   ├── MainMenu.java
│   ├── LoginWindow.java
│   ├── GameWindow.java
│   ├── GamePanel.java
│   ├── GameEngine.java
│   ├── TowerSelectionBar.java
│   ├── models/
│   │   ├── Tower.java
│   │   ├── Enemy.java
│   │   └── Bullet.java
│   └── utils/
│       ├── FileManager.java
│       └── ScoreCalculator.java
├── users.txt (created at runtime)
└── scores.txt (created at runtime)
```

## Compilation

To compile the project, run:

```bash
cd /Users/yarentekin/Desktop/20220702169
javac -d . src/*.java src/models/*.java src/utils/*.java
```

Or compile all files recursively:

```bash
find src -name "*.java" | xargs javac -d .
```

## Running the Game

After compilation, run:

```bash
java Main
```

## Features

- **User Registration/Login**: Users must register and login before playing
- **Tower Defense Gameplay**: 
  - Three tower types: Basic ($100), Advanced ($200), Sniper ($300)
  - Tower selling with 50% refund
  - Enemy waves with increasing difficulty
  - Health system for base
- **Score Tracking**: Scores saved to file with timestamp
- **Pause/Resume**: Game can be paused and resumed
- **Leave Game**: Confirmation dialog before leaving

## Game Controls

- **Mouse Click**: Place towers (after selecting from bottom bar) or sell towers (after clicking Sell button)
- **Pause Button**: Pause/resume game
- **Leave Button**: Exit game and return to main menu

## Score Calculation

Final Score = (Enemies Defeated × 20) + Remaining Health + Money Spent

## Files Created at Runtime

- `users.txt`: Stores user credentials (username:password format)
- `scores.txt`: Stores game scores (username,score,level,completed,timestamp format)
# tower-defense-game
