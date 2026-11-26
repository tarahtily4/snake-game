package com.tarahtily4.snake.model.entity;

import com.tarahtily4.snake.model.geometry.Position;

/**
 * Anything the snake can eat. Holds what all edible objects share: when it appeared,
 * how many points it is worth and how much it makes the snake grow.
 * Time is always passed in (never read from the system clock), which keeps the class easy to test.
 */
public abstract class Pickup extends GameObject {

    private final long spawnedAtMs;
    private final int basePoints;
    private final int growth;

    protected Pickup(Position position, long spawnedAtMs, int basePoints, int growth) {

        super(position);

        if (basePoints < 0) {
            throw new IllegalArgumentException("Points cannot be negative, got " + basePoints);
        }

        if (growth < 0) {
            throw new IllegalArgumentException("Growth cannot be negative, got " + growth);
        }

        this.spawnedAtMs = spawnedAtMs;
        this.basePoints = basePoints;
        this.growth = growth;

    }

    /** Milliseconds of game time since this object appeared. */
    public long ageMs(long nowMs) {
        return nowMs - spawnedAtMs;
    }

    public int basePoints() {
        return basePoints;
    }

    public int growth() {
        return growth;
    }

}