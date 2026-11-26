package com.tarahtily4.snake.model.geometry;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PositionTest {

    private final Position start = new Position(5, 5);

    @Test
    void translateUp_decreasesY() {
        assertEquals(new Position(5, 4), start.translate(Direction.UP));
    }

    @Test
    void translateDown_increasesY() {
        assertEquals(new Position(5, 6), start.translate(Direction.DOWN));
    }

    @Test
    void translateLeft_decreasesX() {
        assertEquals(new Position(4, 5), start.translate(Direction.LEFT));
    }

    @Test
    void translateRight_increasesX() {
        assertEquals(new Position(6, 5), start.translate(Direction.RIGHT));
    }

    @Test
    void translate_doesNotChangeOriginal() {
        start.translate(Direction.RIGHT);

        assertEquals(new Position(5, 5), start);
    }

    @Test
    void samePosition_isEqualAndHasSameHashCode() {
        Position a = new Position(1, 2);
        Position b = new Position(1, 2);

        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void differentPositions_areNotEqual() {
        assertNotEquals(new Position(1, 2), new Position(2, 1));
    }

    @Test
    void position_worksAsHashSetKey() {
        Set<Position> cells = new HashSet<>();
        cells.add(new Position(3, 4));

        assertTrue(cells.contains(new Position(3, 4)));
    }
}