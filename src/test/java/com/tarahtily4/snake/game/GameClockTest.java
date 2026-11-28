package com.tarahtily4.snake.game;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class GameClockTest {

    private final GameClock clock = new GameClock();

    @Test
    void newClock_startsAtZero() {
        assertEquals(0, clock.nowMs());
    }

    @Test
    void advance_addsUpTime() {
        clock.advance(100);
        clock.advance(50);

        assertEquals(150, clock.nowMs());
    }

    @Test
    void advance_doesNothingWhilePaused() {
        clock.advance(100);
        clock.pause();
        clock.advance(500);

        assertEquals(100, clock.nowMs());
    }

    @Test
    void resume_letsTimeMoveAgain() {
        clock.pause();
        clock.resume();
        clock.advance(10);

        assertEquals(10, clock.nowMs());
    }

    @Test
    void advance_rejectsNegativeTime() {
        assertThrows(IllegalArgumentException.class, () -> clock.advance(-1));
    }
}