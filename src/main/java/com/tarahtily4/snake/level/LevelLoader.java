package com.tarahtily4.snake.level;

import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Board;
import com.tarahtily4.snake.model.map.Level;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.*;

/** Reads levels from text files and rejects the broken ones. */
public final class LevelLoader {

    private static final char WALL = '#';
    private static final char EMPTY = '.';
    private static final char START = 'S';

    private final int snakeLength;

    public LevelLoader(int snakeLength) {
        this.snakeLength = snakeLength;
    }

    /** Loads a file from resources/levels. */
    public Level load(String fileName) {

        String path = "/levels/" + fileName;

        try (InputStream stream = LevelLoader.class.getResourceAsStream(path)) {

            if (stream == null) {
                throw new IllegalStateException("Level not found: " + path);
            }

            String text = new String(stream.readAllBytes(), StandardCharsets.UTF_8);
            return parse(text.lines().toList());

        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

    }

    /** Builds a level from the lines of a file: a header, an empty line, then the map. */
    public Level parse(List<String> lines) {

        Map<String, String> header = new HashMap<>();
        int row = 0;

        while (row < lines.size() && !lines.get(row).isBlank()) {

            String[] parts = lines.get(row).split("=", 2);
            if (parts.length != 2) {
                throw new IllegalArgumentException("Expected key=value, got: " + lines.get(row));
            }

            header.put(parts[0].strip(), parts[1].strip());
            row++;

        }

        List<String> map = lines.stream()
                .skip(row + 1)
                .filter(line -> !line.isBlank())
                .toList();

        if (map.isEmpty()) {
            throw new IllegalArgumentException("The level has no map");
        }

        int width = map.get(0).length();
        Set<Position> walls = new HashSet<>();
        Position start = null;

        for (int y = 0; y < map.size(); y++) {

            String line = map.get(y);
            if (line.length() != width) {
                throw new IllegalArgumentException("Map row " + (y + 1) + " has length "
                        + line.length() + ", expected " + width);
            }

            for (int x = 0; x < width; x++) {

                char symbol = line.charAt(x);

                if (symbol == WALL) {
                    walls.add(new Position(x, y));
                } else if (symbol == START) {
                    if (start != null) {
                        throw new IllegalArgumentException("The map has more than one start");
                    }
                    start = new Position(x, y);
                } else if (symbol != EMPTY) {
                    throw new IllegalArgumentException("Unknown symbol in the map: " + symbol);
                }

            }

        }

        if (start == null) {
            throw new IllegalArgumentException("The map has no start");
        }

        Level level = new Level(required(header, "name"), width, map.size(), walls, start,
                Direction.valueOf(required(header, "direction")),
                Integer.parseInt(required(header, "portalScore")));

        checkSnakeFits(level);

        return level;

    }

    private String required(Map<String, String> header, String key) {

        String value = header.get(key);
        if (value == null) {
            throw new IllegalArgumentException("The level header has no " + key);
        }

        return value;

    }

    /** Every cell of the starting snake must be inside the map and free of walls. */
    private void checkSnakeFits(Level level) {

        Board board = level.createBoard();
        Position cell = level.snakeStart();

        for (int i = 1; i < snakeLength; i++) {

            cell = cell.translate(level.startDirection().opposite());

            if (!board.contains(cell) || board.getObjectAt(cell) != null) {
                throw new IllegalArgumentException("The starting snake does not fit at " + cell);
            }

        }

    }

    /** Loads several files from resources/levels, keeping their order. */
    public List<Level> loadAll(String... fileNames) {
        return Arrays.stream(fileNames)
                .map(this::load)
                .toList();
    }

}