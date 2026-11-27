package com.tarahtily4.snake.model.map;

import com.tarahtily4.snake.model.entity.Wall;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LevelTest {

    private final Position wall = new Position(2, 2);
    private final Position start = new Position(5, 5);

    private Level newLevel(Set<Position> walls) {
        return new Level("Test", 10, 8, walls, start, Direction.RIGHT, 300);
    }

    @Test
    void createBoard_hasTheSizeAndWallsOfTheLevel() {
        Board board = newLevel(Set.of(wall)).createBoard();

        assertEquals(10, board.width());
        assertEquals(8, board.height());
        assertEquals(1, board.objects().size());
        assertInstanceOf(Wall.class, board.getObjectAt(wall));
    }

    @Test
    void createBoard_returnsIndependentBoards() {
        Level level = newLevel(Set.of(wall));
        Board first = level.createBoard();
        Board second = level.createBoard();

        first.remove(wall);

        assertInstanceOf(Wall.class, second.getObjectAt(wall));
    }

    @Test
    void walls_doNotChangeWhenTheSourceSetChanges() {
        Set<Position> source = new HashSet<>(Set.of(wall));
        Level level = newLevel(source);

        source.add(new Position(3, 3));

        assertEquals(Set.of(wall), level.walls());
    }

    @Test
    void constructor_rejectsAWallOutsideTheLevel() {
        assertThrows(IllegalArgumentException.class,
                () -> newLevel(Set.of(new Position(10, 0))));
    }

    @Test
    void constructor_rejectsASnakeStartingInAWall() {
        assertThrows(IllegalArgumentException.class, () -> newLevel(Set.of(start)));
    }
}