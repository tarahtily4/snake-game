package com.tarahtily4.snake.ui.render;

import com.tarahtily4.snake.game.GameRun;
import com.tarahtily4.snake.game.GameSession;
import com.tarahtily4.snake.game.GameStatus;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

/** The information panel above the field: score, state of the game and time. */
public final class HudRenderer {

    private final Label progress = new Label();
    private final Label message = new Label();
    private final Label time = new Label();
    private final StackPane view = new StackPane(progress, message, time);

    public HudRenderer(double width, double height) {

        view.getStyleClass().add("hud");
        view.setPrefSize(width, height);
        view.setMinHeight(height);
        view.setMaxHeight(height);

        StackPane.setAlignment(progress, Pos.CENTER_LEFT);
        StackPane.setAlignment(message, Pos.CENTER);
        StackPane.setAlignment(time, Pos.CENTER_RIGHT);

    }

    /** The element to put into a screen. */
    public Parent view() {
        return view;
    }

    public void draw(GameRun run) {

        GameSession session = run.session();
        time.setText(formatTime(run.totalTimeMs()));

        progress.setText("Level " + run.levelNumber() + "/" + run.levelCount()
                + "   Score: " + run.totalScore());
        message.setText(message(run));
        time.setText(formatTime(session.clock().nowMs()));

    }

    private String message(GameRun run) {

        GameSession session = run.session();

        if (session.status() == GameStatus.DEAD) {
            return "Game over. Press Enter";
        }

        if (run.isWon()) {
            return "You win! Press Enter";
        }

        if (session.status() == GameStatus.LEVEL_COMPLETE) {
            return "Level complete. Press Enter";
        }

        return session.clock().isPaused() ? "Paused" : "";

    }

    /** Turns milliseconds into minutes and seconds, for example 65000 into "01:05". */
    public static String formatTime(long timeMs) {
        long totalSeconds = timeMs / 1000;
        return String.format("%02d:%02d", totalSeconds / 60, totalSeconds % 60);
    }

}