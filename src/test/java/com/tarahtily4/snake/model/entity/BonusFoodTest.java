package com.tarahtily4.snake.model.entity;

import com.tarahtily4.snake.model.geometry.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BonusFoodTest {

    // Appears at 1000 ms and lives for 5000 ms, so it expires at 6000 ms.
    private BonusFood newBonusFood() {
        return new BonusFood(new Position(1, 1), 1000, 100, 3, 5000);
    }

    @Test
    void remainingMs_countsDownFromTheLifetime() {
        assertEquals(5000, newBonusFood().remainingMs(1000));
        assertEquals(3000, newBonusFood().remainingMs(3000));
        assertEquals(2000, newBonusFood().remainingMs(4000));
    }

    @Test
    void remainingMs_neverGoesBelowZero() {
        assertEquals(0, newBonusFood().remainingMs(9000));
    }

    @Test
    void isExpired_falseJustBeforeTheEnd() {
        assertFalse(newBonusFood().isExpired(5999));
    }

    @Test
    void isExpired_trueExactlyAtTheEnd() {
        assertTrue(newBonusFood().isExpired(6000));
    }

    @Test
    void constructor_rejectsNonPositiveLifetime() {
        assertThrows(IllegalArgumentException.class,
                () -> new BonusFood(new Position(1, 1), 0, 100, 3, 0));
    }
}