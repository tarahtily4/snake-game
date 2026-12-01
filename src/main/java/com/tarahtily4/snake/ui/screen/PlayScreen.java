package com.tarahtily4.snake.ui.screen;

import com.tarahtily4.snake.game.GameRun;
import com.tarahtily4.snake.model.map.Board;
import com.tarahtily4.snake.ui.GameLoop;
import com.tarahtily4.snake.ui.assets.SpriteStore;
import com.tarahtily4.snake.ui.render.BoardRenderer;
import com.tarahtily4.snake.ui.render.HudRenderer;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;

/** The screen where the game is played: the information panel and the field under it. */
public final class PlayScreen implements Screen {

    public static final int HUD_HEIGHT = 40;

    private final VBox root;
    private final GameLoop loop;
    private final Runnable onMenu;
    private final GameRun run;
    private final Runnable onResults;

    public PlayScreen(GameRun run, SpriteStore sprites, int cellSize,
                      Runnable onMenu, Runnable onResults) {

        this.run = run;
        this.onMenu = onMenu;
        this.onResults = onResults;
        Board board = run.session().board();
        double width = board.width() * cellSize;

        Canvas fieldCanvas = new Canvas(width, board.height() * cellSize);

        BoardRenderer renderer = new BoardRenderer(fieldCanvas.getGraphicsContext2D(), cellSize, sprites);
        HudRenderer hud = new HudRenderer(width, HUD_HEIGHT);

        this.root = new VBox(hud.view(), fieldCanvas);
        this.loop = new GameLoop(run, renderer, hud);

    }

    @Override
    public Parent root() {
        return root;
    }

    @Override
    public void handleKey(KeyCode key) {

        if (key == KeyCode.ESCAPE) {
            onMenu.run();
        } else if (key == KeyCode.ENTER && run.isOver()) {
            onResults.run();
        } else {
            loop.handleKey(key);
        }

    }

    @Override
    public void enter() {
        loop.start();
    }

    @Override
    public void exit() {
        loop.stop();
    }

}