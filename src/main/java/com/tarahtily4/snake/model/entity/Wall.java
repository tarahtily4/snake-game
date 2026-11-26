package com.tarahtily4.snake.model.entity;

import com.tarahtily4.snake.model.geometry.Position;

/** An impassable obstacle. It has no data of its own: the type itself carries the meaning. */
public final class Wall extends GameObject {

    public Wall(Position position) {
        super(position);
    }

}