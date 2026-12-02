package com.tarahtily4.snake.ui.screen;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.VBox;

/** The main screen: the name of the game and the main choices. */
public final class MenuScreen implements Screen {

    private static final double SPACING = 12;

    private final VBox root = new VBox(SPACING);
    private final Button campaign;

    public MenuScreen(Runnable onCampaign, Runnable onEndless, Runnable onExit) {

        root.setAlignment(Pos.CENTER);
        root.getStyleClass().add("menu");

        Label title = new Label("SNAKE");
        title.getStyleClass().add("title");

        campaign = ScreenButtons.create("Campaign", onCampaign);
        Button endless = ScreenButtons.create("Endless", onEndless);

        Button records = ScreenButtons.create("Records", () -> { });
        records.setDisable(true);   // until the records screen is made

        Button exit = ScreenButtons.create("Exit", onExit);

        root.getChildren().addAll(title, campaign, endless, records, exit);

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