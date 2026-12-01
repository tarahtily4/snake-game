package com.tarahtily4.snake.game;

import com.tarahtily4.snake.game.scoring.PhasedScoringPolicy;
import com.tarahtily4.snake.game.spawn.FoodSpawner;
import com.tarahtily4.snake.game.speed.LinearSpeedPolicy;
import com.tarahtily4.snake.model.entity.Food;
import com.tarahtily4.snake.model.entity.Portal;
import com.tarahtily4.snake.model.entity.Wall;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Board;
import com.tarahtily4.snake.model.snake.Snake;
import com.tarahtily4.snake.game.spawn.PortalSpawner;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class GameSessionTest {

    private final Board board = new Board(10, 8);

    // The head is at (5,5), the body goes to the left, the snake is heading right.
    private GameSession newSession(int length) {

        Snake snake = new Snake(new Position(5, 5), Direction.RIGHT, length);

        return new GameSession(board, snake, new PhasedScoringPolicy(),
                new LinearSpeedPolicy(200, 60, 5), new FoodSpawner(new Random(1)),
                new PortalSpawner(new Random(1)), 500);

    }

    @Test
    void tick_movesTheSnakeForward() {
        GameSession session = newSession(3);

        session.tick();

        assertEquals(new Position(6, 5), session.snake().head());
        assertEquals(GameStatus.RUNNING, session.status());
    }

    @Test
    void tick_appliesOneTurnPerStep() {
        GameSession session = newSession(3);
        session.turn(Direction.UP);
        session.turn(Direction.LEFT);

        session.tick();
        assertEquals(new Position(5, 4), session.snake().head());

        session.tick();
        assertEquals(new Position(4, 4), session.snake().head());
    }

    @Test
    void tick_wrapsAroundTheEdge() {
        GameSession session = newSession(3);

        for (int i = 0; i < 5; i++) {
            session.tick();
        }

        assertEquals(new Position(0, 5), session.snake().head());
    }

    @Test
    void tick_wallKillsTheSnake() {
        board.add(new Wall(new Position(6, 5)));
        GameSession session = newSession(3);

        session.tick();

        assertEquals(GameStatus.DEAD, session.status());
        assertEquals(new Position(5, 5), session.snake().head());
    }

    @Test
    void tick_ownBodyKillsTheSnake() {
        GameSession session = newSession(5);

        session.turn(Direction.UP);
        session.tick();
        session.turn(Direction.LEFT);
        session.tick();
        session.turn(Direction.DOWN);
        session.tick();

        assertEquals(GameStatus.DEAD, session.status());
    }

    @Test
    void tick_snakeMayFollowItsTail() {
        GameSession session = newSession(4);

        session.turn(Direction.UP);
        session.tick();
        session.turn(Direction.LEFT);
        session.tick();
        session.turn(Direction.DOWN);
        session.tick();

        assertEquals(GameStatus.RUNNING, session.status());
        assertEquals(new Position(4, 5), session.snake().head());
    }

    @Test
    void tick_eatingFoodGivesPointsAndGrowth() {
        Position cell = new Position(6, 5);
        board.add(new Food(cell, 0, 100, 1));
        GameSession session = newSession(3);

        session.tick();

        assertEquals(100, session.score());
        assertEquals(4, session.snake().length());
        assertNull(board.getObjectAt(cell));
    }

    @Test
    void tick_portalCompletesTheLevel() {
        board.add(new Portal(new Position(6, 5)));
        GameSession session = newSession(3);

        session.tick();

        assertEquals(GameStatus.LEVEL_COMPLETE, session.status());
        assertEquals(new Position(6, 5), session.snake().head());
    }

    @Test
    void tick_doesNothingAfterDeath() {
        board.add(new Wall(new Position(6, 5)));
        GameSession session = newSession(3);
        session.tick();
        board.remove(new Position(6, 5));

        session.tick();

        assertEquals(new Position(5, 5), session.snake().head());
    }

    @Test
    void pause_stopsMovementAndIgnoresKeys() {
        GameSession session = newSession(3);
        session.clock().pause();

        session.turn(Direction.UP);
        session.tick();
        assertEquals(new Position(5, 5), session.snake().head());

        session.clock().resume();
        session.tick();
        assertEquals(new Position(6, 5), session.snake().head());
    }

    @Test
    void tick_eatingFoodShortensTheTickInterval() {
        board.add(new Food(new Position(6, 5), 0, 100, 1));
        GameSession session = newSession(3);
        assertEquals(200, session.tickIntervalMs());

        session.tick();

        assertEquals(195, session.tickIntervalMs());
    }

    @Test
    void tick_eatenFoodIsReplacedByANewOne() {
        board.add(new Food(new Position(6, 5), 0, 100, 1));
        GameSession session = newSession(3);

        session.tick();

        assertEquals(1, board.objects().size());
    }
}