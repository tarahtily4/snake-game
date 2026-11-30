package com.tarahtily4.snake.ui;

import com.tarahtily4.snake.game.GameRun;
import com.tarahtily4.snake.game.GameSession;
import com.tarahtily4.snake.game.GameStatus;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.ui.render.BoardRenderer;
import com.tarahtily4.snake.ui.render.HudRenderer;
import javafx.animation.AnimationTimer;
import javafx.scene.input.KeyCode;

/** Connects a game with the window: passes time and key presses to it and redraws it. */
public final class GameLoop extends AnimationTimer {

    private static final long MAX_FRAME_MS = 250;
    private static final long NANOS_IN_MS = 1_000_000;

    private final GameRun run;
    private final BoardRenderer renderer;
    private final HudRenderer hud;

    private long lastFrameNanos;
    private long accumulatedMs;
    private boolean ticked;

    public GameLoop(GameRun run, BoardRenderer renderer, HudRenderer hud) {
        this.run = run;
        this.renderer = renderer;
        this.hud = hud;
    }

    /** Called by JavaFX on every frame; {@code now} is in nanoseconds. */
    @Override
    public void handle(long now) {

        if (lastFrameNanos == 0) {
            lastFrameNanos = now;
        }

        long deltaMs = (now - lastFrameNanos) / NANOS_IN_MS;
        lastFrameNanos += deltaMs * NANOS_IN_MS;

        update(Math.min(deltaMs, MAX_FRAME_MS));
        renderer.draw(run.session(), progress());
        hud.draw(run);

    }

    public void handleKey(KeyCode key) {

        switch (key) {
            case UP -> run.session().turn(Direction.UP);
            case DOWN -> run.session().turn(Direction.DOWN);
            case LEFT -> run.session().turn(Direction.LEFT);
            case RIGHT -> run.session().turn(Direction.RIGHT);
            case SPACE -> togglePause();
            case R -> restart();
            case ENTER -> nextLevel();
            default -> { }
        }

    }

    private void update(long deltaMs) {

        GameSession session = run.session();

        if (session.clock().isPaused() || session.status() != GameStatus.RUNNING) {
            return;
        }

        session.clock().advance(deltaMs);
        accumulatedMs += deltaMs;

        while (accumulatedMs >= session.tickIntervalMs()) {
            int interval = session.tickIntervalMs();
            session.tick();
            accumulatedMs -= interval;
            ticked = true;
        }

    }

    /** The share of the current tick that has already passed, used to animate the movement. */
    private double progress() {

        GameSession session = run.session();

        if (!ticked || session.status() != GameStatus.RUNNING) {
            return 1;
        }

        return Math.min(1.0, (double) accumulatedMs / session.tickIntervalMs());

    }

    private void togglePause() {

        GameSession session = run.session();

        if (session.clock().isPaused()) {
            session.clock().resume();
        } else {
            session.clock().pause();
        }

    }

    private void restart() {
        run.restart();
        resetTiming();
    }

    private void nextLevel() {
        if (run.nextLevel()) {
            resetTiming();
        }
    }

    /** A new session starts counting its ticks from zero. */
    private void resetTiming() {
        accumulatedMs = 0;
        ticked = false;
    }

}