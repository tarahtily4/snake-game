package com.tarahtily4.snake.game;

import com.tarahtily4.snake.model.map.Level;

import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import com.tarahtily4.snake.game.event.GameEventListener;
import java.util.ArrayList;

/** A whole playthrough: the levels one after another and the score collected on them. */
public final class GameRun {

    private final List<Level> levels;
    private final Function<Level, GameSession> sessionFactory;

    private int levelIndex;
    private int previousScore;
    private long previousTimeMs;
    private GameSession session;
    private final List<GameEventListener> listeners = new ArrayList<>();

    public GameRun(List<Level> levels, Function<Level, GameSession> sessionFactory) {

        this.levels = List.copyOf(levels);
        this.sessionFactory = Objects.requireNonNull(sessionFactory, "sessionFactory must not be null");

        if (this.levels.isEmpty()) {
            throw new IllegalArgumentException("There must be at least one level");
        }

        restart();

    }

    /** The game on the current level. */
    public GameSession session() {
        return session;
    }

    /** The number of the current level, starting from 1. */
    public int levelNumber() {
        return levelIndex + 1;
    }

    public int levelCount() {
        return levels.size();
    }

    /** Points from the finished levels and the current one. */
    public int totalScore() {
        return previousScore + session.score();
    }

    /** True when the last level has been completed. */
    public boolean isWon() {
        return session.status() == GameStatus.LEVEL_COMPLETE && levelNumber() == levelCount();
    }

    /**
     * Goes to the next level. Returns false and changes nothing if the current level
     * is not completed or it is the last one.
     */
    public boolean nextLevel() {

        if (session.status() != GameStatus.LEVEL_COMPLETE || isWon()) {
            return false;
        }

        previousScore += session.score();
        previousTimeMs += session.clock().nowMs();
        levelIndex++;
        startLevel();

        return true;

    }

    /** Starts again from the first level with no points. */
    public void restart() {

        levelIndex = 0;
        previousScore = 0;
        previousTimeMs = 0;
        startLevel();

    }

    /** The listener is told about the events of the current level and all the next ones. */
    public void addListener(GameEventListener listener) {
        session.addListener(listener);
        listeners.add(listener);
    }

    /** Creates a game on the current level and subscribes the listeners to it. */
    private void startLevel() {
        session = sessionFactory.apply(levels.get(levelIndex));
        listeners.forEach(session::addListener);
    }

    /** Playing time of the finished levels and the current one. */
    public long totalTimeMs() {
        return previousTimeMs + session.clock().nowMs();
    }

    /** True when nothing is left to play: the snake died or the last level is completed. */
    public boolean isOver() {
        return session.status() == GameStatus.DEAD || isWon();
    }

}