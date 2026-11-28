package com.tarahtily4.snake;

import com.tarahtily4.snake.game.GameSession;
import com.tarahtily4.snake.game.scoring.PhasedScoringPolicy;
import com.tarahtily4.snake.game.speed.LinearSpeedPolicy;
import com.tarahtily4.snake.model.entity.Food;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Board;
import com.tarahtily4.snake.model.map.Level;
import com.tarahtily4.snake.model.snake.Snake;
import com.tarahtily4.snake.ui.GameLoop;
import com.tarahtily4.snake.ui.render.BoardRenderer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.util.Set;

public class Main extends Application {

    private static final int CELL_SIZE = 24;
    private static final int START_LENGTH = 3;

    // A temporary level, until levels are loaded from files.
    private final Level level = new Level("Test", 30, 20,
            Set.of(new Position(20, 8), new Position(20, 9), new Position(20, 10),
                    new Position(20, 11), new Position(20, 12)),
            new Position(5, 10), Direction.RIGHT, 0);

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        Canvas canvas = new Canvas(level.width() * CELL_SIZE, level.height() * CELL_SIZE);
        BoardRenderer renderer = new BoardRenderer(canvas.getGraphicsContext2D(), CELL_SIZE);
        GameLoop loop = new GameLoop(this::newSession, renderer);

        Scene scene = new Scene(new StackPane(canvas));
        scene.setOnKeyPressed(event -> loop.handleKey(event.getCode()));

        stage.setTitle("Snake");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        loop.start();

    }

    private GameSession newSession() {

        Board board = level.createBoard();

        // Temporary food, until FoodSpawner appears.
        board.add(new Food(new Position(10, 10), 0, 100, 1));
        board.add(new Food(new Position(15, 5), 0, 100, 1));
        board.add(new Food(new Position(25, 15), 0, 100, 1));
        board.add(new Food(new Position(25, 19), 0, 100, 1));
        board.add(new Food(new Position(25, 14), 0, 100, 1));

        Snake snake = new Snake(level.snakeStart(), level.startDirection(), START_LENGTH);

        return new GameSession(board, snake, new PhasedScoringPolicy(), new LinearSpeedPolicy(200, 60, 30));

    }

}