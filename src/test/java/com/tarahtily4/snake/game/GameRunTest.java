package com.tarahtily4.snake.game;

import com.tarahtily4.snake.model.entity.Portal;
import com.tarahtily4.snake.model.entity.Wall;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Level;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameRunTest {

    // The head starts at (3,3), the snake is heading right.
    private final Level level = new Level("Test", 10, 8, Set.of(),
            new Position(3, 3), Direction.RIGHT, 500);
    private final GameSessionFactory factory = new GameSessionFactory(3, new Random(1));
    private final GameRun run = new GameRun(List.of(level, level), factory::create);
    private final Position ahead = new Position(4, 3);

    // Moves the snake into the cell in front of it, where a portal is put.
    private void completeLevel() {
        run.session().board().remove(ahead);
        run.session().board().add(new Portal(ahead));
        run.session().tick();
    }

    @Test
    void totalTime_isKeptBetweenLevels() {
        run.session().clock().advance(1000);
        completeLevel();
        run.nextLevel();
        run.session().clock().advance(500);

        assertEquals(1500, run.totalTimeMs());
    }

    @Test
    void restart_resetsTheTime() {
        run.session().clock().advance(1000);

        run.restart();

        assertEquals(0, run.totalTimeMs());
    }

    @Test
    void completedMiddleLevel_doesNotEndTheRun() {
        completeLevel();

        assertFalse(run.isOver());
    }

    @Test
    void completingTheLastLevel_endsTheRun() {
        completeLevel();
        run.nextLevel();
        completeLevel();

        assertTrue(run.isOver());
        assertTrue(run.isWon());
    }

    @Test
    void death_endsTheRun() {
        run.session().board().remove(ahead);
        run.session().board().add(new Wall(ahead));

        run.session().tick();

        assertTrue(run.isOver());
        assertFalse(run.isWon());
    }

}