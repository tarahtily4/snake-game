package com.tarahtily4.snake.ui.render;

import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Level;
import com.tarahtily4.snake.ui.assets.Sprite;
import com.tarahtily4.snake.ui.assets.SpriteStore;
import javafx.scene.canvas.GraphicsContext;

/** Draws a small picture of a level: the field and its walls. */
public final class LevelPreview {

    private final GraphicsContext graphics;
    private final int cellSize;
    private final SpriteStore sprites;

    public LevelPreview(GraphicsContext graphics, int cellSize, SpriteStore sprites) {

        this.graphics = graphics;
        this.cellSize = cellSize;
        this.sprites = sprites;

    }

    public void draw(Level level) {

        for (int y = 0; y < level.height(); y++) {
            for (int x = 0; x < level.width(); x++) {
                drawCell(Sprite.EMPTY, x, y);
            }
        }

        for (Position wall : level.walls()) {
            drawCell(Sprite.WALL, wall.x(), wall.y());
        }

    }

    private void drawCell(Sprite sprite, int x, int y) {
        graphics.drawImage(sprites.get(sprite), x * cellSize, y * cellSize, cellSize, cellSize);
    }

}