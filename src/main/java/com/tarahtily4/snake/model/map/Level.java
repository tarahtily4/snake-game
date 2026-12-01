package com.tarahtily4.snake.model.map;

import com.tarahtily4.snake.model.entity.Wall;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;

import java.util.Objects;
import java.util.Set;

/** Immutable description of a map. A game never changes it: it plays on a Board created from it. */
public record Level(String name,
                    int width,
                    int height,
                    Set<Position> walls,
                    Position snakeStart,
                    Direction startDirection,
                    int portalScore) {

    public Level {

        Objects.requireNonNull(name, "name must not be null");
        Objects.requireNonNull(snakeStart, "snakeStart must not be null");
        Objects.requireNonNull(startDirection, "startDirection must not be null");
        walls = Set.copyOf(walls);

        if (width < 1 || height < 1) {
            throw new IllegalArgumentException("Level size must be positive, got " + width + "x" + height);
        }

        if (portalScore < 0) {
            throw new IllegalArgumentException("Portal score cannot be negative, got " + portalScore);
        }

        Board bounds = new Board(width, height);

        for (Position wall : walls) {
            if (!bounds.contains(wall)) {
                throw new IllegalArgumentException("Wall is outside the level: " + wall);
            }
        }

        if (!bounds.contains(snakeStart) || walls.contains(snakeStart)) {
            throw new IllegalArgumentException("Snake cannot start at " + snakeStart);
        }

    }

    /** A new board in its initial state: only the walls are on it. */
    public Board createBoard() {

        Board board = new Board(width, height);

        for (Position wall : walls) {
            board.add(new Wall(wall));
        }

        return board;

    }

    /** The same map where the portal never opens: the game goes on until the snake dies. */
    public Level withoutPortal() {
        return new Level(name, width, height, walls, snakeStart, startDirection, Integer.MAX_VALUE);
    }

}