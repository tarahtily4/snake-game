package com.tarahtily4.snake.ui.screen;

import com.tarahtily4.snake.game.GameRun;
import com.tarahtily4.snake.model.map.Level;
import com.tarahtily4.snake.ui.assets.SpriteStore;

import java.util.List;
import java.util.function.Function;

/** Knows which screen comes after which and creates them. */
public final class Navigator {

    private final ScreenManager screens;
    private final List<Level> levels;
    private final Function<List<Level>, GameRun> runFactory;
    private final SpriteStore sprites;
    private final int cellSize;

    public Navigator(ScreenManager screens, List<Level> levels,
                     Function<List<Level>, GameRun> runFactory,
                     SpriteStore sprites, int cellSize) {

        this.screens = screens;
        this.levels = List.copyOf(levels);
        this.runFactory = runFactory;
        this.sprites = sprites;
        this.cellSize = cellSize;

    }

    public void showMenu() {
        screens.show(new MenuScreen(levels, this::startCampaign, this::startFreePlay));
    }

    private void startCampaign() {
        play(levels);
    }

    private void startFreePlay(Level level) {
        play(List.of(level.withoutPortal()));
    }

    private void play(List<Level> chosen) {

        GameRun run = runFactory.apply(chosen);
        screens.show(new PlayScreen(run, sprites, cellSize, this::showMenu,
                () -> showResults(run, () -> play(chosen))));

    }

    private void showResults(GameRun run, Runnable onPlayAgain) {
        screens.show(new ResultsScreen(run, onPlayAgain, this::showMenu));
    }

}