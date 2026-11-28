package com.tarahtily4.snake.game.speed;

/** Every eaten pickup shortens the interval by the same step, down to a limit. */
public final class LinearSpeedPolicy implements SpeedPolicy {

    private final int startMs;
    private final int minMs;
    private final int stepMs;

    public LinearSpeedPolicy(int startMs, int minMs, int stepMs) {

        if (minMs < 1 || startMs < minMs || stepMs < 0) {
            throw new IllegalArgumentException(
                    "Wrong speed settings: start " + startMs + ", min " + minMs + ", step " + stepMs);
        }

        this.startMs = startMs;
        this.minMs = minMs;
        this.stepMs = stepMs;

    }

    @Override
    public int tickIntervalMs(int foodEaten) {
        return Math.max(minMs, startMs - stepMs * foodEaten);
    }

}