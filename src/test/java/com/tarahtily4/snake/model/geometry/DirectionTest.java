package com.tarahtily4.snake.model.geometry;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static com.tarahtily4.snake.model.geometry.Direction.DOWN;
import static com.tarahtily4.snake.model.geometry.Direction.LEFT;
import static com.tarahtily4.snake.model.geometry.Direction.RIGHT;
import static com.tarahtily4.snake.model.geometry.Direction.UP;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DirectionTest {

    @Test
    void opposite_returnsTheReverseDirection() {
        assertEquals(DOWN, UP.opposite());
        assertEquals(UP, DOWN.opposite());
        assertEquals(RIGHT, LEFT.opposite());
        assertEquals(LEFT, RIGHT.opposite());
    }

    // The next tests run once for every Direction value.

    @ParameterizedTest
    @EnumSource(Direction.class)
    void opposite_ofOpposite_isTheSameDirection(Direction direction) {
        assertEquals(direction, direction.opposite().opposite());
    }

    @ParameterizedTest
    @EnumSource(Direction.class)
    void opposite_hasInvertedVector(Direction direction) {
        assertEquals(-direction.dx(), direction.opposite().dx());
        assertEquals(-direction.dy(), direction.opposite().dy());
    }

    @ParameterizedTest
    @EnumSource(Direction.class)
    void opposite_keepsTheSameAxis(Direction direction) {
        assertEquals(direction.axis(), direction.opposite().axis());
    }

    @Test
    void axis_matchesTheMovementVector() {
        assertEquals(Axis.VERTICAL, UP.axis());
        assertEquals(Axis.VERTICAL, DOWN.axis());
        assertEquals(Axis.HORIZONTAL, LEFT.axis());
        assertEquals(Axis.HORIZONTAL, RIGHT.axis());
    }

    @Test
    void isOpposite_trueOnlyForTheReverseDirection() {
        assertTrue(UP.isOpposite(DOWN));
        assertTrue(LEFT.isOpposite(RIGHT));

        assertFalse(UP.isOpposite(UP));
        assertFalse(UP.isOpposite(LEFT));
    }
}