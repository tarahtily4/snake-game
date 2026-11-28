package com.tarahtily4.snake.game.speed;

/** A rule that decides how fast the snake moves. */
public interface SpeedPolicy {

    /** Milliseconds between two ticks. The smaller the number, the faster the snake. */
    int tickIntervalMs(int foodEaten);

}