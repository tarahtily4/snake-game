package com.tarahtily4.snake.game.event;

/** Something noticeable that happened in a game. */
public sealed interface GameEvent {

    record FoodEaten(int points, int growth) implements GameEvent { }

    record PortalOpened() implements GameEvent { }

    record SnakeDied() implements GameEvent { }

    record LevelCompleted() implements GameEvent { }

}