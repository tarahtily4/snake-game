package com.tarahtily4.snake.game;

import com.tarahtily4.snake.game.scoring.Reward;
import com.tarahtily4.snake.game.scoring.ScoringPolicy;
import com.tarahtily4.snake.game.speed.SpeedPolicy;
import com.tarahtily4.snake.model.entity.GameObject;
import com.tarahtily4.snake.model.entity.Pickup;
import com.tarahtily4.snake.model.entity.Portal;
import com.tarahtily4.snake.model.entity.Wall;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Board;
import com.tarahtily4.snake.model.snake.Snake;
import com.tarahtily4.snake.game.spawn.FoodSpawner;
import com.tarahtily4.snake.model.entity.Food;
import com.tarahtily4.snake.game.spawn.PortalSpawner;

import java.util.Objects;

/** One game on one level. Applies the rules: each tick moves the snake by one cell. */
public final class GameSession {

    private final Board board;
    private final Snake snake;
    private final GameClock clock = new GameClock();
    private final InputBuffer input = new InputBuffer();
    private GameStatus status = GameStatus.RUNNING;
    private int score;
    private final ScoringPolicy scoring;
    private final SpeedPolicy speed;
    private int foodEaten;
    private final FoodSpawner spawner;
    private final PortalSpawner portalSpawner;
    private final int portalScore;
    private boolean portalOpen;

    public GameSession(Board board, Snake snake, ScoringPolicy scoring, SpeedPolicy speed,
                       FoodSpawner spawner, PortalSpawner portalSpawner, int portalScore) {

        this.board = Objects.requireNonNull(board, "board must not be null");
        this.snake = Objects.requireNonNull(snake, "snake must not be null");
        this.scoring = Objects.requireNonNull(scoring, "scoring must not be null");
        this.speed = Objects.requireNonNull(speed, "speed must not be null");
        this.spawner = Objects.requireNonNull(spawner, "spawner must not be null");
        this.portalSpawner = Objects.requireNonNull(portalSpawner, "portalSpawner must not be null");
        this.portalScore = portalScore;

    }

    public Board board() {
        return board;
    }

    public Snake snake() {
        return snake;
    }

    public GameClock clock() {
        return clock;
    }

    public GameStatus status() {
        return status;
    }

    public int score() {
        return score;
    }

    /** A key press. It takes effect on one of the next ticks. Ignored while paused or after the end. */
    public void turn(Direction direction) {

        if (status != GameStatus.RUNNING || clock.isPaused()) {
            return;
        }

        input.offer(direction, snake.direction());

    }

    /** One step of the game. Does nothing while paused or after the end. */
    public void tick() {

        if (status != GameStatus.RUNNING || clock.isPaused()) {
            return;
        }

        Direction turn = input.poll();
        if (turn != null) {
            snake.turn(turn);
        }

        Position next = board.resolve(snake.nextHead());
        GameObject target = board.getObjectAt(next);

        if (target instanceof Wall || snake.collidesWithBody(next)) {
            status = GameStatus.DEAD;
            return;
        }

        if (target instanceof Pickup pickup) {
            eat(pickup);
        }

        snake.move(next);

        if (target instanceof Food) {
            spawner.spawnFood(board, snake.segments(), clock.nowMs());
        }

        if (!portalOpen && score >= portalScore) {
            portalOpen = portalSpawner.spawnPortal(board, snake.segments());
        }

        if (target instanceof Portal) {
            status = GameStatus.LEVEL_COMPLETE;
        }

    }

    public int tickIntervalMs() {
        return speed.tickIntervalMs(foodEaten);
    }

    private void eat(Pickup pickup) {

        Reward reward = scoring.rewardFor(pickup, clock.nowMs());
        score += reward.points();
        snake.grow(reward.growth());
        foodEaten++;
        board.remove(pickup.position());

    }

}