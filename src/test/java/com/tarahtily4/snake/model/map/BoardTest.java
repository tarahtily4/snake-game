package com.tarahtily4.snake.model.map;

import com.tarahtily4.snake.model.entity.Wall;
import com.tarahtily4.snake.model.geometry.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BoardTest {

    // 10 columns (x from 0 to 9) and 8 rows (y from 0 to 7).
    private final Board board = new Board(10, 8);

    @Test
    void constructor_rejectsEmptySize() {
        assertThrows(IllegalArgumentException.class, () -> new Board(0, 8));
        assertThrows(IllegalArgumentException.class, () -> new Board(10, 0));
    }

    @Test
    void resolve_keepsACellInsideTheBoard() {
        assertEquals(new Position(3, 4), board.resolve(new Position(3, 4)));
    }

    @Test
    void resolve_wrapsAroundEveryEdge() {
        assertEquals(new Position(9, 4), board.resolve(new Position(-1, 4)));
        assertEquals(new Position(0, 4), board.resolve(new Position(10, 4)));
        assertEquals(new Position(3, 7), board.resolve(new Position(3, -1)));
        assertEquals(new Position(3, 0), board.resolve(new Position(3, 8)));
    }

    @Test
    void add_placesTheObjectOnItsCell() {
        Wall wall = new Wall(new Position(2, 2));

        board.add(wall);

        assertSame(wall, board.getObjectAt(new Position(2, 2)));
    }

    @Test
    void getObjectAt_returnsNullForAnEmptyCell() {
        assertNull(board.getObjectAt(new Position(0, 0)));
    }

    @Test
    void add_rejectsAnOccupiedCell() {
        board.add(new Wall(new Position(2, 2)));

        assertThrows(IllegalStateException.class, () -> board.add(new Wall(new Position(2, 2))));
    }

    @Test
    void add_rejectsACellOutsideTheBoard() {
        assertThrows(IllegalArgumentException.class, () -> board.add(new Wall(new Position(10, 0))));
    }

    @Test
    void remove_freesTheCell() {
        board.add(new Wall(new Position(2, 2)));

        board.remove(new Position(2, 2));

        assertNull(board.getObjectAt(new Position(2, 2)));
    }

    @Test
    void objects_isReadOnly() {
        board.add(new Wall(new Position(2, 2)));

        assertThrows(UnsupportedOperationException.class, () -> board.objects().clear());
    }
}