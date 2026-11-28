package com.tarahtily4.snake.game.spawn;

import com.tarahtily4.snake.model.entity.Food;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Board;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/** Puts new food on a random free cell. */
public final class FoodSpawner {

    private static final int FOOD_POINTS = 100;
    private static final int FOOD_GROWTH = 1;

    private final Random random;

    public FoodSpawner(Random random) {
        this.random = Objects.requireNonNull(random, "random must not be null");
    }

    /**
     * Adds one food to the board, avoiding the {@code occupied} cells.
     * Returns false if there is no free cell.
     */
    public boolean spawnFood(Board board, Collection<Position> occupied, long nowMs) {

        List<Position> free = freeCells(board, occupied);

        if (free.isEmpty()) {
            return false;
        }

        Position cell = free.get(random.nextInt(free.size()));
        board.add(new Food(cell, nowMs, FOOD_POINTS, FOOD_GROWTH));

        return true;

    }

    private List<Position> freeCells(Board board, Collection<Position> occupied) {

        List<Position> free = new ArrayList<>();

        for (int y = 0; y < board.height(); y++) {
            for (int x = 0; x < board.width(); x++) {

                Position cell = new Position(x, y);

                if (board.getObjectAt(cell) == null && !occupied.contains(cell)) {
                    free.add(cell);
                }

            }
        }

        return free;

    }

}