package com.tarahtily4.snake.game.scoring;

import com.tarahtily4.snake.model.entity.BonusFood;
import com.tarahtily4.snake.model.entity.Pickup;

/** Rewards get smaller in phases as the pickup gets older. */
public final class PhasedScoringPolicy implements ScoringPolicy {

    private static final long PHASE_MS = 5_000;
    private static final int BONUS_PHASES = 3;

    @Override
    public Reward rewardFor(Pickup pickup, long nowMs) {

        if (pickup instanceof BonusFood bonus) {
            return bonusReward(bonus, nowMs);
        }

        return foodReward(pickup, nowMs);

    }

    private Reward foodReward(Pickup food, long nowMs) {

        long age = food.ageMs(nowMs);
        int percent;

        if (age < PHASE_MS) {
            percent = 100;
        } else if (age < 2 * PHASE_MS) {
            percent = 70;
        } else {
            percent = 40;
        }

        return new Reward(food.basePoints() * percent / 100, food.growth());

    }

    private Reward bonusReward(BonusFood bonus, long nowMs) {

        // 3 in the first third of the lifetime, then 2, then 1.
        long phasesLeft = Math.ceilDiv(bonus.remainingMs(nowMs) * BONUS_PHASES, bonus.lifetimeMs());
        int parts = (int) Math.max(1, phasesLeft);

        int points = bonus.basePoints() * parts / BONUS_PHASES;
        int growth = Math.ceilDiv(bonus.growth() * parts, BONUS_PHASES);

        return new Reward(points, growth);

    }

}