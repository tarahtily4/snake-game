package com.tarahtily4.snake.game.speed;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LinearSpeedPolicyTest {

    private final SpeedPolicy policy = new LinearSpeedPolicy(200, 60, 5);

    @Test
    void interval_startsAtTheStartValue() {
        assertEquals(200, policy.tickIntervalMs(0));
    }

    @Test
    void interval_getsShorterWithEveryFood() {
        assertEquals(195, policy.tickIntervalMs(1));
        assertEquals(150, policy.tickIntervalMs(10));
    }

    @Test
    void interval_neverGoesBelowTheMinimum() {
        assertEquals(60, policy.tickIntervalMs(28));
        assertEquals(60, policy.tickIntervalMs(100));
    }

    @Test
    void constructor_rejectsStartBelowMinimum() {
        assertThrows(IllegalArgumentException.class, () -> new LinearSpeedPolicy(50, 60, 5));
    }
}