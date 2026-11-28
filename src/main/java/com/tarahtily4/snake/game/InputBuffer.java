package com.tarahtily4.snake.game;

import com.tarahtily4.snake.model.geometry.Direction;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;

/** Remembers key presses made between ticks, so that quick turns are not lost. */
public final class InputBuffer {

    private static final int CAPACITY = 2;

    private final Deque<Direction> queue = new ArrayDeque<>();

    /**
     * Adds a turn to the queue. It is ignored if the queue is full, or if it repeats
     * or reverses the previous direction: the last queued one, or {@code current} if the queue is empty.
     */
    public void offer(Direction direction, Direction current) {

        Objects.requireNonNull(direction, "direction must not be null");
        Objects.requireNonNull(current, "current must not be null");

        Direction last = queue.isEmpty() ? current : queue.getLast();

        if (queue.size() == CAPACITY || direction == last || direction.isOpposite(last)) {
            return;
        }

        queue.addLast(direction);

    }

    /** Takes the oldest turn, or returns null if there is none. */
    public Direction poll() {
        return queue.pollFirst();
    }

    public void clear() {
        queue.clear();
    }

}