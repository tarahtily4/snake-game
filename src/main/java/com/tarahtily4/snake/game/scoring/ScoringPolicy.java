package com.tarahtily4.snake.game.scoring;

import com.tarahtily4.snake.model.entity.Pickup;

/** A rule that decides what an eaten pickup is worth at a given moment. */
public interface ScoringPolicy {

    Reward rewardFor(Pickup pickup, long nowMs);

}