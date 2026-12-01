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

    public static final int HUD_HEIGHT = 32;

    private final VBox root;
    private final GameLoop loop;

    public PlayScreen(GameRun run, SpriteStore sprites, int cellSize) {

        Board board = run.session().board();
        double width = board.width() * cellSize;

        Canvas hudCanvas = new Canvas(width, HUD_HEIGHT);
        Canvas fieldCanvas = new Canvas(width, board.height() * cellSize);

        BoardRenderer renderer = new BoardRenderer(fieldCanvas.getGraphicsContext2D(), cellSize, sprites);
        HudRenderer hud = new HudRenderer(hudCanvas.getGraphicsContext2D(), width, HUD_HEIGHT);

        this.root = new VBox(hudCanvas, fieldCanvas);
        this.loop = new GameLoop(run, renderer, hud);

    }

    @Override
    public Parent root() {
        return root;
    }

    @Override
    public void handleKey(KeyCode key) {
        loop.handleKey(key);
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