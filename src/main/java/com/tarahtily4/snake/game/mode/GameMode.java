package com.tarahtily4.snake.game.mode;

import com.tarahtily4.snake.model.map.Level;

import java.util.List;

/** A way to play: which levels are played, and the name its records are kept under. */
public interface GameMode {

    /** Different for every records table. */
    String id();

    /** The levels in the order they are played. */
    List<Level> levels();

}