package com.tarahtily4.snake.model.map;

import com.tarahtily4.snake.model.entity.GameObject;
import com.tarahtily4.snake.model.geometry.Position;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * The playing field of one game: its size and the static objects that lie on it now.
 * The snake is not stored here.
 */
public final class Board {

    private final int width;
    private final int height;
    private final Map<Position, GameObject> objects = new HashMap<>();

    public Board(int width, int height) {

        if (width < 1 || height < 1) {
            throw new IllegalArgumentException("Board size must be positive, got " + width + "x" + height);
        }

        this.width = width;
        this.height = height;

    }

    public int width() {
        return width;
    }

    public int height() {
        return height;
    }

    /** True if the cell lies inside the board. */
    public boolean contains(Position position) {
        return position.x() >= 0 && position.x() < width
                && position.y() >= 0 && position.y() < height;
    }

    /** Wraps a cell that left the board to the opposite side. Cells inside stay as they are. */
    public Position resolve(Position position) {
        return new Position(
                Math.floorMod(position.x(), width),
                Math.floorMod(position.y(), height));
    }

    /** The object in the cell, or null if there is none. */
    public GameObject getObjectAt(Position position) {
        return objects.get(position);
    }

    /** Puts an object on its own cell. The cell must be inside the board and empty. */
    public void add(GameObject object) {

        Position position = Objects.requireNonNull(object, "object must not be null").position();

        if (!contains(position)) {
            throw new IllegalArgumentException("Position is outside the board: " + position);
        }

        if (objects.containsKey(position)) {
            throw new IllegalStateException("Cell is already occupied: " + position);
        }

        objects.put(position, object);

    }

    /** Frees the cell. Does nothing if it is already empty. */
    public void remove(Position position) {
        objects.remove(position);
    }

    /** Read-only snapshot of all objects, in no particular order. */
    public List<GameObject> objects() {
        return List.copyOf(objects.values());
    }

}