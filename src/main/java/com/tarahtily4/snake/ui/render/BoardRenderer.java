package com.tarahtily4.snake.ui.render;

import com.tarahtily4.snake.game.GameSession;
import com.tarahtily4.snake.model.entity.BonusFood;
import com.tarahtily4.snake.model.entity.Food;
import com.tarahtily4.snake.model.entity.GameObject;
import com.tarahtily4.snake.model.entity.Portal;
import com.tarahtily4.snake.model.entity.Wall;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Board;
import com.tarahtily4.snake.ui.assets.Sprite;
import com.tarahtily4.snake.ui.assets.SpriteStore;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

    /**
     * @param progress how far the game is between the last tick and the next one, from 0 to 1.
     */
    public void draw(GameSession session, double progress) {

        drawBackground(session.board());

        for (GameObject object : session.board().objects()) {
            drawSprite(spriteFor(object), object.position(), 0);
        }

        drawSnake(session, progress);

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

    private void drawSnake(GameSession session, double progress) {

        Board board = session.board();
        Direction heading = session.snake().direction();
        List<Position> segments = session.snake().segments();
        Optional<Position> vacated = session.snake().vacated();

        SegmentSprite head = selector.select(segments, 0, heading, board);
        if (segments.size() == 1) {
            drawSprite(head.sprite(), segments.get(0), head.angle());
            return;
        }

        // The snake together with the cell its tail is leaving right now.
        List<Position> path = new ArrayList<>(segments);
        vacated.ifPresent(path::add);

        int tail = path.size() - 1;

        // The middle of the body does not move.
        for (int i = tail - 1; i >= 1; i--) {
            SegmentSprite segment = selector.select(path, i, heading, board);
            drawSprite(segment.sprite(), path.get(i), segment.angle());
        }

        drawTail(path, segments, vacated.isPresent(), progress, heading, board);

        // The head slides from the second cell to the first one.
        // Right after a turn the back of the head must not cover the corner behind it.
        boolean turned = selector.select(path, 1, heading, board).sprite() == Sprite.CORNER;
        double hiddenBack = turned ? Math.max(0, 0.5 - progress) : 0;
        drawSliding(head, segments.get(1), segments.get(0), progress, hiddenBack);

    }

    private void drawTail(List<Position> path, List<Position> segments, boolean moving,
                          double progress, Direction heading, Board board) {

        int last = path.size() - 1;
        SegmentSprite sliding = selector.select(path, last, heading, board);

        if (!moving) {
            drawSprite(sliding.sprite(), path.get(last), sliding.angle());
            return;
        }

        Position target = path.get(last - 1);
        boolean turning = selector.select(path, last - 1, heading, board).sprite() == Sprite.CORNER;

        if (turning && progress >= 0.5) {
            // Halfway through a corner the tail turns and settles in its new cell.
            SegmentSprite settled = selector.select(segments, segments.size() - 1, heading, board);
            drawSprite(settled.sprite(), target, settled.angle());
        } else {
            drawSliding(sliding, path.get(last), target, progress, 0);
        }

    }

    /** Draws a sprite on its way between two neighbouring cells. */
    private void drawSliding(SegmentSprite segment, Position from, Position to,
                             double progress, double hiddenBack) {

        // Drawn relative to both cells: across the edge of the map each copy shows one side.
        drawSprite(segment.sprite(), from, segment.angle(), progress, hiddenBack);
        drawSprite(segment.sprite(), to, segment.angle(), progress - 1, hiddenBack);

    }

    private void drawSprite(Sprite sprite, Position cell, int angle) {
        drawSprite(sprite, cell, angle, 0, 0);
    }

    /**
     * Draws a sprite in a cell, turned clockwise around the centre of the cell.
     *
     * @param shift      how far the sprite is moved forward, in cells
     * @param hiddenBack which part of the sprite, counting from its back, is not drawn
     */
    private void drawSprite(Sprite sprite, Position cell, int angle,
                            double shift, double hiddenBack) {

        Image image = sprites.get(sprite);
        double half = cellSize / 2.0;
        double skip = image.getWidth() * hiddenBack;

        graphics.save();
        graphics.translate(cell.x() * cellSize + half, cell.y() * cellSize + half);
        graphics.rotate(angle);
        graphics.drawImage(image,
                skip, 0, image.getWidth() - skip, image.getHeight(),
                -half + (shift + hiddenBack) * cellSize, -half,
                cellSize * (1 - hiddenBack), cellSize);
        graphics.restore();

    }

}