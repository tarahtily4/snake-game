package com.tarahtily4.snake.ui.screen;

import com.tarahtily4.snake.game.GameRun;
import com.tarahtily4.snake.ui.render.HudRenderer;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;

/** Shows how a finished game went and offers to play again or return to the menu. */
public final class ResultsScreen implements Screen {

    private static final double SPACING = 12;

    private final VBox root = new VBox(SPACING);
    private final Button playAgain;
    private final Runnable onMenu;

    public ResultsScreen(GameRun run, Runnable onPlayAgain, Runnable onMenu) {

        this.onMenu = onMenu;

        root.setAlignment(Pos.CENTER);
        root.getStyleClass().add("menu");

        addLabel(run.isWon() ? "YOU WIN" : "GAME OVER", "result-title");
        addLabel("Score: " + run.totalScore(), "result-line");
        addLabel("Time: " + HudRenderer.formatTime(run.totalTimeMs()), "result-line");
        addLabel("Level: " + run.levelNumber() + "/" + run.levelCount(), "result-line");

        playAgain = ScreenButtons.create("Play again", onPlayAgain);
        root.getChildren().addAll(playAgain, ScreenButtons.create("Menu", onMenu));

    }

    private void addLabel(String text, String styleClass) {
        Label label = new Label(text);
        label.getStyleClass().add(styleClass);
        root.getChildren().add(label);
    }

    @Override
    public Parent root() {
        return root;
    }

    @Override
    public void handleKey(KeyCode key) {
        if (key == KeyCode.ESCAPE) {
            onMenu.run();
        }
    }

    @Override
    public void enter() {
        playAgain.requestFocus();
    }

}