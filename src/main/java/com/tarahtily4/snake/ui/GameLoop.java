package com.tarahtily4.snake.ui;

import com.tarahtily4.snake.game.GameSession;
import com.tarahtily4.snake.game.GameStatus;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.ui.render.BoardRenderer;
import com.tarahtily4.snake.ui.render.HudRenderer;
import javafx.animation.AnimationTimer;
import javafx.scene.input.KeyCode;

import java.util.function.Supplier;

/** Connects a game with the window: passes time and key presses to it and redraws it. */
public final class GameLoop extends AnimationTimer {

    //private static final long TICK_MS = 150;
    private static final long MAX_FRAME_MS = 250;
    private static final long NANOS_IN_MS = 1_000_000;

    private final Supplier<GameSession> sessionFactory;
    private final BoardRenderer renderer;

    private GameSession session;
    private long lastFrameNanos;
    private long accumulatedMs;
    private final HudRenderer hud;

    public GameLoop(Supplier<GameSession> sessionFactory, BoardRenderer renderer, HudRenderer hud) {
        this.sessionFactory = sessionFactory;
        this.renderer = renderer;
        this.hud = hud;
        this.session = sessionFactory.get();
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
        renderer.draw(session);
        hud.draw(session);

    }

    public void handleKey(KeyCode key) {

        switch (key) {
            case UP -> session.turn(Direction.UP);
            case DOWN -> session.turn(Direction.DOWN);
            case LEFT -> session.turn(Direction.LEFT);
            case RIGHT -> session.turn(Direction.RIGHT);
            case SPACE -> togglePause();
            case R -> restart();
            default -> { }
        }

    }

    private void update(long deltaMs) {

        if (session.clock().isPaused() || session.status() != GameStatus.RUNNING) {
            return;
        }

        session.clock().advance(deltaMs);
        accumulatedMs += deltaMs;

        while (accumulatedMs >= session.tickIntervalMs()) {
            int interval = session.tickIntervalMs();
            session.tick();
            accumulatedMs -= interval;
        }

    }

    private void togglePause() {

        if (session.clock().isPaused()) {
            session.clock().resume();
        } else {
            session.clock().pause();
        }

    }

    private void restart() {
        session = sessionFactory.get();
        accumulatedMs = 0;
    }

}