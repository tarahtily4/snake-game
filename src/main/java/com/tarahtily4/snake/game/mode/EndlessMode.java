package com.tarahtily4.snake.game.mode;

import com.tarahtily4.snake.model.map.Level;

import java.util.List;
import java.util.Objects;

/** One map without a portal: the game goes on until the snake dies. */
public record EndlessMode(Level level) implements GameMode {

    public EndlessMode {
        Objects.requireNonNull(level, "level must not be null");
    }

    @Override
    public String id() {
        return "endless:" + level.name();
    }

    @Override
    public List<Level> levels() {
        return List.of(level.withoutPortal());
    }

}