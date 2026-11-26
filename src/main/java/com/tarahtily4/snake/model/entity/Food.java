package com.tarahtily4.snake.model.entity;

import com.tarahtily4.snake.model.geometry.Position;

/** Regular food. Its points depend on how long it has been on the board (see ScoringPolicy). */
public final class Food extends Pickup {

    public Food(Position position, long spawnedAtMs, int basePoints, int growth) {
        super(position, spawnedAtMs, basePoints, growth);
    }

}