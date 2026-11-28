package com.tarahtily4.snake.game;

import org.junit.jupiter.api.Test;

import static com.tarahtily4.snake.model.geometry.Direction.DOWN;
import static com.tarahtily4.snake.model.geometry.Direction.LEFT;
import static com.tarahtily4.snake.model.geometry.Direction.RIGHT;
import static com.tarahtily4.snake.model.geometry.Direction.UP;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class InputBufferTest {

    // In every test the snake is heading RIGHT.
    private final InputBuffer buffer = new InputBuffer();

    @Test
    void poll_returnsNullWhenEmpty() {
        assertNull(buffer.poll());
    }

    @Test
    void poll_returnsTurnsInTheOrderTheyWerePressed() {
        buffer.offer(UP, RIGHT);
        buffer.offer(LEFT, RIGHT);

        assertEquals(UP, buffer.poll());
        assertEquals(LEFT, buffer.poll());
        assertNull(buffer.poll());
    }

    @Test
    void offer_ignoresRepeatAndReverseOfTheCurrentDirection() {
        buffer.offer(RIGHT, RIGHT);
        buffer.offer(LEFT, RIGHT);

        assertNull(buffer.poll());
    }

    @Test
    void offer_ignoresReverseOfTheLastQueuedTurn() {
        buffer.offer(UP, RIGHT);
        buffer.offer(DOWN, RIGHT);

        assertEquals(UP, buffer.poll());
        assertNull(buffer.poll());
    }

    @Test
    void offer_ignoresTurnsWhenFull() {
        buffer.offer(UP, RIGHT);
        buffer.offer(LEFT, RIGHT);
        buffer.offer(DOWN, RIGHT);

        buffer.poll();
        buffer.poll();

        assertNull(buffer.poll());
    }

    @Test
    void clear_removesAllTurns() {
        buffer.offer(UP, RIGHT);

        buffer.clear();

        assertNull(buffer.poll());
    }
}