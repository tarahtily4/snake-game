package com.tarahtily4.snake;

import com.tarahtily4.snake.game.GameRun;
import com.tarahtily4.snake.game.GameSessionFactory;
import com.tarahtily4.snake.level.LevelLoader;
import com.tarahtily4.snake.model.map.Level;
import com.tarahtily4.snake.ui.GameLoop;
import com.tarahtily4.snake.ui.assets.SpriteStore;
import com.tarahtily4.snake.ui.render.BoardRenderer;
import com.tarahtily4.snake.ui.render.HudRenderer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

public class Main extends Application {

    private static final int CELL_SIZE = 32;
    private static final int START_LENGTH = 3;
    private static final int HUD_HEIGHT = 32;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        List<Level> levels = loadLevels();
        GameSessionFactory factory = new GameSessionFactory(START_LENGTH, new Random());
        GameRun run = new GameRun(levels, factory::create);

        // All levels have the same size, so the first one defines the size of the window.
        double fieldWidth = levels.get(0).width() * CELL_SIZE;
        double fieldHeight = levels.get(0).height() * CELL_SIZE;

        Canvas hudCanvas = new Canvas(fieldWidth, HUD_HEIGHT);
        Canvas fieldCanvas = new Canvas(fieldWidth, fieldHeight);

        SpriteStore sprites = new SpriteStore(CELL_SIZE);
        BoardRenderer renderer = new BoardRenderer(fieldCanvas.getGraphicsContext2D(), CELL_SIZE, sprites);
        HudRenderer hud = new HudRenderer(hudCanvas.getGraphicsContext2D(), fieldWidth, HUD_HEIGHT);
        GameLoop loop = new GameLoop(run, renderer, hud);

        Scene scene = new Scene(new VBox(hudCanvas, fieldCanvas));
        scene.setOnKeyPressed(event -> loop.handleKey(event.getCode()));

        stage.setTitle("Snake");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        loop.start();

    }

    private List<Level> loadLevels() {

        LevelLoader loader = new LevelLoader(START_LENGTH);

        return Stream.of("level1.txt", "level2.txt", "level3.txt")
                .map(loader::load)
                .toList();

    }

}