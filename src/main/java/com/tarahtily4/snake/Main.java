package com.tarahtily4.snake;

import com.tarahtily4.snake.game.GameSession;
import com.tarahtily4.snake.game.scoring.PhasedScoringPolicy;
import com.tarahtily4.snake.game.spawn.FoodSpawner;
import com.tarahtily4.snake.game.speed.LinearSpeedPolicy;
import com.tarahtily4.snake.model.entity.Food;
import com.tarahtily4.snake.model.geometry.Direction;
import com.tarahtily4.snake.model.geometry.Position;
import com.tarahtily4.snake.model.map.Board;
import com.tarahtily4.snake.model.map.Level;
import com.tarahtily4.snake.model.snake.Snake;
import com.tarahtily4.snake.ui.GameLoop;
import com.tarahtily4.snake.ui.render.BoardRenderer;
import com.tarahtily4.snake.ui.render.HudRenderer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.tarahtily4.snake.ui.assets.SpriteStore;

import java.util.Random;
import java.util.Set;

public class Main extends Application {

    private static final int CELL_SIZE = 32;
    private static final int START_LENGTH = 3;
    private static final int HUD_HEIGHT = 32;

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

        double fieldWidth = level.width() * CELL_SIZE;

        Canvas hudCanvas = new Canvas(fieldWidth, HUD_HEIGHT);
        Canvas fieldCanvas = new Canvas(fieldWidth, level.height() * CELL_SIZE);

        SpriteStore sprites = new SpriteStore(CELL_SIZE);
        BoardRenderer renderer = new BoardRenderer(fieldCanvas.getGraphicsContext2D(), CELL_SIZE, sprites);
        HudRenderer hud = new HudRenderer(hudCanvas.getGraphicsContext2D(), fieldWidth, HUD_HEIGHT);
        GameLoop loop = new GameLoop(this::newSession, renderer, hud);

        Scene scene = new Scene(new VBox(hudCanvas, fieldCanvas));
        scene.setOnKeyPressed(event -> loop.handleKey(event.getCode()));

        stage.setTitle("Snake");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        loop.start();

    }

    private GameSession newSession() {

        // Temporary food, until FoodSpawner appears.
        Board board = level.createBoard();
        Snake snake = new Snake(level.snakeStart(), level.startDirection(), START_LENGTH);

        FoodSpawner spawner = new FoodSpawner(new Random());
        spawner.spawnFood(board, snake.segments(), 0);   // the first food

        return new GameSession(board, snake, new PhasedScoringPolicy(),
                new LinearSpeedPolicy(200, 60, 5), spawner);
    }

}