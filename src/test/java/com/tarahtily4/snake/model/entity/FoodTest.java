package com.tarahtily4.snake.model.entity;

import com.tarahtily4.snake.model.geometry.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FoodTest {

    private final Position cell = new Position(1, 1);

    @Test
    void constructor_storesAllValues() {
        Food food = new Food(cell, 1000, 100, 1);

        assertEquals(cell, food.position());
        assertEquals(100, food.basePoints());
        assertEquals(1, food.growth());
    }

    @Test
    void ageMs_isTheTimeSinceSpawn() {
        Food food = new Food(cell, 1000, 100, 1);

        assertEquals(0, food.ageMs(1000));
        assertEquals(2500, food.ageMs(3500));
    }

    @Test
    void constructor_rejectsNegativePoints() {
        assertThrows(IllegalArgumentException.class, () -> new Food(cell, 0, -1, 1));
    }

    @Test
    void constructor_rejectsNegativeGrowth() {
        assertThrows(IllegalArgumentException.class, () -> new Food(cell, 0, 100, -1));
    }
}