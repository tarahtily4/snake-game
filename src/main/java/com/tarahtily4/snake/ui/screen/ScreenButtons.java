package com.tarahtily4.snake.ui.screen;

import javafx.scene.control.Button;

/** Creates the buttons that look and behave the same on every screen. */
final class ScreenButtons {

    private static final double WIDTH = 260;

    private ScreenButtons() {
    }

    static Button create(String text, Runnable action) {

        Button button = new Button(text);
        button.setPrefWidth(WIDTH);
        button.setOnAction(event -> action.run());
        button.defaultButtonProperty().bind(button.focusedProperty());

        return button;

    }

}