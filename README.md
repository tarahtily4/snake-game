# Snake

Classic Snake game written in Java. This is an educational project: a rework of an earlier coursework game, built with a focus on clean layered architecture, working with sprite assets and applying design patterns.

> **Status:** early stage. Only the project structure is in place, the game logic is not implemented yet.

## Planned features

- Classic gameplay with a snake that grows and speeds up as it eats
- Open maps where the snake wraps around the edges, and maps with walls
- Regular food (the faster you eat it, the more points) and timed bonus food
- A portal that opens at a score threshold and leads to the next level
- Free-play mode on a chosen map and a multi-level run
- Leaderboards backed by SQLite
- Sprite-based graphics and sound effects

## Tech stack

- Java, Swing
- Maven
- SQLite (JDBC)

## Project structure

```
src/main
├── java/com/tarahtily4/snake
│   ├── Main.java
│   ├── audio/              sound playback
│   ├── game/               game rules and the game loop
│   │   ├── event/          game events and listeners
│   │   ├── scoring/        scoring strategies
│   │   ├── spawn/          food and portal spawning
│   │   ├── speed/          speed progression strategies
│   │   ├── GameClock.java
│   │   ├── GameSession.java
│   │   └── InputBuffer.java
│   ├── level/              level loading from files
│   ├── model/              core data classes, no dependencies on other layers
│   │   ├── entity/         food, bonus food, walls, portal
│   │   ├── geometry/       position, direction
│   │   ├── map/            board and level description
│   │   └── snake/          the snake
│   ├── storage/            leaderboard persistence (SQLite)
│   └── ui/                 Swing user interface
│       ├── assets/         sprite loading and caching
│       ├── render/         drawing the game field and HUD
│       └── screen/         menu, game and results screens
└── resources
    ├── levels/             map files
    ├── sounds/             sound effects
    └── sprites/            image assets
```

### Layers

The dependencies point one way: `ui` → `game` → `model`; `storage` depends only on `model`. The model knows nothing about the other layers, so the game logic can run and be tested without any window.

## Roadmap

- [ ] Snake movement, growth and edge wrapping with unit tests
- [ ] Game loop, input and a simple Swing view
- [ ] Food, scoring and speed progression
- [ ] Sprites
- [ ] Levels from files, portal and level progression
- [ ] Menu and screens
- [ ] SQLite leaderboards
- [ ] Bonus food and sound