package com.tarahtily4.snake.game.spawn;

import com.tarahtily4.snake.model.entity.GameObject;
import com.tarahtily4.snake.model.entity.Portal;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Board;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Random;

/** Opens the portal on the free cell that is the farthest from everything occupied. */
public final class PortalSpawner {

    private final Random random;

    public PortalSpawner(Random random) {
        this.random = Objects.requireNonNull(random, "random must not be null");
    }

    /**
     * Adds a portal to the board, far from the {@code occupied} cells and the objects.
     * Returns false if there is no free cell.
     */
    public boolean spawnPortal(Board board, Collection<Position> occupied) {

        List<Position> sources = new ArrayList<>(occupied);
        for (GameObject object : board.objects()) {
            sources.add(object.position());
        }

        Map<Position, Integer> distances = distancesFrom(board, sources);

        List<Position> best = new ArrayList<>();
        int bestDistance = 1;   // occupied cells have distance 0

        for (int y = 0; y < board.height(); y++) {
            for (int x = 0; x < board.width(); x++) {

                Position cell = new Position(x, y);
                int distance = distances.getOrDefault(cell, 0);

                if (distance > bestDistance) {
                    best.clear();
                    bestDistance = distance;
                }

                if (distance == bestDistance) {
                    best.add(cell);
                }

            }
        }

        if (best.isEmpty()) {
            return false;
        }

        board.add(new Portal(best.get(random.nextInt(best.size()))));

        return true;

    }

    /**
     * Breadth-first search from all sources at once: for every cell, the number of steps
     * to the nearest source. Steps go through the edges of the map, like the snake does.
     */
    private Map<Position, Integer> distancesFrom(Board board, List<Position> sources) {

        Map<Position, Integer> distances = new HashMap<>();
        Queue<Position> queue = new ArrayDeque<>();

        for (Position source : sources) {
            distances.put(source, 0);
            queue.add(source);
        }

        while (!queue.isEmpty()) {

            Position cell = queue.remove();

            for (Direction direction : Direction.values()) {

                Position next = board.resolve(cell.translate(direction));

                if (!distances.containsKey(next)) {
                    distances.put(next, distances.get(cell) + 1);
                    queue.add(next);
                }

            }

        }

        return distances;

    }

}