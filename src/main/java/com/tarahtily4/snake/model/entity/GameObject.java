package com.tarahtily4.snake.model.entity;

import com.tarahtily4.snake.model.geometry.Position;

import java.util.Objects;

/**
 * Base class for static objects that stand in a single cell of the board
 * (walls, food, the portal). The position never changes, so objects are simple to reason about.
 * The snake is not a GameObject: it spans many cells and moves every tick.
 */
public abstract class GameObject {

    private final Position position;

    protected GameObject(Position position) {
        this.position = Objects.requireNonNull(position, "position must not be null");
    }

    public Position position() {
        return position;
    }

}