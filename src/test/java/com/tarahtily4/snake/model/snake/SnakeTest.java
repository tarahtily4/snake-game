package com.tarahtily4.snake.model.snake;

import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SnakeTest {

    // Head at (5,5), body behind it at (4,5) and (3,5), heading right.
    private Snake newSnake() {
        return new Snake(new Position(5, 5), Direction.RIGHT, 3);
    }

    // ---------------------------------------------------------------- creation

    @Test
    void constructor_buildsBodyBehindTheHead() {
        assertEquals(
                List.of(new Position(5, 5), new Position(4, 5), new Position(3, 5)),
                newSnake().segments());
    }

    @Test
    void constructor_buildsBodyOppositeToTheHeading() {
        Snake snake = new Snake(new Position(5, 5), Direction.DOWN, 3);

        assertEquals(
                List.of(new Position(5, 5), new Position(5, 4), new Position(5, 3)),
                snake.segments());
    }

    @Test
    void constructor_rejectsLengthBelowOne() {
        assertThrows(IllegalArgumentException.class,
                () -> new Snake(new Position(5, 5), Direction.RIGHT, 0));
    }

    @Test
    void headTailAndLength_describeTheBody() {
        Snake snake = newSnake();

        assertEquals(new Position(5, 5), snake.head());
        assertEquals(new Position(3, 5), snake.tail());
        assertEquals(3, snake.length());
    }

    @Test
    void segments_isReadOnly() {
        Snake snake = newSnake();

        assertThrows(UnsupportedOperationException.class, () -> snake.segments().clear());
    }

    // ---------------------------------------------------------------- movement

    @Test
    void nextHead_followsTheCurrentDirection() {
        assertEquals(new Position(6, 5), newSnake().nextHead());
    }

    @Test
    void move_shiftsTheWholeSnakeForward() {
        Snake snake = newSnake();

        snake.move(snake.nextHead());

        assertEquals(
                List.of(new Position(6, 5), new Position(5, 5), new Position(4, 5)),
                snake.segments());
    }

    @Test
    void move_acceptsAnyPosition_forWrappingAroundTheEdge() {
        Snake snake = newSnake();

        snake.move(new Position(0, 5)); // as if the board wrapped the head to the other side

        assertEquals(new Position(0, 5), snake.head());
        assertEquals(3, snake.length());
    }

    // ---------------------------------------------------------------- growth

    @Test
    void grow_keepsTheTailOnTheNextMoveOnly() {
        Snake snake = newSnake();
        snake.grow(1);

        snake.move(snake.nextHead());
        assertEquals(4, snake.length());
        assertEquals(new Position(3, 5), snake.tail());

        snake.move(snake.nextHead()); // growth is used up, the tail moves again
        assertEquals(4, snake.length());
        assertEquals(new Position(4, 5), snake.tail());
    }

    @Test
    void grow_byManyCells_spreadsOverSeveralMoves() {
        Snake snake = newSnake();
        snake.grow(2);

        snake.move(snake.nextHead());
        assertEquals(4, snake.length());
        snake.move(snake.nextHead());
        assertEquals(5, snake.length());
        snake.move(snake.nextHead());
        assertEquals(5, snake.length());
    }

    @Test
    void grow_zeroDoesNothing_andNegativeIsRejected() {
        Snake snake = newSnake();

        snake.grow(0);
        snake.move(snake.nextHead());
        assertEquals(3, snake.length());

        assertThrows(IllegalArgumentException.class, () -> snake.grow(-1));
    }

    @Test
    void constructor_rejectsNullDirection() {
        assertThrows(NullPointerException.class,
                () -> new Snake(new Position(5, 5), null, 1));
    }

    // ---------------------------------------------------------------- turning

    @Test
    void turn_perpendicular_changesTheDirection() {
        Snake snake = newSnake();

        snake.turn(Direction.UP);

        assertEquals(Direction.UP, snake.direction());
        assertEquals(new Position(5, 4), snake.nextHead());
    }

    @Test
    void turn_reverse_isIgnored() {
        Snake snake = newSnake();

        snake.turn(Direction.LEFT);

        assertEquals(Direction.RIGHT, snake.direction());
    }

    @Test
    void turn_twiceBeforeMoving_cannotFoldTheSnakeOntoItsNeck() {
        Snake snake = newSnake(); // heading right

        snake.turn(Direction.UP);
        snake.turn(Direction.LEFT); // would reverse the last real move, so it is ignored

        assertEquals(Direction.UP, snake.direction());
    }

    @Test
    void turn_afterMoving_usesTheNewLastMove() {
        Snake snake = newSnake();
        snake.turn(Direction.UP);
        snake.move(snake.nextHead()); // the snake has really moved up now

        snake.turn(Direction.LEFT);
        assertEquals(Direction.LEFT, snake.direction());

        snake.move(snake.nextHead());
        snake.turn(Direction.RIGHT); // reverses the last move (left), ignored
        assertEquals(Direction.LEFT, snake.direction());
    }

    @Test
    void turn_singleCellSnake_mayReverse() {
        Snake snake = new Snake(new Position(5, 5), Direction.RIGHT, 1);

        snake.turn(Direction.LEFT);

        assertEquals(Direction.LEFT, snake.direction());
    }

    // ---------------------------------------------------------------- self collision

    @Test
    void collidesWithBody_trueForABodyCell() {
        assertTrue(newSnake().collidesWithBody(new Position(4, 5)));
    }

    @Test
    void collidesWithBody_falseForAFreeCell() {
        assertFalse(newSnake().collidesWithBody(new Position(9, 9)));
    }

    @Test
    void collidesWithBody_tailCellIsFree_whenTheTailWillMoveAway() {
        Snake snake = newSnake();

        assertFalse(snake.collidesWithBody(snake.tail()));
    }

    @Test
    void collidesWithBody_tailCellIsBlocked_whenTheSnakeIsGrowing() {
        Snake snake = newSnake();
        snake.grow(1);

        assertTrue(snake.collidesWithBody(snake.tail()));
    }
}