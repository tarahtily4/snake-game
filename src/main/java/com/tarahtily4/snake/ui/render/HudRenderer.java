package com.tarahtily4.snake.ui.render;

import com.tarahtily4.snake.game.GameSession;
import com.tarahtily4.snake.game.GameStatus;
import javafx.geometry.VPos;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

/** Draws the information panel above the field: score, state of the game and time. */
public final class HudRenderer {

    private static final double PADDING = 8;

    private final GraphicsContext graphics;
    private final double width;
    private final double height;

    public HudRenderer(GraphicsContext graphics, double width, double height) {
        this.graphics = graphics;
        this.width = width;
        this.height = height;
    }

    public void draw(GameSession session) {

        graphics.setFill(Color.DARKSLATEGRAY);
        graphics.fillRect(0, 0, width, height);

        graphics.setFill(Color.WHITE);
        graphics.setFont(Font.font(18));
        graphics.setTextBaseline(VPos.CENTER);

        drawText("Score: " + session.score(), PADDING, TextAlignment.LEFT);
        drawText(message(session), width / 2, TextAlignment.CENTER);
        drawText(formatTime(session.clock().nowMs()), width - PADDING, TextAlignment.RIGHT);

    }

    private void drawText(String text, double x, TextAlignment alignment) {
        graphics.setTextAlign(alignment);
        graphics.fillText(text, x, height / 2);
    }

    private String message(GameSession session) {

        if (session.status() == GameStatus.DEAD) {
            return "Game over. Press R to restart";
        }

        if (session.status() == GameStatus.LEVEL_COMPLETE) {
            return "Level complete. Press R to restart";
        }

        return session.clock().isPaused() ? "Paused" : "";

    }

    /** Turns milliseconds into minutes and seconds, for example 65000 into "01:05". */
    static String formatTime(long timeMs) {
        long totalSeconds = timeMs / 1000;
        return String.format("%02d:%02d", totalSeconds / 60, totalSeconds % 60);
    }

}