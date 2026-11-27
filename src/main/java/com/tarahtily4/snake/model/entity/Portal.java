package com.tarahtily4.snake.model.entity;

import com.tarahtily4.snake.model.geometry.Position;

/** The exit to the next level. It is on the board only while it is open. */
public final class Portal extends GameObject {

    public Portal(Position position) {
        super(position);
    }

}