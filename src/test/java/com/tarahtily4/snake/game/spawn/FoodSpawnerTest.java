package com.tarahtily4.snake.game.spawn;

import com.tarahtily4.snake.model.entity.Food;
import com.tarahtily4.snake.model.entity.Wall;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Board;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FoodSpawnerTest {

    private final FoodSpawner spawner = new FoodSpawner(new Random(1));

    // Three cells in a row: x = 0, 1, 2.
    private final Board board = new Board(3, 1);

    @Test
    void spawnFood_usesTheOnlyFreeCell() {
        board.add(new Wall(new Position(0, 0)));

        assertTrue(spawner.spawnFood(board, List.of(new Position(1, 0)), 500));
        assertInstanceOf(Food.class, board.getObjectAt(new Position(2, 0)));
    }

    @Test
    void spawnFood_setsTimePointsAndGrowth() {
        spawner.spawnFood(board, List.of(), 500);

        Food food = (Food) board.objects().get(0);
        assertEquals(0, food.ageMs(500));
        assertEquals(100, food.basePoints());
        assertEquals(1, food.growth());
    }

    @Test
    void spawnFood_doesNothingWhenThereIsNoRoom() {
        List<Position> all = List.of(new Position(0, 0), new Position(1, 0), new Position(2, 0));

        assertFalse(spawner.spawnFood(board, all, 0));
        assertEquals(0, board.objects().size());
    }
}