package com.tarahtily4.snake.ui.render;

import com.tarahtily4.snake.game.GameSession;
import com.tarahtily4.snake.model.entity.BonusFood;
import com.tarahtily4.snake.model.entity.Food;
import com.tarahtily4.snake.model.entity.GameObject;
import com.tarahtily4.snake.model.entity.Portal;
import com.tarahtily4.snake.model.entity.Wall;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Board;
import com.tarahtily4.snake.ui.assets.Sprite;
import com.tarahtily4.snake.ui.assets.SpriteStore;
import javafx.scene.canvas.GraphicsContext;

import java.util.List;

/** Draws the current state of a game. It only reads the game and never changes it. */
public final class BoardRenderer {

    private final GraphicsContext graphics;
    private final int cellSize;
    private final SpriteStore sprites;
    private final SnakeSpriteSelector selector = new SnakeSpriteSelector();

    public BoardRenderer(GraphicsContext graphics, int cellSize, SpriteStore sprites) {
        this.graphics = graphics;
        this.cellSize = cellSize;
        this.sprites = sprites;
    }

    public void draw(GameSession session) {

        drawBackground(session.board());

        for (GameObject object : session.board().objects()) {
            drawSprite(spriteFor(object), object.position(), 0);
        }

        drawSnake(session);

    }

    private void drawBackground(Board board) {

        for (int y = 0; y < board.height(); y++) {
            for (int x = 0; x < board.width(); x++) {
                drawSprite(Sprite.EMPTY, new Position(x, y), 0);
            }
        }

    }

    private Sprite spriteFor(GameObject object) {

        if (object instanceof Wall) {
            return Sprite.WALL;
        } else if (object instanceof Food) {
            return Sprite.FOOD;
        } else if (object instanceof BonusFood) {
            return Sprite.BONUS;
        } else if (object instanceof Portal) {
            return Sprite.PORTAL;
        }
        throw new IllegalArgumentException("No sprite for " + object);

    }

    private void drawSnake(GameSession session) {

        List<Position> segments = session.snake().segments();

        // From the tail to the head, so that the head is drawn on top.
        for (int i = segments.size() - 1; i >= 0; i--) {
            SegmentSprite segment = selector.select(segments, i,
                    session.snake().direction(), session.board());
            drawSprite(segment.sprite(), segments.get(i), segment.angle());
        }

    }

    /** Draws a sprite in a cell, turned clockwise around the centre of the cell. */
    private void drawSprite(Sprite sprite, Position cell, int angle) {

        double half = cellSize / 2.0;

        graphics.save();
        graphics.translate(cell.x() * cellSize + half, cell.y() * cellSize + half);
        graphics.rotate(angle);
        graphics.drawImage(sprites.get(sprite), -half, -half, cellSize, cellSize);
        graphics.restore();

    }

}