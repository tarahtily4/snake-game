package com.tarahtily4.snake.model.entity;

import com.tarahtily4.snake.model.geometry.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PortalTest {

    @Test
    void position_returnsTheCellGivenToTheConstructor() {
        Portal portal = new Portal(new Position(2, 3));

        assertEquals(new Position(2, 3), portal.position());
    }

    @Test
    void constructor_rejectsNullPosition() {
        assertThrows(NullPointerException.class, () -> new Portal(null));
    }
}