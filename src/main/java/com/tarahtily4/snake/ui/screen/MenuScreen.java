package com.tarahtily4.snake.ui.screen;

import com.tarahtily4.snake.model.map.Level;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.function.Consumer;

/** The first screen: the player chooses the campaign or one map for free play. */
public final class MenuScreen implements Screen {

    private static final double BUTTON_WIDTH = 260;
    private static final double SPACING = 12;

    private final VBox root = new VBox(SPACING);
    private final Button campaign;

    public MenuScreen(List<Level> levels, Runnable onCampaign, Consumer<Level> onFreePlay) {

        root.setAlignment(Pos.CENTER);
        root.getStyleClass().add("menu");

        Label title = new Label("SNAKE");
        title.getStyleClass().add("title");
        root.getChildren().add(title);

        campaign = addButton("Campaign", onCampaign);

        for (Level level : levels) {
            addButton("Free play: " + level.name(), () -> onFreePlay.accept(level));
        }

    }

    private Button addButton(String text, Runnable action) {

        Button button = new Button(text);
        button.setPrefWidth(BUTTON_WIDTH);
        button.setOnAction(event -> action.run());
        button.defaultButtonProperty().bind(button.focusedProperty());

        root.getChildren().add(button);

        return button;

    }

    @Override
    public Parent root() {
        return root;
    }

    @Override
    public void handleKey(KeyCode key) {
        // The buttons react to the arrows, Enter and Space themselves.
    }

    @Override
    public void enter() {
        campaign.requestFocus();
    }

}