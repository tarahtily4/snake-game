package com.tarahtily4.snake.ui.screen;

import javafx.scene.Scene;

/** Keeps the current screen, switches screens and passes key presses to the current one. */
public final class ScreenManager {

    private final Scene scene;
    private Screen current;

    public ScreenManager(Scene scene) {
        this.scene = scene;
        scene.setOnKeyPressed(event -> {

            Screen target = current;
            if (target == null) {
                return;
            }

            target.handleKey(event.getCode());

            if (current != target) {
                event.consume();
            }

        });
    }

    public void show(Screen next) {

        if (current != null) {
            current.exit();
        }

        current = next;
        scene.setRoot(next.root());
        next.enter();

    }

}