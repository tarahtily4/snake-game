package com.tarahtily4.snake.ui.screen;

import com.tarahtily4.snake.game.GameRun;
import com.tarahtily4.snake.game.mode.CampaignMode;
import com.tarahtily4.snake.game.mode.EndlessMode;
import com.tarahtily4.snake.game.mode.GameMode;
import com.tarahtily4.snake.model.map.Level;
import com.tarahtily4.snake.ui.assets.SpriteStore;
import javafx.application.Platform;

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
        screens.show(new MenuScreen(
                () -> play(new CampaignMode(levels)),
                this::showLevelSelect,
                Platform::exit));
    }

    private void showLevelSelect() {
        screens.show(new LevelSelectScreen(levels, sprites,
                level -> play(new EndlessMode(level)),
                this::showMenu));
    }

    private void play(GameMode mode) {
        GameRun run = runFactory.apply(mode.levels());
        screens.show(new PlayScreen(run, sprites, cellSize, this::showMenu,
                () -> showResults(run, () -> play(mode))));
    }

    private void showResults(GameRun run, Runnable onPlayAgain) {
        screens.show(new ResultsScreen(run, onPlayAgain, this::showMenu));
    }

}