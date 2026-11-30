package com.tarahtily4.snake.game;

import com.tarahtily4.snake.game.scoring.PhasedScoringPolicy;
import com.tarahtily4.snake.game.spawn.FoodSpawner;
import com.tarahtily4.snake.game.spawn.PortalSpawner;
import com.tarahtily4.snake.game.speed.LinearSpeedPolicy;
import com.tarahtily4.snake.model.map.Board;
import com.tarahtily4.snake.model.map.Level;
import com.tarahtily4.snake.model.snake.Snake;

import java.util.Objects;
import java.util.Random;

/** Assembles a new game on a level: the board, the snake, the rules and the first food. */
public final class GameSessionFactory {

    private final int snakeLength;
    private final Random random;

    public GameSessionFactory(int snakeLength, Random random) {
        this.snakeLength = snakeLength;
        this.random = Objects.requireNonNull(random, "random must not be null");
    }

    public GameSession create(Level level) {

        Board board = level.createBoard();
        Snake snake = new Snake(level.snakeStart(), level.startDirection(), snakeLength);

        FoodSpawner foodSpawner = new FoodSpawner(random);
        foodSpawner.spawnFood(board, snake.segments(), 0);   // the first food

        return new GameSession(board, snake, new PhasedScoringPolicy(),
                new LinearSpeedPolicy(200, 60, 5), foodSpawner,
                new PortalSpawner(random), level.portalScore());

    }

}