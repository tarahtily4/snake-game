package com.tarahtily4.snake;

import com.tarahtily4.snake.game.GameRun;
import com.tarahtily4.snake.game.GameSessionFactory;
import com.tarahtily4.snake.level.LevelLoader;
import com.tarahtily4.snake.model.map.Level;
import com.tarahtily4.snake.ui.assets.Fonts;
import com.tarahtily4.snake.ui.assets.SpriteStore;
import com.tarahtily4.snake.ui.screen.Navigator;
import com.tarahtily4.snake.ui.screen.PlayScreen;
import com.tarahtily4.snake.ui.screen.ScreenManager;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.List;
import java.util.Random;

/** The entry point: creates the main objects and connects them. */
public class Main extends Application {

    private static final int CELL_SIZE = 32;
    private static final int START_LENGTH = 3;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        Fonts.load();

        List<Level> levels = new LevelLoader(START_LENGTH)
                .loadAll("level1.txt", "level2.txt", "level3.txt");

        // All levels have the same size, so the first one defines the size of the window.
        double width = levels.get(0).width() * CELL_SIZE;
        double height = levels.get(0).height() * CELL_SIZE + PlayScreen.HUD_HEIGHT;

        Scene scene = new Scene(new Pane(), width, height);
        scene.getStylesheets().add(Main.class.getResource("/styles/main.css").toExternalForm());
        ScreenManager screens = new ScreenManager(scene);
        SpriteStore sprites = new SpriteStore(CELL_SIZE);

        stage.setTitle("Snake");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        Navigator navigator = new Navigator(screens, levels, this::createRun, sprites, CELL_SIZE);
        navigator.showMenu();

    }

    private GameRun createRun(List<Level> levels) {

        GameSessionFactory factory = new GameSessionFactory(START_LENGTH, new Random());
        GameRun run = new GameRun(levels, factory::create);

        // Temporary: shows the events in the console until sounds are added.
        run.addListener(event -> System.out.println(event));

        return run;

    }

}