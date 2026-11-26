package com.tarahtily4.snake.model.geometry;

/**
 * An immutable cell coordinate on the grid.
 * Being a record, it gets equals(), hashCode() and toString() for free,
 * so positions can be compared and used as keys in sets and maps.
 */
public record Position(int x, int y) {

    /** Returns the neighbouring cell in the given direction; this position is not changed. */
    public Position translate(Direction direction) {
        return new Position(x + direction.dx(), y + direction.dy());
    }

}