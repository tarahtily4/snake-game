package com.tarahtily4.snake.model.snake;

import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * The snake: an ordered chain of cells with a movement direction.
 *
 * It is deliberately not a GameObject: a GameObject occupies one fixed cell on the board,
 * while the snake spans many cells and changes every tick. The snake only knows about itself
 * (body, heading, growth). Walls, food, wrapping around the edges and scoring are decided by
 * the game logic, which tells the snake where to move.
 */
public final class Snake {

    private final Deque<Position> body = new ArrayDeque<>();
    private Direction direction;
    private Direction lastMoveDirection;
    private int pendingGrowth;
    private Position vacated;

    /**
     * Creates a straight snake: the head at {@code head} and the rest of the body behind it,
     * opposite to the heading. The caller must make sure all these cells fit on the board.
     */
    public Snake(Position head, Direction direction, int length) {

        if (length < 1) {
            throw new IllegalArgumentException("Snake length must be at least 1, got " + length);
        }

        this.direction = Objects.requireNonNull(direction, "direction must not be null");
        this.lastMoveDirection = direction;

        Position segment = head;
        body.addLast(segment);

        for (int i = 1; i < length; i++) {

            segment = segment.translate(direction.opposite());
            body.addLast(segment);

        }

    }

    public Position head() {
        return body.getFirst();
    }

    public Position tail() {
        return body.getLast();
    }

    public int length() {
        return body.size();
    }

    /** The heading the next move will use. */
    public Direction direction() {
        return direction;
    }

    /** Read-only snapshot of the segments, head first. */
    public List<Position> segments() {
        return List.copyOf(body);
    }

    /** The cell the head would enter on the next move, before any wrapping done by the board. */
    public Position nextHead() {
        return head().translate(direction);
    }

    /** Changes the heading. A 180-degree turn is ignored, unless the snake is a single cell. */
    public void turn(Direction newDirection) {

        boolean reversing = newDirection.isOpposite(lastMoveDirection);
        if (reversing && body.size() > 1) {
            return;
        }

        this.direction = newDirection;

    }

    /** Schedules growth: the next {@code cells} moves will not remove the tail. Zero does nothing. */
    public void grow(int cells) {

        if (cells < 0) {
            throw new IllegalArgumentException("Growth cannot be negative, got " + cells);
        }

        pendingGrowth += cells;

    }

    /**
     * Moves the head to {@code next}. The tail follows, unless growth is pending: then it
     * stays and the snake becomes one cell longer. {@code next} is supplied by the caller,
     * because it can differ from nextHead() when the board wraps around an edge.
     */
    public void move(Position next) {

        body.addFirst(next);
        if (pendingGrowth > 0) {
            pendingGrowth--;
            vacated = null;
        } else {
            vacated = body.removeLast();
        }

        lastMoveDirection = direction;

    }

    /**
     * True if entering {@code cell} would make the head hit the body.
     * The tail cell is free when the tail is about to move away (no growth pending),
     * so the head may legally follow right behind it.
     */
    public boolean collidesWithBody(Position cell) {

        if (pendingGrowth == 0 && cell.equals(tail())) {
            return false;
        }

        return body.contains(cell);

    }

    /** The cell the tail left during the last move; empty if the tail stayed where it was. */
    public Optional<Position> vacated() {
        return Optional.ofNullable(vacated);
    }

}
