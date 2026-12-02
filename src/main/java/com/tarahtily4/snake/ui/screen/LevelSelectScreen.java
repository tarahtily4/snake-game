package com.tarahtily4.snake.ui.screen;

import com.tarahtily4.snake.model.map.Level;
import com.tarahtily4.snake.ui.assets.SpriteStore;
import com.tarahtily4.snake.ui.render.LevelPreview;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/** Choosing a map for the endless mode: a picture of the level and a button for each level. */
public final class LevelSelectScreen implements Screen {

    private static final int PREVIEW_CELL = 12;
    private static final double SPACING = 12;

    private final BorderPane root = new BorderPane();
    private final List<Button> levelButtons = new ArrayList<>();
    private final Label bestScore = new Label();
    private final LevelPreview preview;
    private final Runnable onBack;

    public LevelSelectScreen(List<Level> levels, SpriteStore sprites,
                             Consumer<Level> onSelect, Runnable onBack) {

        this.onBack = onBack;

        root.getStyleClass().add("menu");

        Button back = ScreenButtons.create("< Back", onBack);
        back.setPrefWidth(120);
        BorderPane.setMargin(back, new Insets(SPACING));
        root.setTop(back);

        // All levels have the same size, so one canvas fits them all.
        Level first = levels.get(0);
        Canvas canvas = new Canvas(first.width() * PREVIEW_CELL, first.height() * PREVIEW_CELL);
        preview = new LevelPreview(canvas.getGraphicsContext2D(), PREVIEW_CELL, sprites);

        StackPane frame = new StackPane(canvas);
        frame.getStyleClass().add("preview");
        frame.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

        bestScore.getStyleClass().add("result-line");

        VBox content = new VBox(SPACING, frame, bestScore);
        content.setAlignment(Pos.TOP_CENTER);

        for (Level level : levels) {
            Button button = createLevelButton(level, onSelect);
            levelButtons.add(button);
            content.getChildren().add(button);
        }

        root.setCenter(content);

    }

    private Button createLevelButton(Level level, Consumer<Level> onSelect) {

        Button button = ScreenButtons.create(level.name(), () -> onSelect.accept(level));

        // The picture follows the focused button; the mouse moves the focus too.
        button.setOnMouseEntered(event -> button.requestFocus());
        button.focusedProperty().addListener((property, wasFocused, isFocused) -> {
            if (isFocused) {
                show(level);
            }
        });

        return button;

    }

    private void show(Level level) {
        preview.draw(level);
        bestScore.setText("Best score: no records yet");
    }

    @Override
    public Parent root() {
        return root;
    }

    @Override
    public void handleKey(KeyCode key) {
        if (key == KeyCode.ESCAPE) {
            onBack.run();
        }
    }

    @Override
    public void enter() {
        levelButtons.get(0).requestFocus();
    }

}