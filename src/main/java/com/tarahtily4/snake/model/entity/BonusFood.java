package com.tarahtily4.snake.model.entity;

import com.tarahtily4.snake.model.geometry.Position;

/** Temporary food: it disappears from the board when its lifetime is over. */
public final class BonusFood extends Pickup {

    private final long lifetimeMs;

    public BonusFood(Position position, long spawnedAtMs, int basePoints, int growth, long lifetimeMs) {

        super(position, spawnedAtMs, basePoints, growth);

        if (lifetimeMs <= 0) {
            throw new IllegalArgumentException("Lifetime must be positive, got " + lifetimeMs);
        }

        this.lifetimeMs = lifetimeMs;

    }

    /** Milliseconds left before this food disappears, never below zero. */
    public long remainingMs(long nowMs) {
        return Math.max(0, lifetimeMs - ageMs(nowMs));
    }

    public boolean isExpired(long nowMs) {
        return remainingMs(nowMs) == 0;
    }

    public long lifetimeMs() {
        return lifetimeMs;
    }

}