package com.tarahtily4.snake.model.geometry;

/**
 * One of the four movement directions on the grid.
 * Screen coordinates are used: x grows to the right, y grows downward.
 */
public enum Direction {

    UP(0, -1, Axis.VERTICAL),
    DOWN(0, 1, Axis.VERTICAL),
    LEFT(-1, 0, Axis.HORIZONTAL),
    RIGHT(1, 0, Axis.HORIZONTAL);

    private final int dx;
    private final int dy;
    private final Axis axis;

    Direction(int dx, int dy, Axis axis) {

        this.dx = dx;
        this.dy = dy;
        this.axis = axis;

    }

    public int dx() {
        return dx;
    }

    public int dy() {
        return dy;
    }

    public Axis axis() {
        return axis;
    }

    public Direction opposite() {

        return switch (this) {

            case UP -> DOWN;
            case DOWN -> UP;
            case LEFT -> RIGHT;
            case RIGHT -> LEFT;

        };

    }

    /** True if {@code other} points exactly the other way; used to forbid 180-degree turns. */
    public boolean isOpposite(Direction other) {
        return opposite() == other;
    }

}