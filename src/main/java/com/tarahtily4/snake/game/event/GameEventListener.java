package com.tarahtily4.snake.game.event;

/** Wants to be told about the events of a game. */
@FunctionalInterface
public interface GameEventListener {

    void onEvent(GameEvent event);

}