package com.tarahtily4.snake.ui.render;

import com.tarahtily4.snake.model.geometry.Axis;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Board;
import com.tarahtily4.snake.ui.assets.Sprite;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public final class SnakeSpriteSelector {

    public SegmentSprite select(List<Position> segments, int index, Direction heading, Board board) {
        Position current = segments.get(index);
        if (index == 0) {
            Direction forward = segments.size() == 1
                    ? heading
                    : directionTo(segments.get(1), current, board);
            return new SegmentSprite(Sprite.HEAD, angleOf(forward));
        }
        Direction toPrevious = directionTo(current, segments.get(index - 1), board);
        if (index == segments.size() - 1) {
            return new SegmentSprite(Sprite.TAIL, angleOf(toPrevious));
        }
        Direction toNext = directionTo(current, segments.get(index + 1), board);
        if (toPrevious.axis() == toNext.axis()) {
            int angle = toPrevious.axis() == Axis.HORIZONTAL ? 0 : 90;
            return new SegmentSprite(Sprite.BODY, angle);
        }
        return new SegmentSprite(Sprite.CORNER, cornerAngle(toPrevious, toNext));
    }

    private Direction directionTo(Position from, Position to, Board board) {
        for (Direction direction : Direction.values()) {
            if (board.resolve(from.translate(direction)).equals(to)) {
                return direction;
            }
        }
        throw new IllegalArgumentException("Cells are not neighbours: " + from + " and " + to);
    }

    private int angleOf(Direction direction) {
        return switch (direction) {
            case RIGHT -> 0;
            case DOWN -> 90;
            case LEFT -> 180;
            case UP -> 270;
        };
    }

    private int cornerAngle(Direction first, Direction second) {
        Set<Direction> sides = EnumSet.of(first, second);
        if (sides.contains(Direction.LEFT)) {
            return sides.contains(Direction.DOWN) ? 0 : 90;
        }
        return sides.contains(Direction.UP) ? 180 : 270;
    }
}