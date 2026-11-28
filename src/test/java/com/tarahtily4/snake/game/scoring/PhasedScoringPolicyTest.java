package com.tarahtily4.snake.game.scoring;

import com.tarahtily4.snake.model.entity.BonusFood;
import com.tarahtily4.snake.model.entity.Food;
import com.tarahtily4.snake.model.geometry.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PhasedScoringPolicyTest {

    private final ScoringPolicy policy = new PhasedScoringPolicy();
    private final Position cell = new Position(1, 1);

    // Both appear at 1000 ms. The bonus food lives for 6000 ms.
    private final Food food = new Food(cell, 1000, 100, 1);
    private final BonusFood bonus = new BonusFood(cell, 1000, 300, 3, 6000);

    @Test
    void freshFood_givesFullPoints() {
        assertEquals(new Reward(100, 1), policy.rewardFor(food, 1000));
        assertEquals(new Reward(100, 1), policy.rewardFor(food, 5999));
    }

    @Test
    void olderFood_givesSeventyPercent() {
        assertEquals(new Reward(70, 1), policy.rewardFor(food, 6000));
        assertEquals(new Reward(70, 1), policy.rewardFor(food, 10999));
    }

    @Test
    void oldFood_givesFortyPercent() {
        assertEquals(new Reward(40, 1), policy.rewardFor(food, 11000));
    }

    @Test
    void bonusFood_losesPointsAndGrowthInThreeSteps() {
        assertEquals(new Reward(300, 3), policy.rewardFor(bonus, 2999));
        assertEquals(new Reward(200, 2), policy.rewardFor(bonus, 3000));
        assertEquals(new Reward(200, 2), policy.rewardFor(bonus, 4999));
        assertEquals(new Reward(100, 1), policy.rewardFor(bonus, 5000));
        assertEquals(new Reward(100, 1), policy.rewardFor(bonus, 6999));
    }
}