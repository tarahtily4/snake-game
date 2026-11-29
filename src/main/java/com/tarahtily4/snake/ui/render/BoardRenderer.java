package com.tarahtily4.snake.ui.render;

import com.tarahtily4.snake.game.GameSession;
import com.tarahtily4.snake.game.GameStatus;
import com.tarahtily4.snake.model.entity.BonusFood;
import com.tarahtily4.snake.model.entity.Food;
import com.tarahtily4.snake.model.entity.GameObject;
import com.tarahtily4.snake.model.entity.Portal;
import com.tarahtily4.snake.model.entity.Wall;
import com.tarahtily4.snake.model.geometry.Position;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/** Draws the current state of a game. It only reads the game and never changes it. */
public final class BoardRenderer {

    private final GraphicsContext graphics;
    private final int cellSize;

    public BoardRenderer(GraphicsContext graphics, int cellSize) {
        this.graphics = graphics;
        this.cellSize = cellSize;
    }

    public void draw(GameSession session) {

        double width = session.board().width() * cellSize;
        double height = session.board().height() * cellSize;

        graphics.setFill(Color.BLACK);
        graphics.fillRect(0, 0, width, height);

        for (GameObject object : session.board().objects()) {
            drawObject(object);
        }

        drawSnake(session);

    }

    private void drawObject(GameObject object) {

        if (object instanceof Wall) {
            fillCell(object.position(), Color.GRAY);
        } else if (object instanceof Food) {
            fillCircle(object.position(), Color.RED);
        } else if (object instanceof BonusFood) {
            fillCircle(object.position(), Color.GOLD);
        } else if (object instanceof Portal) {
            fillCircle(object.position(), Color.PURPLE);
        }

    }

    private void drawSnake(GameSession session) {

        for (Position segment : session.snake().segments()) {
            fillCell(segment, Color.GREEN);
        }

        fillCell(session.snake().head(), Color.LIGHTGREEN);

    }

    private void fillCell(Position position, Color color) {
        graphics.setFill(color);
        graphics.fillRect(position.x() * cellSize + 1, position.y() * cellSize + 1,
                cellSize - 2, cellSize - 2);
    }

    private void fillCircle(Position position, Color color) {
        graphics.setFill(color);
        graphics.fillOval(position.x() * cellSize + 2, position.y() * cellSize + 2,
                cellSize - 4, cellSize - 4);
    }

}