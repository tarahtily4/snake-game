package com.tarahtily4.snake.game;

/** Game time in milliseconds. It moves only when told to, and stands still while paused. */
public final class GameClock {

    private long nowMs;
    private boolean paused;

    public long nowMs() {
        return nowMs;
    }

    public boolean isPaused() {
        return paused;
    }

    public void pause() {
        paused = true;
    }

    public void resume() {
        paused = false;
    }

    /** Adds the time that has passed. Ignored while paused. */
    public void advance(long deltaMs) {

        if (deltaMs < 0) {
            throw new IllegalArgumentException("Time cannot go backwards, got " + deltaMs);
        }

        if (!paused) {
            nowMs += deltaMs;
        }

    }

}