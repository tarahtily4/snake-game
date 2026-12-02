package com.tarahtily4.snake.game.mode;

import com.tarahtily4.snake.model.map.Level;

import java.util.List;

/** All levels one after another; each is left through its portal. */
public record CampaignMode(List<Level> levels) implements GameMode {

    public CampaignMode {
        levels = List.copyOf(levels);
    }

    @Override
    public String id() {
        return "campaign";
    }

}